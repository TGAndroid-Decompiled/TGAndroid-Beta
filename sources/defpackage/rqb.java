package defpackage;
public final class rqb implements Runnable {
    public final byte a;
    public final jrb b;
    public final t63 c;

    public rqb(jrb jrbVar, t63 t63Var, byte b) {
        this.a = b;
        this.b = jrbVar;
        this.c = t63Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        t63 t63Var = this.c;
        jrb jrbVar = this.b;
        switch (b) {
            case 0:
                if (!jrbVar.i) {
                    jrbVar.f = t63Var;
                    jrbVar.a();
                    Runnable runnable2 = jrbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (t63Var != null) {
                    jrb.M = jrbVar.b;
                    jrb.N = t63Var;
                }
                if (!jrbVar.i) {
                    jrbVar.f = t63Var;
                    if (t63Var != null && (runnable = jrbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
