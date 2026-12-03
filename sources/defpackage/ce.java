package defpackage;

import android.app.Activity;
import android.content.Context;
public final class ce implements Runnable {
    public final byte a;
    public final pd b;
    public final Context c;

    public ce(pd pdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = pdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                k11.u(context, of6.M0(2131752868, null));
                return;
            case 1:
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                k11.u(context, of6.M0(2131752868, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        pdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public ce(pd pdVar, Context context, byte b) {
        this.a = b;
        this.b = pdVar;
        this.c = context;
    }
}
