package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class jx9 implements Runnable {
    public final byte a;
    public final ey9 b;
    public final jn0 c;

    public jx9(ey9 ey9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = ey9Var;
        this.c = jn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                View L1 = ey9Var.T.L1(jn0Var);
                boolean z = L1 instanceof l0a;
                uz9 uz9Var = ey9Var.T;
                if (z) {
                    ((l0a) L1).h(jn0Var, uz9Var.getMapDelegate());
                    return;
                } else {
                    uz9Var.j3.O(false);
                    return;
                }
            case 1:
                uz9 uz9Var2 = ey9Var.T;
                ArrayList arrayList = uz9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                uz9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                ey9Var.T.h5(jn0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                ey9Var.T.h5(jn0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                ey9Var.T.h5(jn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                uz9 uz9Var3 = ey9Var.T;
                ArrayList arrayList2 = uz9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                uz9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                ey9Var.T.i5(jn0Var, 0);
                return;
            case 7:
                ey9Var.T.i5(jn0Var, 1);
                return;
            case 8:
                ey9Var.T.i5(jn0Var, 2);
                return;
            default:
                ey9Var.T.i5(jn0Var, 3);
                return;
        }
    }
}
