package defpackage;

import org.telegram.ui.LaunchActivity;
public final class rb6 implements Runnable {
    public final byte a;
    public final xb6 b;

    public rb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
        }
    }
}
