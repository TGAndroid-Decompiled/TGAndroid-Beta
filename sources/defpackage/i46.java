package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i46 implements Runnable {
    public final byte a;
    public final oh5 b;

    public i46(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
        }
    }
}
