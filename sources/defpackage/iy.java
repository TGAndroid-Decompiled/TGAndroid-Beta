package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class iy implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public iy(Object obj, byte b) {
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
                    ((zv1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                ns7 ns7Var = (ns7) obj;
                ns7Var.a(this.b);
                ns7Var.postDelayed(this, ns7Var.N);
                return;
        }
    }
}
