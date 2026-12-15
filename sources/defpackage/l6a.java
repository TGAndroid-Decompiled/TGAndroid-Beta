package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l6a implements Runnable {
    public final byte a;
    public final p6a b;
    public final Activity c;
    public final de d;

    public l6a(p6a p6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    p6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fi6.M0(2131689472, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = fi6.M0(2131751709, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
