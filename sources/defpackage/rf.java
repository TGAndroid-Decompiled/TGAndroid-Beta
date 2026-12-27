package defpackage;

import android.app.Activity;
import android.content.Context;
public final class rf implements Runnable {
    public final byte a;
    public final df b;
    public final Context c;

    public rf(df dfVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = dfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                g31.u(context, qo6.M0(2131752838, null));
                return;
            case 1:
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                g31.u(context, qo6.M0(2131752838, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        dfVar.dismiss();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public rf(df dfVar, Context context, byte b) {
        this.a = b;
        this.b = dfVar;
        this.c = context;
    }
}
