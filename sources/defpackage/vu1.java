package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class vu1 implements Runnable {
    public final byte a;
    public final mv1 b;

    public vu1(mv1 mv1Var, byte b) {
        this.a = b;
        this.b = mv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mv1 mv1Var = this.b;
        switch (b) {
            case 0:
                cw1 cw1Var = mv1Var.a;
                cw1Var.v5 = null;
                cw1Var.w5 = null;
                return;
            case 1:
                cw1 cw1Var2 = mv1Var.a;
                new dq8((e) cw1Var2, 8, true).show();
                cw1Var2.getMessagesController().P3();
                return;
            case 2:
                cw1 cw1Var3 = mv1Var.a;
                new dq8((e) cw1Var3, 8, true).show();
                cw1Var3.getMessagesController().P3();
                return;
            case 3:
                cw1 cw1Var4 = mv1Var.a;
                new dq8((e) cw1Var4, 8, true).show();
                cw1Var4.getMessagesController().P3();
                return;
            case 4:
                mv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                cw1 cw1Var5 = mv1Var.a;
                cw1Var5.v5 = null;
                cw1Var5.w5 = null;
                return;
            case 6:
                mv1Var.a.a0.n1();
                return;
            case 7:
                mv1Var.a.a0.n1();
                return;
            case 8:
                cw1 cw1Var6 = mv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                cw1Var6.presentFragment(themeActivity);
                return;
            default:
                cw1 cw1Var7 = mv1Var.a;
                cw1Var7.showDialog(new dq8((e) cw1Var7, 39, false));
                return;
        }
    }
}
