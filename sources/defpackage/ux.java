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
                    ((bw1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                pw7 pw7Var = (pw7) obj;
                pw7Var.a(this.b);
                pw7Var.postDelayed(this, pw7Var.N);
                return;
        }
    }
}
