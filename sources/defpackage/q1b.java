package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class q1b implements Runnable {
    public final byte a;
    public final nx0[] b;
    public final Context c;

    public q1b(Context context, nx0[] nx0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = nx0VarArr;
    }

    @Override
    public final void run() {
        nx0 nx0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        nx0[] nx0VarArr = this.b;
        switch (b) {
            case 0:
                qua quaVar = new qua(context);
                if (!hl.P1() && !hl.t1(nx0VarArr[0].i1) && (nx0Var = nx0VarArr[0]) != null && (eVar = nx0Var.i1) != null) {
                    quaVar.Y(eVar);
                }
                quaVar.show();
                return;
            case 1:
                nx0VarArr[0].dismiss();
                n01.u(context, xd6.M0(2131751992, null));
                return;
            case 2:
                nx0VarArr[0].dismiss();
                n01.w(context, xd6.M0(2131751987, null), false);
                return;
            default:
                nx0VarArr[0].dismiss();
                n01.u(context, xd6.M0(2131751984, null));
                return;
        }
    }

    public q1b(nx0[] nx0VarArr, Context context, byte b) {
        this.a = b;
        this.b = nx0VarArr;
        this.c = context;
    }
}
