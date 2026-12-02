package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class u82 implements Runnable {
    public final byte a;
    public final j92 b;
    public final jl0 c;

    public u82(j92 j92Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = j92Var;
        this.c = jl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                yn9 yn9Var = j92Var.K;
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof po9) {
                    ((po9) J1).g(jl0Var, yn9Var.getMapDelegate());
                    return;
                } else {
                    yn9Var.g3.O(false);
                    return;
                }
            case 1:
                j92Var.K.g5(jl0Var, 0);
                return;
            case 2:
                j92Var.K.g5(jl0Var, 1);
                return;
            case 3:
                j92Var.K.g5(jl0Var, 2);
                return;
            case 4:
                j92Var.K.g5(jl0Var, 3);
                return;
            case 5:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                yn9 yn9Var2 = j92Var.K;
                ArrayList arrayList = yn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                yn9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                yn9 yn9Var3 = j92Var.K;
                ArrayList arrayList2 = yn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                yn9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
