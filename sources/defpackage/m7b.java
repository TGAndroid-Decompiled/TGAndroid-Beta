package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class m7b implements Runnable {
    public final byte a;
    public final vy0[] b;
    public final Context c;

    public m7b(Context context, vy0[] vy0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = vy0VarArr;
    }

    @Override
    public final void run() {
        vy0 vy0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                k0b k0bVar = new k0b(context);
                if (!bm.R1() && !bm.v1(vy0VarArr[0].f1) && (vy0Var = vy0VarArr[0]) != null && (eVar = vy0Var.f1) != null) {
                    k0bVar.U(eVar);
                }
                k0bVar.show();
                return;
            case 1:
                vy0VarArr[0].dismiss();
                v11.u(context, fi6.M0(2131751994, null));
                return;
            case 2:
                vy0VarArr[0].dismiss();
                v11.w(context, fi6.M0(2131751989, null), false);
                return;
            default:
                vy0VarArr[0].dismiss();
                v11.u(context, fi6.M0(2131751986, null));
                return;
        }
    }

    public m7b(vy0[] vy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = context;
    }
}
