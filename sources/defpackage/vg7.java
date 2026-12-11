package defpackage;

import android.app.Activity;
public final class vg7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final ce c;

    public vg7(Activity activity, ce ceVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = ceVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce ceVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        ceVar.dismiss();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        ceVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
        }
    }
}
