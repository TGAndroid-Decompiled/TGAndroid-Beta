package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class v82 implements Runnable {
    public final byte a;
    public final k92 b;
    public final kl0 c;

    public v82(k92 k92Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = k92Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        k92 k92Var = this.b;
        switch (b) {
            case 0:
                xn9 xn9Var = k92Var.K;
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof oo9) {
                    ((oo9) J1).g(kl0Var, xn9Var.getMapDelegate());
                    return;
                } else {
                    xn9Var.g3.O(false);
                    return;
                }
            case 1:
                k92Var.K.g5(kl0Var, 0);
                return;
            case 2:
                k92Var.K.g5(kl0Var, 1);
                return;
            case 3:
                k92Var.K.g5(kl0Var, 2);
                return;
            case 4:
                k92Var.K.g5(kl0Var, 3);
                return;
            case 5:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                xn9 xn9Var2 = k92Var.K;
                ArrayList arrayList = xn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xn9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                xn9 xn9Var3 = k92Var.K;
                ArrayList arrayList2 = xn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xn9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                k92Var.K.f5(kl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
