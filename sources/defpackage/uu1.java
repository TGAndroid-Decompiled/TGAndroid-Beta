package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class uu1 implements Runnable {
    public final byte a;
    public final lv1 b;

    public uu1(lv1 lv1Var, byte b) {
        this.a = b;
        this.b = lv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lv1 lv1Var = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = lv1Var.a;
                bw1Var.v5 = null;
                bw1Var.w5 = null;
                return;
            case 1:
                bw1 bw1Var2 = lv1Var.a;
                new dq8((e) bw1Var2, 8, true).show();
                bw1Var2.getMessagesController().N3();
                return;
            case 2:
                bw1 bw1Var3 = lv1Var.a;
                new dq8((e) bw1Var3, 8, true).show();
                bw1Var3.getMessagesController().N3();
                return;
            case 3:
                bw1 bw1Var4 = lv1Var.a;
                new dq8((e) bw1Var4, 8, true).show();
                bw1Var4.getMessagesController().N3();
                return;
            case 4:
                lv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                bw1 bw1Var5 = lv1Var.a;
                bw1Var5.v5 = null;
                bw1Var5.w5 = null;
                return;
            case 6:
                lv1Var.a.a0.o1();
                return;
            case 7:
                lv1Var.a.a0.o1();
                return;
            case 8:
                bw1 bw1Var6 = lv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                bw1Var6.presentFragment(themeActivity);
                return;
            default:
                bw1 bw1Var7 = lv1Var.a;
                bw1Var7.showDialog(new dq8((e) bw1Var7, 39, false));
                return;
        }
    }
}
