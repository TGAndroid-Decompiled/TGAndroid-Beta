package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class j5b implements Runnable {
    public final byte a;
    public final qy0[] b;
    public final Context c;

    public j5b(Context context, qy0[] qy0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = qy0VarArr;
    }

    @Override
    public final void run() {
        qy0 qy0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        qy0[] qy0VarArr = this.b;
        switch (b) {
            case 0:
                kya kyaVar = new kya(context);
                if (!ul.Q1() && !ul.u1(qy0VarArr[0].f1) && (qy0Var = qy0VarArr[0]) != null && (eVar = qy0Var.f1) != null) {
                    kyaVar.U(eVar);
                }
                kyaVar.show();
                return;
            case 1:
                qy0VarArr[0].dismiss();
                q11.u(context, fg6.M0(2131751993, null));
                return;
            case 2:
                qy0VarArr[0].dismiss();
                q11.w(context, fg6.M0(2131751988, null), false);
                return;
            default:
                qy0VarArr[0].dismiss();
                q11.u(context, fg6.M0(2131751985, null));
                return;
        }
    }

    public j5b(qy0[] qy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = qy0VarArr;
        this.c = context;
    }
}
