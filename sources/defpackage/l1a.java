package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l1a implements Runnable {
    public final byte a;
    public final o1a b;
    public final Activity c;
    public final id d;

    public l1a(o1a o1aVar, Activity activity, id idVar, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = activity;
        this.d = idVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id idVar = this.d;
        Activity activity = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        idVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    o1aVar.n = false;
                    try {
                        idVar.dismiss();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xd6.M0(2131689472, null);
                    id idVar2 = alertDialog$Builder.a;
                    idVar2.S = M0;
                    idVar2.U = xd6.M0(2131751707, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
