package defpackage;

import org.telegram.ui.LaunchActivity;
public final class b76 implements Runnable {
    public final byte a;
    public final n86 b;

    public b76(n86 n86Var, byte b) {
        this.a = b;
        this.b = n86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n86 n86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.G1;
                try {
                    n86Var.run();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.G1;
                try {
                    n86Var.run();
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
        }
    }
}
