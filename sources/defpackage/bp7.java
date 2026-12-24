package defpackage;

import android.app.Activity;
public final class bp7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final ef c;

    public bp7(Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = efVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        efVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
