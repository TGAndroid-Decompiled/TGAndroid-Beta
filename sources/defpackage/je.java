package defpackage;

import android.app.Activity;
import android.content.Context;
public final class je implements Runnable {
    public final byte a;
    public final wd b;
    public final Context c;

    public je(wd wdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = wdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd wdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                q11.u(context, fg6.M0(2131752869, null));
                return;
            case 1:
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                q11.u(context, fg6.M0(2131752869, null));
                return;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        wdVar.dismiss();
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }

    public je(wd wdVar, Context context, byte b) {
        this.a = b;
        this.b = wdVar;
        this.c = context;
    }
}
