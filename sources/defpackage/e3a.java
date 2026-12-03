package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final Activity c;
    public final qd d;

    public e3a(h3a h3aVar, Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = activity;
        this.d = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        Activity activity = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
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
                        qdVar.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qf6.M0(2131689472, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M0;
                    qdVar2.U = qf6.M0(2131751707, null);
                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
