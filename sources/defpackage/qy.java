package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class qy implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public qy(Object obj, byte b) {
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
                    ((yv1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                wy7 wy7Var = (wy7) obj;
                wy7Var.a(this.b);
                wy7Var.postDelayed(this, wy7Var.Q);
                return;
        }
    }
}
