package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o6a implements Runnable {
    public final byte a;
    public final s6a b;
    public final Activity c;
    public final de d;

    public o6a(s6a s6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                s6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    s6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = hi6.M0(2131689472, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = hi6.M0(2131751709, null);
                    alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
