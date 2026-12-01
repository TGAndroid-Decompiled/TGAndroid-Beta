package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v34 extends sb9 {
    public final boolean c;
    public final x34 d;

    public v34(x34 x34Var, boolean z) {
        this.d = x34Var;
        this.c = z;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        x34 x34Var = this.d;
        if (z) {
            arrayList = x34Var.o1;
        } else {
            arrayList = x34Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        jq5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        ne0 ne0Var = (ne0) yc9Var.a;
        boolean z = this.c;
        x34 x34Var = this.d;
        if (z) {
            arrayList = x34Var.o1;
        } else {
            arrayList = x34Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        ne0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = ov6.d0(x34Var.d1).n0(ov6.b0(stickerSetCovered.set), false);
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
                if (a87.B4(document)) {
                    colorFilter = ctb.n0(x34Var.a2);
                } else {
                    colorFilter = null;
                }
                ne0Var.setColorFilter(colorFilter);
            }
            TLObject x = vd4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            ilb d = sq3.d(stickerSetCovered.set.thumbs, ctb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || a87.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = jq5.c(vd4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = jq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            jq5 jq5Var = k;
            if (jq5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!mb6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (a87.K2(document, true) || a87.M4(document))) {
                    if (d != null) {
                        ne0Var.q(jq5.b(document), str2, d, stickerSetCovered);
                    } else {
                        ne0Var.j(jq5.b(document), str2, jq5Var, null, 0, stickerSetCovered);
                    }
                } else if (jq5Var.p == 1) {
                    ne0Var.o(jq5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    ne0Var.o(jq5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        u34 u34Var = new u34(this, this.d.getContext());
        u34Var.u(gl.M(24.0f), gl.M(24.0f));
        u34Var.setLayerNum(1);
        u34Var.setAspectFit(true);
        u34Var.setLayoutParams(new kc9(gl.M(34.0f), gl.M(34.0f)));
        return new yc9(u34Var);
    }
}
