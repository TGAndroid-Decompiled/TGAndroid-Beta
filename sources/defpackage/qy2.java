package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qy2 extends be9 {
    public final ArrayList c;
    public final ty2 d;

    public qy2(ty2 ty2Var, ArrayList arrayList) {
        this.d = ty2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        sy2 sy2Var = (sy2) ef9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        gf0 gf0Var = sy2Var.a;
        sy2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        tta ttaVar = sy2Var.b;
        if (z) {
            ttaVar.l(fg6.M0(2131748006, null), false);
            gf0Var.setImageResource(2131232052);
            return;
        }
        ttaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
            xnb f = sr3.f(stickerSetCovered.cover, svb.a7, 1.0f, sy2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    gf0Var.o(sr5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    gf0Var.o(sr5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            gf0Var.o(sr5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        gf0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        sy2 sy2Var = new sy2(viewGroup.getContext(), this.d.c0);
        sy2Var.setLayoutParams(new qe9(-2, ul.M(48.0f)));
        return new ef9(sy2Var);
    }
}
