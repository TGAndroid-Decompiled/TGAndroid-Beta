package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class qn9 implements Runnable {
    public final byte a;
    public final ko9 b;
    public final wl0 c;

    public qn9(ko9 ko9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = ko9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                View J1 = ko9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof tq9;
                cq9 cq9Var = ko9Var.Q;
                if (z) {
                    ((tq9) J1).g(wl0Var, cq9Var.getMapDelegate());
                    return;
                } else {
                    cq9Var.h3.O(false);
                    return;
                }
            case 1:
                cq9 cq9Var2 = ko9Var.Q;
                ArrayList arrayList = cq9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                cq9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                ko9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                cq9 cq9Var3 = ko9Var.Q;
                ArrayList arrayList2 = cq9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                cq9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                ko9Var.Q.g5(wl0Var, 0);
                return;
            case 7:
                ko9Var.Q.g5(wl0Var, 1);
                return;
            case 8:
                ko9Var.Q.g5(wl0Var, 2);
                return;
            default:
                ko9Var.Q.g5(wl0Var, 3);
                return;
        }
    }
}
