package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l94 extends tn9 {
    public final boolean c;
    public final n94 d;

    public l94(n94 n94Var, boolean z) {
        this.d = n94Var;
        this.c = z;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        n94 n94Var = this.d;
        if (z) {
            arrayList = n94Var.r1;
        } else {
            arrayList = n94Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        tz5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        yg0 yg0Var = (yg0) vo9Var.a;
        boolean z = this.c;
        n94 n94Var = this.d;
        if (z) {
            arrayList = n94Var.r1;
        } else {
            arrayList = n94Var.q1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        yg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = i57.e0(n94Var.g1).o0(i57.c0(stickerSetCovered.set), false);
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
                if (qh7.N4(document)) {
                    colorFilter = d7c.m0(n94Var.d2);
                } else {
                    colorFilter = null;
                }
                yg0Var.setColorFilter(colorFilter);
            }
            TLObject y = mk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            jzb d = fw3.d(stickerSetCovered.set.thumbs, d7c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || qh7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = tz5.c(mk4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = tz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            tz5 tz5Var = k;
            if (tz5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!ml6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (qh7.U2(document, true) || qh7.Z4(document))) {
                    if (d != null) {
                        yg0Var.q(tz5.b(document), str2, d, stickerSetCovered);
                    } else {
                        yg0Var.j(tz5.b(document), str2, tz5Var, null, 0, stickerSetCovered);
                    }
                } else if (tz5Var.p == 1) {
                    yg0Var.o(tz5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    yg0Var.o(tz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        k94 k94Var = new k94(this, this.d.getContext());
        k94Var.u(cn.M(24.0f), cn.M(24.0f));
        k94Var.setLayerNum(1);
        k94Var.setAspectFit(true);
        k94Var.setLayoutParams(new ho9(cn.M(34.0f), cn.M(34.0f)));
        return new vo9(k94Var);
    }
}
