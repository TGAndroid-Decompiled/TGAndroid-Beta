package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class a5b implements Runnable {
    public final byte a;
    public final ly0[] b;
    public final Context c;

    public a5b(Context context, ly0[] ly0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ly0VarArr;
    }

    @Override
    public final void run() {
        ly0 ly0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                bya byaVar = new bya(context);
                if (!pl.Q1() && !pl.u1(ly0VarArr[0].f1) && (ly0Var = ly0VarArr[0]) != null && (eVar = ly0Var.f1) != null) {
                    byaVar.U(eVar);
                }
                byaVar.show();
                return;
            case 1:
                ly0VarArr[0].dismiss();
                l11.u(context, ag6.M0(2131751992, null));
                return;
            case 2:
                ly0VarArr[0].dismiss();
                l11.w(context, ag6.M0(2131751987, null), false);
                return;
            default:
                ly0VarArr[0].dismiss();
                l11.u(context, ag6.M0(2131751984, null));
                return;
        }
    }

    public a5b(ly0[] ly0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ly0VarArr;
        this.c = context;
    }
}
