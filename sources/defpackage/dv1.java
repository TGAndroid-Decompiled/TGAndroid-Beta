package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class dv1 implements Runnable {
    public final byte a;
    public final uv1 b;

    public dv1(uv1 uv1Var, byte b) {
        this.a = b;
        this.b = uv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv1 uv1Var = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = uv1Var.a;
                kw1Var.v5 = null;
                kw1Var.w5 = null;
                return;
            case 1:
                kw1 kw1Var2 = uv1Var.a;
                new ys8((e) kw1Var2, 8, true).show();
                kw1Var2.getMessagesController().P3();
                return;
            case 2:
                kw1 kw1Var3 = uv1Var.a;
                new ys8((e) kw1Var3, 8, true).show();
                kw1Var3.getMessagesController().P3();
                return;
            case 3:
                kw1 kw1Var4 = uv1Var.a;
                new ys8((e) kw1Var4, 8, true).show();
                kw1Var4.getMessagesController().P3();
                return;
            case 4:
                uv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                kw1 kw1Var5 = uv1Var.a;
                kw1Var5.v5 = null;
                kw1Var5.w5 = null;
                return;
            case 6:
                uv1Var.a.a0.n1();
                return;
            case 7:
                uv1Var.a.a0.n1();
                return;
            case 8:
                kw1 kw1Var6 = uv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                kw1Var6.presentFragment(themeActivity);
                return;
            default:
                kw1 kw1Var7 = uv1Var.a;
                kw1Var7.showDialog(new ys8((e) kw1Var7, 39, false));
                return;
        }
    }
}
