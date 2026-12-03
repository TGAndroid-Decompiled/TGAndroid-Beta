package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class ux implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public ux(Object obj, byte b) {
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
                    ((cw1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                fv7 fv7Var = (fv7) obj;
                fv7Var.a(this.b);
                fv7Var.postDelayed(this, fv7Var.N);
                return;
        }
    }
}
