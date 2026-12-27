package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class jw1 implements Runnable {
    public final byte a;
    public final bx1 b;

    public jw1(bx1 bx1Var, byte b) {
        this.a = b;
        this.b = bx1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = bx1Var.a;
                rx1Var.A5 = null;
                rx1Var.B5 = null;
                return;
            case 1:
                rx1 rx1Var2 = bx1Var.a;
                new w19((e) rx1Var2, 8, true).show();
                rx1Var2.getMessagesController().V3();
                return;
            case 2:
                rx1 rx1Var3 = bx1Var.a;
                new w19((e) rx1Var3, 8, true).show();
                rx1Var3.getMessagesController().V3();
                return;
            case 3:
                rx1 rx1Var4 = bx1Var.a;
                new w19((e) rx1Var4, 8, true).show();
                rx1Var4.getMessagesController().V3();
                return;
            case 4:
                bx1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                rx1 rx1Var5 = bx1Var.a;
                rx1Var5.showDialog(new w19((e) rx1Var5, 39, false));
                return;
            case 6:
                rx1 rx1Var6 = bx1Var.a;
                rx1Var6.A5 = null;
                rx1Var6.B5 = null;
                return;
            case 7:
                bx1Var.a.e0.u1();
                return;
            case 8:
                bx1Var.a.e0.u1();
                return;
            default:
                rx1 rx1Var7 = bx1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                rx1Var7.presentFragment(themeActivity);
                return;
        }
    }
}
