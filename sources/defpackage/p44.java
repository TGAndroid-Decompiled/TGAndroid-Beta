package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p44 extends lc9 {
    public final boolean c;
    public final r44 d;

    public p44(r44 r44Var, boolean z) {
        this.d = r44Var;
        this.c = z;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        r44 r44Var = this.d;
        if (z) {
            arrayList = r44Var.o1;
        } else {
            arrayList = r44Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        dr5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        af0 af0Var = (af0) pd9Var.a;
        boolean z = this.c;
        r44 r44Var = this.d;
        if (z) {
            arrayList = r44Var.o1;
        } else {
            arrayList = r44Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        af0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = hw6.d0(r44Var.d1).n0(hw6.b0(stickerSetCovered.set), false);
            if (n0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = n0.documents;
            }
        } else {
            arrayList2 = stickerSetCovered.covers;
        }
        TLRPC.Document document = stickerSetCovered.cover;
        if (document == null) {
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                if (stickerSetCovered.set != null) {
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        if (arrayList2.get(i3).id == stickerSetCovered.set.thumb_document_id) {
                            document = arrayList2.get(i3);
                            break;
                        }
                    }
                }
                document = null;
                if (document == null) {
                    document = arrayList2.get(0);
                }
            } else {
                document = null;
            }
        }
        if (document != null) {
            if (z) {
                if (t87.B4(document)) {
                    colorFilter = xtb.n0(r44Var.a2);
                } else {
                    colorFilter = null;
                }
                af0Var.setColorFilter(colorFilter);
            }
            TLObject x = qe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            cmb d = mr3.d(stickerSetCovered.set.thumbs, xtb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || t87.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = dr5.c(qe4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = dr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            dr5 dr5Var = k;
            if (dr5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!gc6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (t87.K2(document, true) || t87.M4(document))) {
                    if (d != null) {
                        af0Var.q(dr5.b(document), str2, d, stickerSetCovered);
                    } else {
                        af0Var.j(dr5.b(document), str2, dr5Var, null, 0, stickerSetCovered);
                    }
                } else if (dr5Var.p == 1) {
                    af0Var.o(dr5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    af0Var.o(dr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        o44 o44Var = new o44(this, this.d.getContext());
        o44Var.u(ol.M(24.0f), ol.M(24.0f));
        o44Var.setLayerNum(1);
        o44Var.setAspectFit(true);
        o44Var.setLayoutParams(new bd9(ol.M(34.0f), ol.M(34.0f)));
        return new pd9(o44Var);
    }
}
