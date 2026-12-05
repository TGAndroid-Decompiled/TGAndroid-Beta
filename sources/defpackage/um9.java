package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class um9 implements Runnable {
    public final byte a;
    public final nn9 b;
    public final kl0 c;

    public um9(nn9 nn9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = nn9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                View I1 = nn9Var.Q.I1(kl0Var);
                boolean z = I1 instanceof up9;
                dp9 dp9Var = nn9Var.Q;
                if (z) {
                    ((up9) I1).g(kl0Var, dp9Var.getMapDelegate());
                    return;
                } else {
                    dp9Var.g3.O(false);
                    return;
                }
            case 1:
                dp9 dp9Var2 = nn9Var.Q;
                ArrayList arrayList = dp9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                dp9Var2.d5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                nn9Var.Q.e5(kl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                dp9 dp9Var3 = nn9Var.Q;
                ArrayList arrayList2 = dp9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                dp9Var3.d5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                nn9Var.Q.f5(kl0Var, 0);
                return;
            case 7:
                nn9Var.Q.f5(kl0Var, 1);
                return;
            case 8:
                nn9Var.Q.f5(kl0Var, 2);
                return;
            default:
                nn9Var.Q.f5(kl0Var, 3);
                return;
        }
    }
}
