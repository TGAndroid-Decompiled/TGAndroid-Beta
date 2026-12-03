package defpackage;

import android.app.Activity;
public final class jf7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final pd c;

    public jf7(Activity activity, pd pdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = pdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        pdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        pdVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
