package defpackage;

import android.app.Activity;
public final class kd7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final ie c;

    public kd7(Activity activity, ie ieVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = ieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie ieVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        ieVar.dismiss();
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        ieVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
