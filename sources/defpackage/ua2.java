package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ua2 implements Runnable {
    public final byte a;
    public final ib2 b;
    public final jn0 c;

    public ua2(ib2 ib2Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = ib2Var;
        this.c = jn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        ib2 ib2Var = this.b;
        switch (b) {
            case 0:
                uz9 uz9Var = ib2Var.N;
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof l0a) {
                    ((l0a) L1).h(jn0Var, uz9Var.getMapDelegate());
                    return;
                } else {
                    uz9Var.j3.O(false);
                    return;
                }
            case 1:
                ib2Var.N.i5(jn0Var, 0);
                return;
            case 2:
                ib2Var.N.i5(jn0Var, 1);
                return;
            case 3:
                ib2Var.N.i5(jn0Var, 2);
                return;
            case 4:
                ib2Var.N.i5(jn0Var, 3);
                return;
            case 5:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                uz9 uz9Var2 = ib2Var.N;
                ArrayList arrayList = uz9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                uz9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                uz9 uz9Var3 = ib2Var.N;
                ArrayList arrayList2 = uz9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                uz9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
