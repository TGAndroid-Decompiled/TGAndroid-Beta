package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ol9 implements Runnable {
    public final byte a;
    public final hm9 b;
    public final jl0 c;

    public ol9(hm9 hm9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = hm9Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                View J1 = hm9Var.Q.J1(jl0Var);
                boolean z = J1 instanceof po9;
                yn9 yn9Var = hm9Var.Q;
                if (z) {
                    ((po9) J1).g(jl0Var, yn9Var.getMapDelegate());
                    return;
                } else {
                    yn9Var.g3.O(false);
                    return;
                }
            case 1:
                yn9 yn9Var2 = hm9Var.Q;
                ArrayList arrayList = yn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                yn9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                hm9Var.Q.f5(jl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                yn9 yn9Var3 = hm9Var.Q;
                ArrayList arrayList2 = yn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                yn9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                hm9Var.Q.g5(jl0Var, 0);
                return;
            case 7:
                hm9Var.Q.g5(jl0Var, 1);
                return;
            case 8:
                hm9Var.Q.g5(jl0Var, 2);
                return;
            default:
                hm9Var.Q.g5(jl0Var, 3);
                return;
        }
    }
}
