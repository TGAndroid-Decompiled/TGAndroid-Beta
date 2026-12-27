package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class fz implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public fz(Object obj, byte b) {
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
                    ((rx1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                c68 c68Var = (c68) obj;
                c68Var.a(this.b);
                c68Var.postDelayed(this, c68Var.Q);
                return;
        }
    }
}
