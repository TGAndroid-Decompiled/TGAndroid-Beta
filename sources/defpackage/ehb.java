package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class ehb implements Runnable {
    public final byte a;
    public final d01[] b;
    public final Context c;

    public ehb(Context context, d01[] d01VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = d01VarArr;
    }

    @Override
    public final void run() {
        d01 d01Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                y9b y9bVar = new y9b(context);
                if (!an.S1() && !an.w1(d01VarArr[0].i1) && (d01Var = d01VarArr[0]) != null && (eVar = d01Var.i1) != null) {
                    y9bVar.U(eVar);
                }
                y9bVar.show();
                return;
            case 1:
                d01VarArr[0].dismiss();
                g31.u(context, qo6.M0(2131751958, null));
                return;
            case 2:
                d01VarArr[0].dismiss();
                g31.w(context, qo6.M0(2131751953, null), false);
                return;
            default:
                d01VarArr[0].dismiss();
                g31.u(context, qo6.M0(2131751950, null));
                return;
        }
    }

    public ehb(d01[] d01VarArr, Context context, byte b) {
        this.a = b;
        this.b = d01VarArr;
        this.c = context;
    }
}
