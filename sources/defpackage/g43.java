package defpackage;
public final class g43 implements Runnable {
    public final byte a;
    public final k43 b;
    public final o33 c;

    public g43(k43 k43Var, o33 o33Var, byte b) {
        this.a = b;
        this.b = k43Var;
        this.c = o33Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        k43 k43Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = k43Var.f;
                if (a53Var != null) {
                    a53Var.M(obj);
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = k43Var.f;
                if (a53Var2 != null) {
                    if (obj == null) {
                        obj = new n33("No provider data returned", (byte) 2);
                    }
                    a53Var2.M(obj);
                    return;
                }
                ey5.e("callback");
                throw null;
        }
    }
}
