package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class m9b implements Runnable {
    public final byte a;
    public final ry0[] b;
    public final Context c;

    public m9b(Context context, ry0[] ry0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ry0VarArr;
    }

    @Override
    public final void run() {
        ry0 ry0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ry0[] ry0VarArr = this.b;
        switch (b) {
            case 0:
                k2b k2bVar = new k2b(context);
                if (!bm.S1() && !bm.w1(ry0VarArr[0].f1) && (ry0Var = ry0VarArr[0]) != null && (eVar = ry0Var.f1) != null) {
                    k2bVar.U(eVar);
                }
                k2bVar.show();
                return;
            case 1:
                ry0VarArr[0].dismiss();
                s11.u(context, wi6.M0(2131751991, null));
                return;
            case 2:
                ry0VarArr[0].dismiss();
                s11.w(context, wi6.M0(2131751986, null), false);
                return;
            default:
                ry0VarArr[0].dismiss();
                s11.u(context, wi6.M0(2131751983, null));
                return;
        }
    }

    public m9b(ry0[] ry0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ry0VarArr;
        this.c = context;
    }
}
