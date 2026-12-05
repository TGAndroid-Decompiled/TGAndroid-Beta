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
                f43 f43Var = o33Var.f;
                if (f43Var != null) {
                    f43Var.a(obj);
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = o33Var.f;
                if (f43Var2 != null) {
                    if (obj == null) {
                        obj = new r23("No provider data returned", (byte) 2);
                    }
                    f43Var2.a(obj);
                    return;
                }
                yv5.e("callback");
                throw null;
        }
    }
}
