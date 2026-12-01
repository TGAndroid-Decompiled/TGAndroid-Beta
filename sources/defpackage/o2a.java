package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o2a implements Runnable {
    public final byte a;
    public final r2a b;
    public final Activity c;
    public final hd d;

    public o2a(r2a r2aVar, Activity activity, hd hdVar, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = activity;
        this.d = hdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        Activity activity = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    r2aVar.n = false;
                    try {
                        hdVar.dismiss();
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ue6.M0(2131689472, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M0;
                    hdVar2.U = ue6.M0(2131751707, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
