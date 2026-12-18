package defpackage;

import android.app.Activity;
import android.content.Context;
public final class re implements Runnable {
    public final byte a;
    public final ee b;
    public final Context c;

    public re(ee eeVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = eeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                l21.u(context, on6.M0(2131752870, null));
                return;
            case 1:
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                l21.u(context, on6.M0(2131752870, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        eeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public re(ee eeVar, Context context, byte b) {
        this.a = b;
        this.b = eeVar;
        this.c = context;
    }
}
