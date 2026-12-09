package defpackage;

import org.telegram.ui.LaunchActivity;
public final class t56 implements Runnable {
    public final byte a;
    public final g76 b;

    public t56(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    g76Var.run();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    g76Var.run();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    g76Var.run();
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
        }
    }
}
