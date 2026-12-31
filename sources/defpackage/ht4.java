package defpackage;

import android.app.Activity;
public final class ht4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final jt4 d;
    public final String e;
    public final wue f;

    public ht4(Activity activity, int i, jt4 jt4Var, String str, wue wueVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = jt4Var;
        this.e = str;
        this.f = wueVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wue wueVar = this.f;
                jt4 jt4Var = this.d;
                bjf.g(this.b, this.c, jt4Var, this.e, jt4Var.k1, wueVar);
                return;
            default:
                wue wueVar2 = this.f;
                jt4 jt4Var2 = this.d;
                bjf.g(this.b, this.c, jt4Var2, this.e, jt4Var2.k1, wueVar2);
                return;
        }
    }
}
