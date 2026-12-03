package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ol9 implements Runnable {
    public final byte a;
    public final hm9 b;
    public final kl0 c;

    public ol9(hm9 hm9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = hm9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                View J1 = hm9Var.Q.J1(kl0Var);
                boolean z = J1 instanceof oo9;
                xn9 xn9Var = hm9Var.Q;
                if (z) {
                    ((oo9) J1).g(kl0Var, xn9Var.getMapDelegate());
                    return;
                } else {
                    xn9Var.g3.O(false);
                    return;
                }
            case 1:
                xn9 xn9Var2 = hm9Var.Q;
                ArrayList arrayList = xn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xn9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                hm9Var.Q.f5(kl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                xn9 xn9Var3 = hm9Var.Q;
                ArrayList arrayList2 = xn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xn9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                hm9Var.Q.g5(kl0Var, 0);
                return;
            case 7:
                hm9Var.Q.g5(kl0Var, 1);
                return;
            case 8:
                hm9Var.Q.g5(kl0Var, 2);
                return;
            default:
                hm9Var.Q.g5(kl0Var, 3);
                return;
        }
    }
}
