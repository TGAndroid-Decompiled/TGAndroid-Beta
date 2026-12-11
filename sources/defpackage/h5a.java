package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class h5a implements Runnable {
    public final byte a;
    public final l5a b;
    public final Activity c;
    public final ce d;

    public h5a(l5a l5aVar, Activity activity, ce ceVar, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = activity;
        this.d = ceVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce ceVar = this.d;
        Activity activity = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        ceVar.dismiss();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    l5aVar.n = false;
                    try {
                        ceVar.dismiss();
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = jh6.M0(2131689472, null);
                    ce ceVar2 = alertDialog$Builder.a;
                    ceVar2.S = M0;
                    ceVar2.U = jh6.M0(2131751709, null);
                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
