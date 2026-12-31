package defpackage;

import org.telegram.ui.LaunchActivity;
public final class q36 implements Runnable {
    public final byte a;
    public final b36 b;

    public q36(b36 b36Var, byte b) {
        this.a = b;
        this.b = b36Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b36 b36Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    b36Var.run();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    b36Var.run();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
        }
    }
}
