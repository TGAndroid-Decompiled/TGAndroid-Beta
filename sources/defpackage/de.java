package defpackage;

import android.app.Activity;
import android.content.Context;
public final class de implements Runnable {
    public final byte a;
    public final qd b;
    public final Context c;

    public de(qd qdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u(context, ag6.M0(2131752868, null));
                return;
            case 1:
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u(context, ag6.M0(2131752868, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        qdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public de(qd qdVar, Context context, byte b) {
        this.a = b;
        this.b = qdVar;
        this.c = context;
    }
}
