package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class u5a implements Runnable {
    public final byte a;
    public final y5a b;
    public final Activity c;
    public final ze d;

    public u5a(y5a y5aVar, Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = activity;
        this.d = zeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        Activity activity = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    y5aVar.n = false;
                    try {
                        zeVar.dismiss();
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(2131689472, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = ki6.M0(2131751673, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
