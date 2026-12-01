package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class u2b implements Runnable {
    public final byte a;
    public final yx0[] b;
    public final Context c;

    public u2b(Context context, yx0[] yx0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = yx0VarArr;
    }

    @Override
    public final void run() {
        yx0 yx0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        yx0[] yx0VarArr = this.b;
        switch (b) {
            case 0:
                uva uvaVar = new uva(context);
                if (!gl.P1() && !gl.t1(yx0VarArr[0].f1) && (yx0Var = yx0VarArr[0]) != null && (eVar = yx0Var.f1) != null) {
                    uvaVar.U(eVar);
                }
                uvaVar.show();
                return;
            case 1:
                yx0VarArr[0].dismiss();
                y01.u(context, ve6.M0(2131751992, null));
                return;
            case 2:
                yx0VarArr[0].dismiss();
                y01.w(context, ve6.M0(2131751987, null), false);
                return;
            default:
                yx0VarArr[0].dismiss();
                y01.u(context, ve6.M0(2131751984, null));
                return;
        }
    }

    public u2b(yx0[] yx0VarArr, Context context, byte b) {
        this.a = b;
        this.b = yx0VarArr;
        this.c = context;
    }
}
