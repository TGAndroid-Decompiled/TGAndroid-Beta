package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class q1a implements Runnable {
    public final byte a;
    public final t1a b;
    public final Activity c;
    public final bf d;

    public q1a(t1a t1aVar, Activity activity, bf bfVar, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = activity;
        this.d = bfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf bfVar = this.d;
        Activity activity = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.n = false;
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
                if (!activity.isFinishing()) {
                    t1aVar.n = false;
                    try {
                        bfVar.dismiss();
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = rf6.M0(2131689472, null);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.V = M0;
                    bfVar2.X = rf6.M0(2131751673, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
