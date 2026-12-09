package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class p5a implements Runnable {
    public final byte a;
    public final t5a b;
    public final Activity c;
    public final de d;

    public p5a(t5a t5aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    t5aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = kh6.M0(2131689472, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = kh6.M0(2131751708, null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
