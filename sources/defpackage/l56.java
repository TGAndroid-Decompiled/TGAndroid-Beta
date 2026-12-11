package defpackage;

import org.telegram.ui.LaunchActivity;
public final class l56 implements Runnable {
    public final byte a;
    public final b76 b;

    public l56(b76 b76Var, byte b) {
        this.a = b;
        this.b = b76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b76 b76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    b76Var.run();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
        }
    }
}
