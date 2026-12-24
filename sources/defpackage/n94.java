package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n94 extends to9 {
    public final boolean c;
    public final p94 d;

    public n94(p94 p94Var, boolean z) {
        this.d = p94Var;
        this.c = z;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        p94 p94Var = this.d;
        if (z) {
            arrayList = p94Var.r1;
        } else {
            arrayList = p94Var.q1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        xz5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        yg0 yg0Var = (yg0) vp9Var.a;
        boolean z = this.c;
        p94 p94Var = this.d;
        if (z) {
            arrayList = p94Var.r1;
        } else {
            arrayList = p94Var.q1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        yg0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = x57.e0(p94Var.g1).o0(x57.c0(stickerSetCovered.set), false);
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
                if (fi7.N4(document)) {
                    colorFilter = l8c.m0(p94Var.d2);
                } else {
                    colorFilter = null;
                }
                yg0Var.setColorFilter(colorFilter);
            }
            TLObject y = ok4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            q0c d = hw3.d(stickerSetCovered.set.thumbs, l8c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || fi7.Z4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = xz5.c(ok4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = xz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            xz5 xz5Var = k;
            if (xz5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!ol6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (fi7.U2(document, true) || fi7.Z4(document))) {
                    if (d != null) {
                        yg0Var.q(xz5.b(document), str2, d, stickerSetCovered);
                    } else {
                        yg0Var.j(xz5.b(document), str2, xz5Var, null, 0, stickerSetCovered);
                    }
                } else if (xz5Var.p == 1) {
                    yg0Var.o(xz5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    yg0Var.o(xz5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        m94 m94Var = new m94(this, this.d.getContext());
        m94Var.u(cn.M(24.0f), cn.M(24.0f));
        m94Var.setLayerNum(1);
        m94Var.setAspectFit(true);
        m94Var.setLayoutParams(new hp9(cn.M(34.0f), cn.M(34.0f)));
        return new vp9(m94Var);
    }
}
