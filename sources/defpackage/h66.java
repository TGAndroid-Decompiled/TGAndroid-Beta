package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h66 implements Runnable {
    public final byte a;
    public final x76 b;

    public h66(x76 x76Var, byte b) {
        this.a = b;
        this.b = x76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x76 x76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    x76Var.run();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    x76Var.run();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    x76Var.run();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
        }
    }
}
