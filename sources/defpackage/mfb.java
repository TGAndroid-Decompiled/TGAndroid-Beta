package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class mfb implements Runnable {
    public final byte a;
    public final jz0[] b;
    public final Context c;

    public mfb(Context context, jz0[] jz0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = jz0VarArr;
    }

    @Override
    public final void run() {
        jz0 jz0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        jz0[] jz0VarArr = this.b;
        switch (b) {
            case 0:
                j8b j8bVar = new j8b(context);
                if (!cm.R1() && !cm.v1(jz0VarArr[0].i1) && (jz0Var = jz0VarArr[0]) != null && (eVar = jz0Var.i1) != null) {
                    j8bVar.T(eVar);
                }
                j8bVar.show();
                return;
            case 1:
                jz0VarArr[0].dismiss();
                l21.u(context, on6.M0(2131751994, null));
                return;
            case 2:
                jz0VarArr[0].dismiss();
                l21.w(context, on6.M0(2131751989, null), false);
                return;
            default:
                jz0VarArr[0].dismiss();
                l21.u(context, on6.M0(2131751986, null));
                return;
        }
    }

    public mfb(jz0[] jz0VarArr, Context context, byte b) {
        this.a = b;
        this.b = jz0VarArr;
        this.c = context;
    }
}
