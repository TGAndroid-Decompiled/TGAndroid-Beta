package defpackage;

import android.app.Activity;
import android.content.Context;
public final class gg implements Runnable {
    public final byte a;
    public final bf b;
    public final Context c;

    public gg(bf bfVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = bfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf bfVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                j4h.u(context, rf6.M0(2131752838, null));
                return;
            case 1:
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                j4h.u(context, rf6.M0(2131752838, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        bfVar.dismiss();
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public gg(bf bfVar, Context context, byte b) {
        this.a = b;
        this.b = bfVar;
        this.c = context;
    }
}
