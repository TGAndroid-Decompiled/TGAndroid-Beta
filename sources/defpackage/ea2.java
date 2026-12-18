package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ea2 implements Runnable {
    public final byte a;
    public final ta2 b;
    public final mm0 c;

    public ea2(ta2 ta2Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = mm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ky9 ky9Var = ta2Var.N;
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof bz9) {
                    ((bz9) J1).g(mm0Var, ky9Var.getMapDelegate());
                    return;
                } else {
                    ky9Var.k3.O(false);
                    return;
                }
            case 1:
                ta2Var.N.g5(mm0Var, 0);
                return;
            case 2:
                ta2Var.N.g5(mm0Var, 1);
                return;
            case 3:
                ta2Var.N.g5(mm0Var, 2);
                return;
            case 4:
                ta2Var.N.g5(mm0Var, 3);
                return;
            case 5:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                ky9 ky9Var2 = ta2Var.N;
                ArrayList arrayList = ky9.E4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ky9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                ky9 ky9Var3 = ta2Var.N;
                ArrayList arrayList2 = ky9.E4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ky9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
