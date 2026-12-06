package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u44 extends be9 {
    public final boolean c;
    public final w44 d;

    public u44(w44 w44Var, boolean z) {
        this.d = w44Var;
        this.c = z;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        w44 w44Var = this.d;
        if (z) {
            arrayList = w44Var.o1;
        } else {
            arrayList = w44Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        sr5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        gf0 gf0Var = (gf0) ef9Var.a;
        boolean z = this.c;
        w44 w44Var = this.d;
        if (z) {
            arrayList = w44Var.o1;
        } else {
            arrayList = w44Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        gf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = yw6.d0(w44Var.d1).n0(yw6.b0(stickerSetCovered.set), false);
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
                if (k97.C4(document)) {
                    colorFilter = svb.n0(w44Var.a2);
                } else {
                    colorFilter = null;
                }
                gf0Var.setColorFilter(colorFilter);
            }
            TLObject x = df4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            xnb d = sr3.d(stickerSetCovered.set.thumbs, svb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || k97.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = sr5.c(df4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = sr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            sr5 sr5Var = k;
            if (sr5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!wc6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (k97.L2(document, true) || k97.N4(document))) {
                    if (d != null) {
                        gf0Var.q(sr5.b(document), str2, d, stickerSetCovered);
                    } else {
                        gf0Var.j(sr5.b(document), str2, sr5Var, null, 0, stickerSetCovered);
                    }
                } else if (sr5Var.p == 1) {
                    gf0Var.o(sr5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    gf0Var.o(sr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        t44 t44Var = new t44(this, this.d.getContext());
        t44Var.u(ul.M(24.0f), ul.M(24.0f));
        t44Var.setLayerNum(1);
        t44Var.setAspectFit(true);
        t44Var.setLayoutParams(new qe9(ul.M(34.0f), ul.M(34.0f)));
        return new ef9(t44Var);
    }
}
