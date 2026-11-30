package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class hx implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public hx(Object obj, byte b) {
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
                    ((cv1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                kt7 kt7Var = (kt7) obj;
                kt7Var.a(this.b);
                kt7Var.postDelayed(this, kt7Var.N);
                return;
        }
    }
}
