package defpackage;

import android.app.Activity;
public final class vh7 implements Runnable {
    public final byte a;
    public final Activity b;
    public final de c;

    public vh7(Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    if (!activity.isFinishing()) {
                        deVar.dismiss();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
