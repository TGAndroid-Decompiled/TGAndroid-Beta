package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h94 extends no9 {
    public final boolean c;
    public final j94 d;

    public h94(j94 j94Var, boolean z) {
        this.d = j94Var;
        this.c = z;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        j94 j94Var = this.d;
        if (z) {
            arrayList = j94Var.r1;
        } else {
            arrayList = j94Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        oz5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        vg0 vg0Var = (vg0) pp9Var.a;
        boolean z = this.c;
        j94 j94Var = this.d;
        if (z) {
            arrayList = j94Var.r1;
        } else {
            arrayList = j94Var.q1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        vg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = q57.e0(j94Var.g1).o0(q57.c0(stickerSetCovered.set), false);
            if (o0 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = o0.documents;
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
                if (vh7.N4(document)) {
                    colorFilter = ord.m0(j94Var.d2);
                } else {
                    colorFilter = null;
                }
                vg0Var.setColorFilter(colorFilter);
            }
            TLObject y = hk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            j0c d = bw3.d(stickerSetCovered.set.thumbs, ord.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || vh7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = oz5.c(hk4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = oz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            oz5 oz5Var = k;
            if (oz5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!il6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (vh7.U2(document, true) || vh7.Z4(document))) {
                    if (d != null) {
                        vg0Var.q(oz5.b(document), str2, d, stickerSetCovered);
                    } else {
                        vg0Var.j(oz5.b(document), str2, oz5Var, null, 0, stickerSetCovered);
                    }
                } else if (oz5Var.p == 1) {
                    vg0Var.o(oz5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    vg0Var.o(oz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        g94 g94Var = new g94(this, this.d.getContext());
        g94Var.u(an.M(24.0f), an.M(24.0f));
        g94Var.setLayerNum(1);
        g94Var.setAspectFit(true);
        g94Var.setLayoutParams(new bp9(an.M(34.0f), an.M(34.0f)));
        return new pp9(g94Var);
    }
}
