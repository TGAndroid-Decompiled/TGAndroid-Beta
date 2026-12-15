package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fz2 extends cg9 {
    public final ArrayList c;
    public final iz2 d;

    public fz2(iz2 iz2Var, ArrayList arrayList) {
        this.d = iz2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        hz2 hz2Var = (hz2) eh9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        mf0 mf0Var = hz2Var.a;
        hz2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        vva vvaVar = hz2Var.b;
        if (z) {
            vvaVar.l(hi6.M0(2131747973, null), false);
            mf0Var.setImageResource(2131232054);
            return;
        }
        vvaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
            hqb f = ks3.f(stickerSetCovered.cover, cyb.U6, 1.0f, hz2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    mf0Var.o(st5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    mf0Var.o(st5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            mf0Var.o(st5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        mf0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        hz2 hz2Var = new hz2(viewGroup.getContext(), this.d.c0);
        hz2Var.setLayoutParams(new qg9(-2, bm.M(48.0f)));
        return new eh9(hz2Var);
    }
}
