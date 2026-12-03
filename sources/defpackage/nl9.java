package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class nl9 implements Runnable {
    public final byte a;
    public final gm9 b;
    public final jl0 c;

    public nl9(gm9 gm9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = gm9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                View J1 = gm9Var.Q.J1(jl0Var);
                boolean z = J1 instanceof oo9;
                xn9 xn9Var = gm9Var.Q;
                if (z) {
                    ((oo9) J1).g(jl0Var, xn9Var.getMapDelegate());
                    return;
                } else {
                    xn9Var.g3.O(false);
                    return;
                }
            case 1:
                xn9 xn9Var2 = gm9Var.Q;
                ArrayList arrayList = xn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xn9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                xn9 xn9Var3 = gm9Var.Q;
                ArrayList arrayList2 = xn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xn9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                gm9Var.Q.g5(jl0Var, 0);
                return;
            case 7:
                gm9Var.Q.g5(jl0Var, 1);
                return;
            case 8:
                gm9Var.Q.g5(jl0Var, 2);
                return;
            default:
                gm9Var.Q.g5(jl0Var, 3);
                return;
        }
    }
}
