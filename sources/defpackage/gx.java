package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class gx implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public gx(Object obj, byte b) {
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
                    ((ov1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                ou7 ou7Var = (ou7) obj;
                ou7Var.a(this.b);
                ou7Var.postDelayed(this, ou7Var.N);
                return;
        }
    }
}
