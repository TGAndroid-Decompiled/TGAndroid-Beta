package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class m72 implements Runnable {
    public final byte a;
    public final b82 b;
    public final mk0 c;

    public m72(b82 b82Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = mk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                xk9 xk9Var = b82Var.r;
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof ol9) {
                    ((ol9) F1).g(mk0Var, xk9Var.getMapDelegate());
                    return;
                } else {
                    xk9Var.g3.O(false);
                    return;
                }
            case 1:
                b82Var.r.c5(mk0Var, 0);
                return;
            case 2:
                b82Var.r.c5(mk0Var, 1);
                return;
            case 3:
                b82Var.r.c5(mk0Var, 2);
                return;
            case 4:
                b82Var.r.c5(mk0Var, 3);
                return;
            case 5:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                xk9 xk9Var2 = b82Var.r;
                ArrayList arrayList = xk9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk9Var2.a5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                xk9 xk9Var3 = b82Var.r;
                ArrayList arrayList2 = xk9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xk9Var3.a5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
