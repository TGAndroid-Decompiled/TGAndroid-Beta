package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class uk9 implements Runnable {
    public final byte a;
    public final nl9 b;
    public final xk0 c;

    public uk9(nl9 nl9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = nl9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                View I1 = nl9Var.Q.I1(xk0Var);
                boolean z = I1 instanceof vn9;
                en9 en9Var = nl9Var.Q;
                if (z) {
                    ((vn9) I1).g(xk0Var, en9Var.getMapDelegate());
                    return;
                } else {
                    en9Var.g3.O(false);
                    return;
                }
            case 1:
                en9 en9Var2 = nl9Var.Q;
                ArrayList arrayList = en9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                en9Var2.d5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                nl9Var.Q.e5(xk0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                nl9Var.Q.e5(xk0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                nl9Var.Q.e5(xk0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                en9 en9Var3 = nl9Var.Q;
                ArrayList arrayList2 = en9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                en9Var3.d5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                nl9Var.Q.f5(xk0Var, 0);
                return;
            case 7:
                nl9Var.Q.f5(xk0Var, 1);
                return;
            case 8:
                nl9Var.Q.f5(xk0Var, 2);
                return;
            default:
                nl9Var.Q.f5(xk0Var, 3);
                return;
        }
    }
}
