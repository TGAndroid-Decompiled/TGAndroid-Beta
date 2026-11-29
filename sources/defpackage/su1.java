package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class su1 implements Runnable {
    public final byte a;
    public final jv1 b;

    public su1(jv1 jv1Var, byte b) {
        this.a = b;
        this.b = jv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jv1 jv1Var = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = jv1Var.a;
                zv1Var.v5 = null;
                zv1Var.w5 = null;
                return;
            case 1:
                zv1 zv1Var2 = jv1Var.a;
                new jn8((e) zv1Var2, 8, true).show();
                zv1Var2.getMessagesController().P3();
                return;
            case 2:
                zv1 zv1Var3 = jv1Var.a;
                new jn8((e) zv1Var3, 8, true).show();
                zv1Var3.getMessagesController().P3();
                return;
            case 3:
                zv1 zv1Var4 = jv1Var.a;
                new jn8((e) zv1Var4, 8, true).show();
                zv1Var4.getMessagesController().P3();
                return;
            case 4:
                jv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                zv1 zv1Var5 = jv1Var.a;
                zv1Var5.v5 = null;
                zv1Var5.w5 = null;
                return;
            case 6:
                jv1Var.a.a0.q1();
                return;
            case 7:
                jv1Var.a.a0.q1();
                return;
            case 8:
                zv1 zv1Var6 = jv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                zv1Var6.presentFragment(themeActivity);
                return;
            default:
                zv1 zv1Var7 = jv1Var.a;
                zv1Var7.showDialog(new jn8((e) zv1Var7, 39, false));
                return;
        }
    }
}
