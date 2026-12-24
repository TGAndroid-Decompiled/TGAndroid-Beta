package defpackage;

import android.app.Activity;
import android.content.Context;
public final class sf implements Runnable {
    public final byte a;
    public final ef b;
    public final Context c;

    public sf(ef efVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = efVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (efVar != null) {
                    efVar.dismiss();
                }
                m31.u(context, xo6.M0(2131752838, null));
                return;
            case 1:
                if (efVar != null) {
                    efVar.dismiss();
                }
                m31.u(context, xo6.M0(2131752838, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        efVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public sf(ef efVar, Context context, byte b) {
        this.a = b;
        this.b = efVar;
        this.c = context;
    }
}
