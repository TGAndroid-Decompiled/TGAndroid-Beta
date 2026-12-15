package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k54 extends zf9 {
    public final boolean c;
    public final m54 d;

    public k54(m54 m54Var, boolean z) {
        this.d = m54Var;
        this.c = z;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        m54 m54Var = this.d;
        if (z) {
            arrayList = m54Var.o1;
        } else {
            arrayList = m54Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        qt5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        mf0 mf0Var = (mf0) bh9Var.a;
        boolean z = this.c;
        m54 m54Var = this.d;
        if (z) {
            arrayList = m54Var.o1;
        } else {
            arrayList = m54Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        mf0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = my6.d0(m54Var.d1).n0(my6.b0(stickerSetCovered.set), false);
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
                if (xa7.D4(document)) {
                    colorFilter = vxb.l0(m54Var.a2);
                } else {
                    colorFilter = null;
                }
                mf0Var.setColorFilter(colorFilter);
            }
            TLObject x = uf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            aqb d = is3.d(stickerSetCovered.set.thumbs, vxb.W6, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || xa7.P4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = qt5.c(uf4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = qt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            qt5 qt5Var = k;
            if (qt5Var != null) {
                if (z) {
                    i2 = 16388;
                } else {
                    i2 = 1;
                }
                if (!we6.e(i2)) {
                    str = "30_30_firstframe";
                } else {
                    str = "30_30";
                }
                String str2 = str;
                if (z2 && (xa7.M2(document, true) || xa7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(qt5.b(document), str2, d, stickerSetCovered);
                    } else {
                        mf0Var.j(qt5.b(document), str2, qt5Var, null, 0, stickerSetCovered);
                    }
                } else if (qt5Var.p == 1) {
                    mf0Var.o(qt5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    mf0Var.o(qt5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        j54 j54Var = new j54(this, this.d.getContext());
        j54Var.u(bm.M(24.0f), bm.M(24.0f));
        j54Var.setLayerNum(1);
        j54Var.setAspectFit(true);
        j54Var.setLayoutParams(new ng9(bm.M(34.0f), bm.M(34.0f)));
        return new bh9(j54Var);
    }
}
