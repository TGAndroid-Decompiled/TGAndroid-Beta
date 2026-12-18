package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class hy implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public hy(Object obj, byte b) {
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
                    ((zw1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                s48 s48Var = (s48) obj;
                s48Var.a(this.b);
                s48Var.postDelayed(this, s48Var.Q);
                return;
        }
    }
}
