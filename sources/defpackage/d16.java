package defpackage;

import org.telegram.ui.LaunchActivity;
public final class d16 implements Runnable {
    public final byte a;
    public final sh5 b;

    public d16(sh5 sh5Var, byte b) {
        this.a = b;
        this.b = sh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sh5 sh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
        }
    }
}
