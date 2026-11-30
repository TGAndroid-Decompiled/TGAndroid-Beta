package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v24 extends k99 {
    public final boolean c;
    public final x24 d;

    public v24(x24 x24Var, boolean z) {
        this.d = x24Var;
        this.c = z;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        x24 x24Var = this.d;
        if (z) {
            arrayList = x24Var.o1;
        } else {
            arrayList = x24Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        io5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        de0 de0Var = (de0) na9Var.a;
        boolean z = this.c;
        x24 x24Var = this.d;
        if (z) {
            arrayList = x24Var.o1;
        } else {
            arrayList = x24Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        de0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = ot6.d0(x24Var.d1).n0(ot6.b0(stickerSetCovered.set), false);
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
                if (y57.B4(document)) {
                    colorFilter = pqb.n0(x24Var.a2);
                } else {
                    colorFilter = null;
                }
                de0Var.setColorFilter(colorFilter);
            }
            TLObject x = tc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            wib d = vp3.d(stickerSetCovered.set.thumbs, pqb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || y57.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = io5.c(tc4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = io5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            io5 io5Var = k;
            if (io5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!l96.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (y57.K2(document, true) || y57.M4(document))) {
                    if (d != null) {
                        de0Var.q(io5.b(document), str2, d, stickerSetCovered);
                    } else {
                        de0Var.j(io5.b(document), str2, io5Var, null, 0, stickerSetCovered);
                    }
                } else if (io5Var.p == 1) {
                    de0Var.o(io5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    de0Var.o(io5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        u24 u24Var = new u24(this, this.d.getContext());
        u24Var.u(gl.M(24.0f), gl.M(24.0f));
        u24Var.setLayerNum(1);
        u24Var.setAspectFit(true);
        u24Var.setLayoutParams(new z99(gl.M(34.0f), gl.M(34.0f)));
        return new na9(u24Var);
    }
}
