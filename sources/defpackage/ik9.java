package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class ik9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final cyb d;
    public final wy9 e;

    public ik9(e eVar, Context context, cyb cybVar, wy9 wy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = cybVar;
        this.e = wy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.e;
        cyb cybVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 11), cybVar)).j();
                bm.f3(wy9Var);
                return;
            case 1:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 9), cybVar)).j();
                bm.f3(wy9Var);
                return;
            default:
                m41.b0(eVar).c(bm.Q2(ki6.M0(2131754480, null), -1, 2, new jh1(context, (byte) 14), cybVar)).j();
                bm.f3(wy9Var);
                return;
        }
    }
}
