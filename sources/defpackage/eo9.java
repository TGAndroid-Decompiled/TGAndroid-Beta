package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class eo9 implements Runnable {
    public final byte a;
    public final xo9 b;
    public final nm0 c;

    public eo9(xo9 xo9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = xo9Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                View L1 = xo9Var.T.L1(nm0Var);
                boolean z = L1 instanceof dr9;
                mq9 mq9Var = xo9Var.T;
                if (z) {
                    ((dr9) L1).g(nm0Var, mq9Var.getMapDelegate());
                    return;
                } else {
                    mq9Var.j3.O(false);
                    return;
                }
            case 1:
                mq9 mq9Var2 = xo9Var.T;
                ArrayList arrayList = mq9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mq9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                mq9 mq9Var3 = xo9Var.T;
                ArrayList arrayList2 = mq9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mq9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                xo9Var.T.i5(nm0Var, 0);
                return;
            case 7:
                xo9Var.T.i5(nm0Var, 1);
                return;
            case 8:
                xo9Var.T.i5(nm0Var, 2);
                return;
            default:
                xo9Var.T.i5(nm0Var, 3);
                return;
        }
    }
}
