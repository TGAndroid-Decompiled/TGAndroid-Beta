package defpackage;

import android.graphics.ColorFilter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u34 extends tb9 {
    public final boolean c;
    public final w34 d;

    public u34(w34 w34Var, boolean z) {
        this.d = w34Var;
        this.c = z;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.c;
        w34 w34Var = this.d;
        if (z) {
            arrayList = w34Var.o1;
        } else {
            arrayList = w34Var.n1;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        ArrayList arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        iq5 k;
        int i2;
        String str;
        ColorFilter colorFilter;
        ne0 ne0Var = (ne0) zc9Var.a;
        boolean z = this.c;
        w34 w34Var = this.d;
        if (z) {
            arrayList = w34Var.o1;
        } else {
            arrayList = w34Var.n1;
        }
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i);
        ne0Var.setTag(stickerSetCovered);
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
        } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
            TLRPC.TL_messages_stickerSet n0 = nv6.d0(w34Var.d1).n0(nv6.b0(stickerSetCovered.set), false);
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
                if (z77.B4(document)) {
                    colorFilter = etb.n0(w34Var.a2);
                } else {
                    colorFilter = null;
                }
                ne0Var.setColorFilter(colorFilter);
            }
            TLObject x = ud4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            jlb d = rq3.d(stickerSetCovered.set.thumbs, etb.c7, 0.2f, false);
            if (d != null) {
                d.e = 512;
                d.f = 512;
            }
            if (x == null || z77.M4(document)) {
                x = document;
            }
            boolean z2 = x instanceof TLRPC.Document;
            if (z2) {
                k = iq5.c(ud4.x(document.thumbs, 90, false, null, false), document);
            } else if (x instanceof TLRPC.PhotoSize) {
                k = iq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            } else {
                return;
            }
            iq5 iq5Var = k;
            if (iq5Var != null) {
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
                if (z2 && (z77.K2(document, true) || z77.M4(document))) {
                    if (d != null) {
                        ne0Var.q(iq5.b(document), str2, d, stickerSetCovered);
                    } else {
                        ne0Var.j(iq5.b(document), str2, iq5Var, null, 0, stickerSetCovered);
                    }
                } else if (iq5Var.p == 1) {
                    ne0Var.o(iq5Var, str2, "tgs", d, stickerSetCovered);
                } else {
                    ne0Var.o(iq5Var, null, "webp", d, stickerSetCovered);
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        t34 t34Var = new t34(this, this.d.getContext());
        t34Var.u(gl.M(24.0f), gl.M(24.0f));
        t34Var.setLayerNum(1);
        t34Var.setAspectFit(true);
        t34Var.setLayoutParams(new lc9(gl.M(34.0f), gl.M(34.0f)));
        return new zc9(t34Var);
    }
}
