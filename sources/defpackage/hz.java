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
                    ((wx1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                t58 t58Var = (t58) obj;
                t58Var.a(this.b);
                t58Var.postDelayed(this, t58Var.Q);
                return;
        }
    }
}
