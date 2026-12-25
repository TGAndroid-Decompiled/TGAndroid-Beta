package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qw9 implements Runnable {
    public final byte a;
    public final kx9 b;
    public final mn0 c;

    public qw9(kx9 kx9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = kx9Var;
        this.c = mn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                View L1 = kx9Var.T.L1(mn0Var);
                boolean z = L1 instanceof rz9;
                az9 az9Var = kx9Var.T;
                if (z) {
                    ((rz9) L1).h(mn0Var, az9Var.getMapDelegate());
                    return;
                } else {
                    az9Var.j3.O(false);
                    return;
                }
            case 1:
                az9 az9Var2 = kx9Var.T;
                ArrayList arrayList = az9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                az9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                az9 az9Var3 = kx9Var.T;
                ArrayList arrayList2 = az9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                az9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                kx9Var.T.i5(mn0Var, 0);
                return;
            case 7:
                kx9Var.T.i5(mn0Var, 1);
                return;
            case 8:
                kx9Var.T.i5(mn0Var, 2);
                return;
            default:
                kx9Var.T.i5(mn0Var, 3);
                return;
        }
    }
}
