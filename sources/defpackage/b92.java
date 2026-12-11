package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class b92 implements Runnable {
    public final byte a;
    public final q92 b;
    public final wl0 c;

    public b92(q92 q92Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = q92Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        q92 q92Var = this.b;
        switch (b) {
            case 0:
                cq9 cq9Var = q92Var.K;
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof tq9) {
                    ((tq9) J1).g(wl0Var, cq9Var.getMapDelegate());
                    return;
                } else {
                    cq9Var.h3.O(false);
                    return;
                }
            case 1:
                q92Var.K.g5(wl0Var, 0);
                return;
            case 2:
                q92Var.K.g5(wl0Var, 1);
                return;
            case 3:
                q92Var.K.g5(wl0Var, 2);
                return;
            case 4:
                q92Var.K.g5(wl0Var, 3);
                return;
            case 5:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                cq9 cq9Var2 = q92Var.K;
                ArrayList arrayList = cq9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                cq9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                cq9 cq9Var3 = q92Var.K;
                ArrayList arrayList2 = cq9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                cq9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
