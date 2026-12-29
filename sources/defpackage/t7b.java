package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class t7b implements Runnable {
    public final byte a;
    public final dz0[] b;
    public final Context c;

    public t7b(Context context, dz0[] dz0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = dz0VarArr;
    }

    @Override
    public final void run() {
        dz0 dz0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        dz0[] dz0VarArr = this.b;
        switch (b) {
            case 0:
                r0b r0bVar = new r0b(context);
                if (!nm.S1() && !nm.w1(dz0VarArr[0].i1) && (dz0Var = dz0VarArr[0]) != null && (eVar = dz0Var.i1) != null) {
                    r0bVar.U(eVar);
                }
                r0bVar.show();
                return;
            case 1:
                dz0VarArr[0].dismiss();
                f21.u(context, fj6.M0(2131751958, null));
                return;
            case 2:
                dz0VarArr[0].dismiss();
                f21.w(context, fj6.M0(2131751953, null), false);
                return;
            default:
                dz0VarArr[0].dismiss();
                f21.u(context, fj6.M0(2131751950, null));
                return;
        }
    }

    public t7b(dz0[] dz0VarArr, Context context, byte b) {
        this.a = b;
        this.b = dz0VarArr;
        this.c = context;
    }
}
