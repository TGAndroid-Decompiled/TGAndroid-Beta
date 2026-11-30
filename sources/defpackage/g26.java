package defpackage;

import org.telegram.ui.LaunchActivity;
public final class g26 implements Runnable {
    public final byte a;
    public final qi5 b;

    public g26(qi5 qi5Var, byte b) {
        this.a = b;
        this.b = qi5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi5 qi5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
        }
    }
}
