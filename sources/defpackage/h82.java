package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class h82 implements Runnable {
    public final byte a;
    public final w82 b;
    public final xk0 c;

    public h82(w82 w82Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = w82Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        w82 w82Var = this.b;
        switch (b) {
            case 0:
                hn9 hn9Var = w82Var.K;
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof yn9) {
                    ((yn9) I1).g(xk0Var, hn9Var.getMapDelegate());
                    return;
                } else {
                    hn9Var.g3.O(false);
                    return;
                }
            case 1:
                w82Var.K.f5(xk0Var, 0);
                return;
            case 2:
                w82Var.K.f5(xk0Var, 1);
                return;
            case 3:
                w82Var.K.f5(xk0Var, 2);
                return;
            case 4:
                w82Var.K.f5(xk0Var, 3);
                return;
            case 5:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                hn9 hn9Var2 = w82Var.K;
                ArrayList arrayList = hn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                hn9Var2.d5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                hn9 hn9Var3 = w82Var.K;
                ArrayList arrayList2 = hn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                hn9Var3.d5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
