package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class aj9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final ewb d;
    public final nx9 e;

    public aj9(e eVar, Context context, ewb ewbVar, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = ewbVar;
        this.e = nx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.e;
        ewb ewbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 11), ewbVar)).j();
                am.f3(nx9Var);
                return;
            case 1:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 9), ewbVar)).j();
                am.f3(nx9Var);
                return;
            default:
                m41.b0(eVar).c(am.Q2(jh6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 14), ewbVar)).j();
                am.f3(nx9Var);
                return;
        }
    }
}
