package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class q7a implements Runnable {
    public final byte a;
    public final t7a b;
    public final Activity c;
    public final ze d;

    public q7a(t7a t7aVar, Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = activity;
        this.d = zeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        Activity activity = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    t7aVar.n = false;
                    try {
                        zeVar.dismiss();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fj6.M0(2131689472, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = fj6.M0(2131751673, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
