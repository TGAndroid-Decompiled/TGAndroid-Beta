package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class fn9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final ql0 c;

    public fn9(yn9 yn9Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = ql0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = yn9Var.Q.J1(ql0Var);
                boolean z = J1 instanceof fq9;
                op9 op9Var = yn9Var.Q;
                if (z) {
                    ((fq9) J1).g(ql0Var, op9Var.getMapDelegate());
                    return;
                } else {
                    op9Var.h3.O(false);
                    return;
                }
            case 1:
                op9 op9Var2 = yn9Var.Q;
                ArrayList arrayList = op9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                op9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                yn9Var.Q.f5(ql0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                op9 op9Var3 = yn9Var.Q;
                ArrayList arrayList2 = op9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                op9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                yn9Var.Q.g5(ql0Var, 0);
                return;
            case 7:
                yn9Var.Q.g5(ql0Var, 1);
                return;
            case 8:
                yn9Var.Q.g5(ql0Var, 2);
                return;
            default:
                yn9Var.Q.g5(ql0Var, 3);
                return;
        }
    }
}
