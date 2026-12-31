package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class my implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public my(Object obj, byte b) {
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
                    ((wu1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                vv7 vv7Var = (vv7) obj;
                vv7Var.a(this.b);
                vv7Var.postDelayed(this, vv7Var.Q);
                return;
        }
    }
}
