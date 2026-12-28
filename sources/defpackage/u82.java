package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class u82 implements Runnable {
    public final byte a;
    public final h92 b;
    public final nm0 c;

    public u82(h92 h92Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = h92Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        h92 h92Var = this.b;
        switch (b) {
            case 0:
                mq9 mq9Var = h92Var.N;
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof dr9) {
                    ((dr9) L1).g(nm0Var, mq9Var.getMapDelegate());
                    return;
                } else {
                    mq9Var.j3.O(false);
                    return;
                }
            case 1:
                h92Var.N.i5(nm0Var, 0);
                return;
            case 2:
                h92Var.N.i5(nm0Var, 1);
                return;
            case 3:
                h92Var.N.i5(nm0Var, 2);
                return;
            case 4:
                h92Var.N.i5(nm0Var, 3);
                return;
            case 5:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                mq9 mq9Var2 = h92Var.N;
                ArrayList arrayList = mq9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mq9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                mq9 mq9Var3 = h92Var.N;
                ArrayList arrayList2 = mq9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mq9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
