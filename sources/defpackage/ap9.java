package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ap9 implements Runnable {
    public final byte a;
    public final up9 b;
    public final wl0 c;

    public ap9(up9 up9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = up9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                View J1 = up9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof bs9;
                kr9 kr9Var = up9Var.Q;
                if (z) {
                    ((bs9) J1).g(wl0Var, kr9Var.getMapDelegate());
                    return;
                } else {
                    kr9Var.h3.O(false);
                    return;
                }
            case 1:
                kr9 kr9Var2 = up9Var.Q;
                ArrayList arrayList = kr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                kr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                kr9 kr9Var3 = up9Var.Q;
                ArrayList arrayList2 = kr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                kr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                up9Var.Q.g5(wl0Var, 0);
                return;
            case 7:
                up9Var.Q.g5(wl0Var, 1);
                return;
            case 8:
                up9Var.Q.g5(wl0Var, 2);
                return;
            default:
                up9Var.Q.g5(wl0Var, 3);
                return;
        }
    }
}
