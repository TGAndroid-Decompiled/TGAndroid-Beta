package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class n8a implements Runnable {
    public final byte a;
    public final q8a b;
    public final Activity c;
    public final de d;

    public n8a(q8a q8aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.n = false;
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
                    q8aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = wi6.M0(2131689472, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = wi6.M0(2131751706, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    return;
                }
                return;
        }
    }
}
