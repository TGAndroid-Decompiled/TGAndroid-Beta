package defpackage;

import org.telegram.ui.LaunchActivity;
public final class e36 implements Runnable {
    public final byte a;
    public final uj5 b;

    public e36(uj5 uj5Var, byte b) {
        this.a = b;
        this.b = uj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uj5 uj5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
        }
    }
}
