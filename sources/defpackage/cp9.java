package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class cp9 implements Runnable {
    public final byte a;
    public final wp9 b;
    public final wl0 c;

    public cp9(wp9 wp9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wp9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                View J1 = wp9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof ds9;
                mr9 mr9Var = wp9Var.Q;
                if (z) {
                    ((ds9) J1).g(wl0Var, mr9Var.getMapDelegate());
                    return;
                } else {
                    mr9Var.h3.O(false);
                    return;
                }
            case 1:
                mr9 mr9Var2 = wp9Var.Q;
                ArrayList arrayList = mr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                mr9 mr9Var3 = wp9Var.Q;
                ArrayList arrayList2 = mr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                wp9Var.Q.g5(wl0Var, 0);
                return;
            case 7:
                wp9Var.Q.g5(wl0Var, 1);
                return;
            case 8:
                wp9Var.Q.g5(wl0Var, 2);
                return;
            default:
                wp9Var.Q.g5(wl0Var, 3);
                return;
        }
    }
}
