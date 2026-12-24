package defpackage;

import org.telegram.ui.LaunchActivity;
public final class dd6 implements Runnable {
    public final byte a;
    public final pc6 b;

    public dd6(pc6 pc6Var, byte b) {
        this.a = b;
        this.b = pc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
        }
    }
}
