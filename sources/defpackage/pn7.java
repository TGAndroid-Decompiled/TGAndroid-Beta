package defpackage;

import android.app.Activity;
public final class pn7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final ee c;

    public pn7(Activity activity, ee eeVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = eeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        eeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        eeVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
