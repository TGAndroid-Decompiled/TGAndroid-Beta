package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final Activity c;
    public final pd d;

    public e3a(h3a h3aVar, Activity activity, pd pdVar, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = activity;
        this.d = pdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.d;
        Activity activity = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        pdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    h3aVar.n = false;
                    try {
                        pdVar.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = pf6.M0(2131689472, null);
                    pd pdVar2 = alertDialog$Builder.a;
                    pdVar2.S = M0;
                    pdVar2.U = pf6.M0(2131751707, null);
                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
