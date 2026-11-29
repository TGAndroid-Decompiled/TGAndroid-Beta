package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class m0a implements Runnable {
    public final byte a;
    public final p0a b;
    public final Activity c;
    public final ie d;

    public m0a(p0a p0aVar, Activity activity, ie ieVar, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = activity;
        this.d = ieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie ieVar = this.d;
        Activity activity = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        ieVar.dismiss();
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    p0aVar.n = false;
                    try {
                        ieVar.dismiss();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = nd6.M0(2131689472, null);
                    ie ieVar2 = alertDialog$Builder.a;
                    ieVar2.S = M0;
                    ieVar2.U = nd6.M0(2131751683, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
