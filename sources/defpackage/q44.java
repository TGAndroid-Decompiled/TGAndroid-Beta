package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q44 extends sd9 {
    public final boolean c;
    public final s44 d;

    public q44(s44 s44Var, boolean z) {
        this.d = s44Var;
        this.c = z;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        s44 s44Var = this.d;
        if (z) {
            arrayList = s44Var.o1;
        } else {
            arrayList = s44Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        lr5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        bf0 bf0Var = (bf0) ue9Var.a;
        boolean z = this.c;
        s44 s44Var = this.d;
        if (z) {
            arrayList = s44Var.o1;
        } else {
            arrayList = s44Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        bf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = sw6.d0(s44Var.d1).n0(sw6.b0(stickerSetCovered.set), false);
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
                if (e97.C4(document)) {
                    colorFilter = lvb.n0(s44Var.a2);
                } else {
                    colorFilter = null;
                }
                bf0Var.setColorFilter(colorFilter);
            }
            TLObject x = ze4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            pnb d = nr3.d(stickerSetCovered.set.thumbs, lvb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || e97.N4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = lr5.c(ze4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = lr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            lr5 lr5Var = k;
            if (lr5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!rc6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (e97.L2(document, true) || e97.N4(document))) {
                    if (d != null) {
                        bf0Var.q(lr5.b(document), str2, d, stickerSetCovered);
                    } else {
                        bf0Var.j(lr5.b(document), str2, lr5Var, null, 0, stickerSetCovered);
                    }
                } else if (lr5Var.p == 1) {
                    bf0Var.o(lr5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    bf0Var.o(lr5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        p44 p44Var = new p44(this, this.d.getContext());
        p44Var.u(pl.M(24.0f), pl.M(24.0f));
        p44Var.setLayerNum(1);
        p44Var.setAspectFit(true);
        p44Var.setLayoutParams(new ge9(pl.M(34.0f), pl.M(34.0f)));
        return new ue9(p44Var);
    }
}
