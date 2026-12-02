package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sx2 extends tb9 {
    public final ArrayList c;
    public final vx2 d;

    public sx2(vx2 vx2Var, ArrayList arrayList) {
        this.d = vx2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        ux2 ux2Var = (ux2) zc9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        ne0 ne0Var = ux2Var.a;
        ux2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        era eraVar = ux2Var.b;
        if (z) {
            eraVar.l(ue6.M0(2131748005, null), false);
            ne0Var.setImageResource(2131232052);
            return;
        }
        eraVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            jlb f = rq3.f(stickerSetCovered.cover, etb.a7, 1.0f, ux2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    ne0Var.o(iq5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    ne0Var.o(iq5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            ne0Var.o(iq5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        ne0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        ux2 ux2Var = new ux2(viewGroup.getContext(), this.d.c0);
        ux2Var.setLayoutParams(new lc9(-2, gl.M(48.0f)));
        return new zc9(ux2Var);
    }
}
