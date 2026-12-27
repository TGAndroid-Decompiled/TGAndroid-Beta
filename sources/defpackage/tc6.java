package defpackage;

import org.telegram.ui.LaunchActivity;
public final class tc6 implements Runnable {
    public final byte a;
    public final hc6 b;

    public tc6(hc6 hc6Var, byte b) {
        this.a = b;
        this.b = hc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hc6 hc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
        }
    }
}
