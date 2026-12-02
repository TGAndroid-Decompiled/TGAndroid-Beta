package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class o3b implements Runnable {
    public final byte a;
    public final ky0[] b;
    public final Context c;

    public o3b(Context context, ky0[] ky0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ky0VarArr;
    }

    @Override
    public final void run() {
        ky0 ky0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ky0[] ky0VarArr = this.b;
        switch (b) {
            case 0:
                owa owaVar = new owa(context);
                if (!ol.P1() && !ol.t1(ky0VarArr[0].f1) && (ky0Var = ky0VarArr[0]) != null && (eVar = ky0Var.f1) != null) {
                    owaVar.U(eVar);
                }
                owaVar.show();
                return;
            case 1:
                ky0VarArr[0].dismiss();
                k11.u(context, pf6.M0(2131751992, null));
                return;
            case 2:
                ky0VarArr[0].dismiss();
                k11.w(context, pf6.M0(2131751987, null), false);
                return;
            default:
                ky0VarArr[0].dismiss();
                k11.u(context, pf6.M0(2131751984, null));
                return;
        }
    }

    public o3b(ky0[] ky0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ky0VarArr;
        this.c = context;
    }
}
