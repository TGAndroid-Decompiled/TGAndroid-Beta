package defpackage;

import android.util.Log;
public final class gtd implements Runnable {
    public final byte a;
    public final utd b;

    public gtd(utd utdVar, byte b) {
        this.a = b;
        this.b = utdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        utd utdVar = this.b;
        switch (b) {
            case 0:
                el6 el6Var = utd.i;
                Log.i(el6Var.a, el6Var.d("transfer with type = %d has timed out", Integer.valueOf(utdVar.e)));
                utdVar.b(101);
                return;
            default:
                c09 c09Var = new c09(utdVar, (byte) 29);
                jja jjaVar = utdVar.f;
                n7f.h(jjaVar);
                jjaVar.a(c09Var);
                return;
        }
    }
}
