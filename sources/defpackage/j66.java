package defpackage;

import org.telegram.ui.LaunchActivity;
public final class j66 implements Runnable {
    public final byte a;
    public final z76 b;

    public j66(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    z76Var.run();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
        }
    }
}
