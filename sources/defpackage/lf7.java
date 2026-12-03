package defpackage;

import android.app.Activity;
public final class lf7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final qd c;

    public lf7(Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        qdVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
