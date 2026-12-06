package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class v4a implements Runnable {
    public final byte a;
    public final z4a b;
    public final Activity c;
    public final wd d;

    public v4a(z4a z4aVar, Activity activity, wd wdVar, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = activity;
        this.d = wdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd wdVar = this.d;
        Activity activity = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        wdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    z4aVar.n = false;
                    try {
                        wdVar.dismiss();
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fg6.M0(2131689472, null);
                    wd wdVar2 = alertDialog$Builder.a;
                    wdVar2.S = M0;
                    wdVar2.U = fg6.M0(2131751708, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
