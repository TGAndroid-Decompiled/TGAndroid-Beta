package defpackage;

import android.app.Activity;
public final class th7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final ze c;

    public th7(Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = zeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        zeVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
