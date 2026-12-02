package defpackage;
public final class k33 implements Runnable {
    public final byte a;
    public final o33 b;
    public final s23 c;

    public k33(o33 o33Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = o33Var;
        this.c = s23Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = o33Var.f;
                if (e43Var != null) {
                    e43Var.a(obj);
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = o33Var.f;
                if (e43Var2 != null) {
                    if (obj == null) {
                        obj = new r23("No provider data returned", (byte) 2);
                    }
                    e43Var2.a(obj);
                    return;
                }
                pv5.e("callback");
                throw null;
        }
    }
}
