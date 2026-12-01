package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class hu1 implements Runnable {
    public final byte a;
    public final yu1 b;

    public hu1(yu1 yu1Var, byte b) {
        this.a = b;
        this.b = yu1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                ov1 ov1Var = yu1Var.a;
                ov1Var.v5 = null;
                ov1Var.w5 = null;
                return;
            case 1:
                ov1 ov1Var2 = yu1Var.a;
                new np8((e) ov1Var2, 8, true).show();
                ov1Var2.getMessagesController().O3();
                return;
            case 2:
                ov1 ov1Var3 = yu1Var.a;
                new np8((e) ov1Var3, 8, true).show();
                ov1Var3.getMessagesController().O3();
                return;
            case 3:
                ov1 ov1Var4 = yu1Var.a;
                new np8((e) ov1Var4, 8, true).show();
                ov1Var4.getMessagesController().O3();
                return;
            case 4:
                yu1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                ov1 ov1Var5 = yu1Var.a;
                ov1Var5.v5 = null;
                ov1Var5.w5 = null;
                return;
            case 6:
                yu1Var.a.a0.o1();
                return;
            case 7:
                yu1Var.a.a0.o1();
                return;
            case 8:
                ov1 ov1Var6 = yu1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                ov1Var6.presentFragment(themeActivity);
                return;
            default:
                ov1 ov1Var7 = yu1Var.a;
                ov1Var7.showDialog(new np8((e) ov1Var7, 39, false));
                return;
        }
    }
}
