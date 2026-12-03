package defpackage;
public final class l33 implements Runnable {
    public final byte a;
    public final p33 b;
    public final t23 c;

    public l33(p33 p33Var, t23 t23Var, byte b) {
        this.a = b;
        this.b = p33Var;
        this.c = t23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p33 p33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = p33Var.f;
                if (f43Var != null) {
                    f43Var.a(obj);
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = p33Var.f;
                if (f43Var2 != null) {
                    if (obj == null) {
                        obj = new s23("No provider data returned", (byte) 2);
                    }
                    f43Var2.a(obj);
                    return;
                }
                qv5.e("callback");
                throw null;
        }
    }
}
