package defpackage;

import org.telegram.ui.LaunchActivity;
public final class n46 implements Runnable {
    public final byte a;
    public final uh5 b;

    public n46(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
        }
    }
}
