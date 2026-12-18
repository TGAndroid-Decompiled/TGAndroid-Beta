package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class iea implements Runnable {
    public final byte a;
    public final lea b;
    public final Activity c;
    public final ee d;

    public iea(lea leaVar, Activity activity, ee eeVar, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = activity;
        this.d = eeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.d;
        Activity activity = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        eeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    leaVar.n = false;
                    try {
                        eeVar.dismiss();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = on6.M0(2131689472, null);
                    ee eeVar2 = alertDialog$Builder.a;
                    eeVar2.V = M0;
                    eeVar2.X = on6.M0(2131751709, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
