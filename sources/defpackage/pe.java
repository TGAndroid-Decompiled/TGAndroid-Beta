package defpackage;

import android.app.Activity;
import android.content.Context;
public final class pe implements Runnable {
    public final byte a;
    public final ce b;
    public final Context c;

    public pe(ce ceVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = ceVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce ceVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (ceVar != null) {
                    ceVar.dismiss();
                }
                v11.u(context, jh6.M0(2131752870, null));
                return;
            case 1:
                if (ceVar != null) {
                    ceVar.dismiss();
                }
                v11.u(context, jh6.M0(2131752870, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        ceVar.dismiss();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public pe(ce ceVar, Context context, byte b) {
        this.a = b;
        this.b = ceVar;
        this.c = context;
    }
}
