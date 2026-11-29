package defpackage;

import android.app.Activity;
import android.content.Context;
public final class ve implements Runnable {
    public final byte a;
    public final ie b;
    public final Context c;

    public ve(ie ieVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = ieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie ieVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                m11.u(context, nd6.M0(2131752844, null));
                return;
            case 1:
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                m11.u(context, nd6.M0(2131752844, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        ieVar.dismiss();
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public ve(ie ieVar, Context context, byte b) {
        this.a = b;
        this.b = ieVar;
        this.c = context;
    }
}
