package defpackage;

import android.app.Activity;
public final class te7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final bf c;

    public te7(Activity activity, bf bfVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = bfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf bfVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        bfVar.dismiss();
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        bfVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
