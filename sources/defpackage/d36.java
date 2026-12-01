package defpackage;

import org.telegram.ui.LaunchActivity;
public final class d36 implements Runnable {
    public final byte a;
    public final tj5 b;

    public d36(tj5 tj5Var, byte b) {
        this.a = b;
        this.b = tj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj5 tj5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
        }
    }
}
