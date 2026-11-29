package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class q0b implements Runnable {
    public final byte a;
    public final my0[] b;
    public final Context c;

    public q0b(Context context, my0[] my0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = my0VarArr;
    }

    @Override
    public final void run() {
        my0 my0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        my0[] my0VarArr = this.b;
        switch (b) {
            case 0:
                rta rtaVar = new rta(context);
                if (!hm.O1() && !hm.s1(my0VarArr[0].i1) && (my0Var = my0VarArr[0]) != null && (eVar = my0Var.i1) != null) {
                    rtaVar.Y(eVar);
                }
                rtaVar.show();
                return;
            case 1:
                my0VarArr[0].dismiss();
                m11.u(context, nd6.M0(2131751968, null));
                return;
            case 2:
                my0VarArr[0].dismiss();
                m11.w(context, nd6.M0(2131751963, null), false);
                return;
            default:
                my0VarArr[0].dismiss();
                m11.u(context, nd6.M0(2131751960, null));
                return;
        }
    }

    public q0b(my0[] my0VarArr, Context context, byte b) {
        this.a = b;
        this.b = my0VarArr;
        this.c = context;
    }
}
