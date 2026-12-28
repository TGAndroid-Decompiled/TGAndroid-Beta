package defpackage;

import android.app.Activity;
import android.content.Context;
public final class eg implements Runnable {
    public final byte a;
    public final ze b;
    public final Context c;

    public eg(ze zeVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = zeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                e21.u(context, ki6.M0(2131752838, null));
                return;
            case 1:
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                e21.u(context, ki6.M0(2131752838, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        zeVar.dismiss();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public eg(ze zeVar, Context context, byte b) {
        this.a = b;
        this.b = zeVar;
        this.c = context;
    }
}
