package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l54 extends ai9 {
    public final boolean c;
    public final n54 d;

    public l54(n54 n54Var, boolean z) {
        this.d = n54Var;
        this.c = z;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        n54 n54Var = this.d;
        if (z) {
            arrayList = n54Var.o1;
        } else {
            arrayList = n54Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        gu5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        mf0 mf0Var = (mf0) cj9Var.a;
        boolean z = this.c;
        n54 n54Var = this.d;
        if (z) {
            arrayList = n54Var.o1;
        } else {
            arrayList = n54Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet o0 = uz6.e0(n54Var.d1).o0(uz6.c0(stickerSetCovered.set), false);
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
                if (fc7.L4(document)) {
                    colorFilter = p0c.m0(n54Var.a2);
                } else {
                    colorFilter = null;
                }
                mf0Var.setColorFilter(colorFilter);
            }
            TLObject y = uf4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            tsb d = os3.d(stickerSetCovered.set.thumbs, p0c.W6, 0.2f, false);
            if (d != null) {
                d.d = 512;
                d.e = 512;
            }
            if (y == null || fc7.X4(document)) {
                y = document;
            }
            boolean z2 = y instanceof TLRPC.Document;
            if (z2) {
                k = gu5.c(uf4.y(document.thumbs, 90, false, null, false), document);
            } else if (y instanceof TLRPC.PhotoSize) {
                k = gu5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            gu5 gu5Var = k;
            if (gu5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!nf6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (fc7.Q2(document, true) || fc7.X4(document))) {
                    if (d != null) {
                        mf0Var.q(gu5.b(document), str2, d, stickerSetCovered);
                    } else {
                        mf0Var.j(gu5.b(document), str2, gu5Var, null, 0, stickerSetCovered);
                    }
                } else if (gu5Var.p == 1) {
                    mf0Var.o(gu5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(gu5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k54 k54Var = new k54(this, this.d.getContext());
        k54Var.u(bm.M(24.0f), bm.M(24.0f));
        k54Var.setLayerNum(1);
        k54Var.setAspectFit(true);
        k54Var.setLayoutParams(new oi9(bm.M(34.0f), bm.M(34.0f)));
        return new cj9(k54Var);
    }
}
