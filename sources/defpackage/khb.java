package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class khb implements Runnable {
    public final byte a;
    public final i01[] b;
    public final Context c;

    public khb(Context context, i01[] i01VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = i01VarArr;
    }

    @Override
    public final void run() {
        i01 i01Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        i01[] i01VarArr = this.b;
        switch (b) {
            case 0:
                fab fabVar = new fab(context);
                if (!cn.S1() && !cn.w1(i01VarArr[0].i1) && (i01Var = i01VarArr[0]) != null && (eVar = i01Var.i1) != null) {
                    fabVar.U(eVar);
                }
                fabVar.show();
                return;
            case 1:
                i01VarArr[0].dismiss();
                m31.u(context, xo6.M0(2131751958, null));
                return;
            case 2:
                i01VarArr[0].dismiss();
                m31.w(context, xo6.M0(2131751953, null), false);
                return;
            default:
                i01VarArr[0].dismiss();
                m31.u(context, xo6.M0(2131751950, null));
                return;
        }
    }

    public khb(i01[] i01VarArr, Context context, byte b) {
        this.a = b;
        this.b = i01VarArr;
        this.c = context;
    }
}
