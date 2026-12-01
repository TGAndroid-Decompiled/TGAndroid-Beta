package defpackage;
public final class r23 implements Runnable {
    public final byte a;
    public final v23 b;
    public final z13 c;

    public r23(v23 v23Var, z13 z13Var, byte b) {
        this.a = b;
        this.b = v23Var;
        this.c = z13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        v23 v23Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = v23Var.f;
                if (l33Var != null) {
                    l33Var.a(obj);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = v23Var.f;
                if (l33Var2 != null) {
                    if (obj == null) {
                        obj = new y13("No provider data returned", (byte) 2);
                    }
                    l33Var2.a(obj);
                    return;
                }
                vu5.e("callback");
                throw null;
        }
    }
}
