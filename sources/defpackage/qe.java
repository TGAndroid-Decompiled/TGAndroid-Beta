package defpackage;

import android.app.Activity;
import android.content.Context;
public final class qe implements Runnable {
    public final byte a;
    public final de b;
    public final Context c;

    public qe(de deVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (deVar != null) {
                    deVar.dismiss();
                }
                v11.u(context, hi6.M0(2131752870, null));
                return;
            case 1:
                if (deVar != null) {
                    deVar.dismiss();
                }
                v11.u(context, hi6.M0(2131752870, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        deVar.dismiss();
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public qe(de deVar, Context context, byte b) {
        this.a = b;
        this.b = deVar;
        this.c = context;
    }
}
