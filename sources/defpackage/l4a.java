package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l4a implements Runnable {
    public final byte a;
    public final p4a b;
    public final Activity c;
    public final qd d;

    public l4a(p4a p4aVar, Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = activity;
        this.d = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        Activity activity = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    p4aVar.n = false;
                    try {
                        qdVar.dismiss();
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ag6.M0(2131689472, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M0;
                    qdVar2.U = ag6.M0(2131751707, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
