package defpackage;

import org.telegram.ui.LaunchActivity;
public final class k66 implements Runnable {
    public final byte a;
    public final a86 b;

    public k66(a86 a86Var, byte b) {
        this.a = b;
        this.b = a86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a86 a86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    a86Var.run();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    a86Var.run();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    a86Var.run();
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
        }
    }
}
