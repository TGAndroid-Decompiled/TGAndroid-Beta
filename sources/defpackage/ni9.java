package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ni9 implements Runnable {
    public final byte a;
    public final gj9 b;
    public final mk0 c;

    public ni9(gj9 gj9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = gj9Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                View F1 = gj9Var.Q.F1(mk0Var);
                boolean z = F1 instanceof ol9;
                xk9 xk9Var = gj9Var.Q;
                if (z) {
                    ((ol9) F1).g(mk0Var, xk9Var.getMapDelegate());
                    return;
                } else {
                    xk9Var.g3.O(false);
                    return;
                }
            case 1:
                xk9 xk9Var2 = gj9Var.Q;
                ArrayList arrayList = xk9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xk9Var2.a5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                xk9 xk9Var3 = gj9Var.Q;
                ArrayList arrayList2 = xk9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk9Var3.a5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                gj9Var.Q.c5(mk0Var, 0);
                return;
            case 7:
                gj9Var.Q.c5(mk0Var, 1);
                return;
            case 8:
                gj9Var.Q.c5(mk0Var, 2);
                return;
            default:
                gj9Var.Q.c5(mk0Var, 3);
                return;
        }
    }
}
