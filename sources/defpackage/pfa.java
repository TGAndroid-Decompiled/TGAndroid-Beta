package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pfa implements Runnable {
    public final byte a;
    public final tfa b;
    public final Activity c;
    public final df d;

    public pfa(tfa tfaVar, Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = activity;
        this.d = dfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        Activity activity = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    tfaVar.n = false;
                    try {
                        dfVar.dismiss();
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qo6.M0(2131689472, null);
                    df dfVar2 = alertDialog$Builder.a;
                    dfVar2.V = M0;
                    dfVar2.X = qo6.M0(2131751673, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
