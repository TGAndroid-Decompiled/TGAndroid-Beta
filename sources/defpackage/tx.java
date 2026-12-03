package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class tx implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public tx(Object obj, byte b) {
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
                ev7 ev7Var = (ev7) obj;
                ev7Var.a(this.b);
                ev7Var.postDelayed(this, ev7Var.N);
                return;
        }
    }
}
