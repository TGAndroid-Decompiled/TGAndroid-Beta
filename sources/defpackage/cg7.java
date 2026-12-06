package defpackage;

import android.app.Activity;
public final class cg7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final wd c;

    public cg7(Activity activity, wd wdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = wdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd wdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        wdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        wdVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
