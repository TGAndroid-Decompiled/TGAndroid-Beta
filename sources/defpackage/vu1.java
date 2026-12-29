package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class vu1 implements Runnable {
    public final byte a;
    public final kv1 b;

    public vu1(kv1 kv1Var, byte b) {
        this.a = b;
        this.b = kv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = kv1Var.a;
                yv1Var.A5 = null;
                yv1Var.B5 = null;
                return;
            case 1:
                yv1 yv1Var2 = kv1Var.a;
                new dv8((e) yv1Var2, 8, true).show();
                yv1Var2.getMessagesController().T3();
                return;
            case 2:
                yv1 yv1Var3 = kv1Var.a;
                new dv8((e) yv1Var3, 8, true).show();
                yv1Var3.getMessagesController().T3();
                return;
            case 3:
                yv1 yv1Var4 = kv1Var.a;
                new dv8((e) yv1Var4, 8, true).show();
                yv1Var4.getMessagesController().T3();
                return;
            case 4:
                kv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                yv1 yv1Var5 = kv1Var.a;
                yv1Var5.showDialog(new dv8((e) yv1Var5, 39, false));
                return;
            case 6:
                yv1 yv1Var6 = kv1Var.a;
                yv1Var6.A5 = null;
                yv1Var6.B5 = null;
                return;
            case 7:
                kv1Var.a.e0.u1();
                return;
            case 8:
                kv1Var.a.e0.u1();
                return;
            default:
                yv1 yv1Var7 = kv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                yv1Var7.presentFragment(themeActivity);
                return;
        }
    }
}
