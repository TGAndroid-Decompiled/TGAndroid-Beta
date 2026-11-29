package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r34 extends t99 {
    public final boolean c;
    public final t34 d;

    public r34(t34 t34Var, boolean z) {
        this.d = t34Var;
        this.c = z;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        t34 t34Var = this.d;
        if (z) {
            arrayList = t34Var.o1;
        } else {
            arrayList = t34Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        ep5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        df0 df0Var = (df0) xa9Var.a;
        boolean z = this.c;
        t34 t34Var = this.d;
        if (z) {
            arrayList = t34Var.o1;
        } else {
            arrayList = t34Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        df0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = iu6.d0(t34Var.d1).n0(iu6.b0(stickerSetCovered.set), false);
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
                if (s67.B4(document)) {
                    colorFilter = brb.n0(t34Var.a2);
                } else {
                    colorFilter = null;
                }
                df0Var.setColorFilter(colorFilter);
            }
            TLObject w = ad4.w(stickerSetCovered.set.thumbs, 90, false, null, false);
            gjb d = sq3.d(stickerSetCovered.set.thumbs, brb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (w == null || s67.M4(document)) {
                w = document;
            }
            boolean z2 = w instanceof TLRPC.Document;
            if (z2) {
                k = ep5.c(ad4.w(document.thumbs, 90, false, null, false), document);
            } else if (w instanceof TLRPC.PhotoSize) {
                k = ep5.k((TLRPC.PhotoSize) w, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            ep5 ep5Var = k;
            if (ep5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!ga6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (s67.K2(document, true) || s67.M4(document))) {
                    if (d != null) {
                        df0Var.q(ep5.b(document), str2, d, stickerSetCovered);
                    } else {
                        df0Var.j(ep5.b(document), str2, ep5Var, null, 0, stickerSetCovered);
                    }
                } else if (ep5Var.p == 1) {
                    df0Var.o(ep5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    df0Var.o(ep5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        q34 q34Var = new q34(this, this.d.getContext());
        q34Var.u(hm.L(24.0f), hm.L(24.0f));
        q34Var.setLayerNum(1);
        q34Var.setAspectFit(true);
        q34Var.setLayoutParams(new ja9(hm.L(34.0f), hm.L(34.0f)));
        return new xa9(q34Var);
    }
}
