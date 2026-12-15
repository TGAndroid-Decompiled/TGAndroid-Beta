package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class fy implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public fy(Object obj, byte b) {
        this.a = b;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b = false;
                return;
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((gw1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                ry7 ry7Var = (ry7) obj;
                ry7Var.a(this.b);
                ry7Var.postDelayed(this, ry7Var.N);
                return;
        }
    }
}
