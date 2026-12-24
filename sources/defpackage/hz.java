package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class hz implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public hz(Object obj, byte b) {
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
                    ((yx1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                h68 h68Var = (h68) obj;
                h68Var.a(this.b);
                h68Var.postDelayed(this, h68Var.Q);
                return;
        }
    }
}
