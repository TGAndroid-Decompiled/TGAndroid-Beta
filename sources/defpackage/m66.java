package defpackage;

import org.telegram.ui.LaunchActivity;
public final class m66 implements Runnable {
    public final byte a;
    public final d86 b;

    public m66(d86 d86Var, byte b) {
        this.a = b;
        this.b = d86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    d86Var.run();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
        }
    }
}
