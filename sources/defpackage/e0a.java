package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e0a implements Runnable {
    public final byte a;
    public final h0a b;
    public final Activity c;
    public final hd d;

    public e0a(h0a h0aVar, Activity activity, hd hdVar, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = activity;
        this.d = hdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        Activity activity = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    h0aVar.n = false;
                    try {
                        hdVar.dismiss();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = sc6.M0(2131689472, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M0;
                    hdVar2.U = sc6.M0(2131751707, null);
                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
