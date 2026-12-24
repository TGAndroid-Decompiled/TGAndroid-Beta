package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class qw1 implements Runnable {
    public final byte a;
    public final ix1 b;

    public qw1(ix1 ix1Var, byte b) {
        this.a = b;
        this.b = ix1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix1 ix1Var = this.b;
        switch (b) {
            case 0:
                yx1 yx1Var = ix1Var.a;
                yx1Var.z5 = null;
                yx1Var.A5 = null;
                return;
            case 1:
                yx1 yx1Var2 = ix1Var.a;
                new z19((e) yx1Var2, 8, true).show();
                yx1Var2.getMessagesController().T3();
                return;
            case 2:
                yx1 yx1Var3 = ix1Var.a;
                new z19((e) yx1Var3, 8, true).show();
                yx1Var3.getMessagesController().T3();
                return;
            case 3:
                yx1 yx1Var4 = ix1Var.a;
                new z19((e) yx1Var4, 8, true).show();
                yx1Var4.getMessagesController().T3();
                return;
            case 4:
                ix1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                yx1 yx1Var5 = ix1Var.a;
                yx1Var5.z5 = null;
                yx1Var5.A5 = null;
                return;
            case 6:
                ix1Var.a.e0.u1();
                return;
            case 7:
                ix1Var.a.e0.u1();
                return;
            case 8:
                yx1 yx1Var6 = ix1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                yx1Var6.presentFragment(themeActivity);
                return;
            default:
                yx1 yx1Var7 = ix1Var.a;
                yx1Var7.showDialog(new z19((e) yx1Var7, 39, false));
                return;
        }
    }
}
