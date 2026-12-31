package defpackage;

import android.app.Activity;
public final class it4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final gjd c;

    public it4(Activity activity, gjd gjdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = gjdVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                j4h.u(this.b, this.c.url);
                return;
            default:
                j4h.u(this.b, this.c.url);
                return;
        }
    }
}
