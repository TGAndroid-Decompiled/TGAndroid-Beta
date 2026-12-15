package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class r6a implements Runnable {
    public final byte a;
    public final v6a b;
    public final Activity c;
    public final de d;

    public r6a(v6a v6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                if (!activity.isFinishing()) {
                    v6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(2131689472, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = ki6.M0(2131751709, null);
                    alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
