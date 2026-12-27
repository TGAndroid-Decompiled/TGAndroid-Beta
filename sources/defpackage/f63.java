package defpackage;
public final class f63 implements Runnable {
    public final byte a;
    public final j63 b;
    public final n53 c;

    public f63(j63 j63Var, n53 n53Var, byte b) {
        this.a = b;
        this.b = j63Var;
        this.c = n53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        j63 j63Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = j63Var.f;
                if (a73Var != null) {
                    a73Var.v(obj);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = j63Var.f;
                if (a73Var2 != null) {
                    if (obj == null) {
                        obj = new m53("No provider data returned", (byte) 2);
                    }
                    a73Var2.v(obj);
                    return;
                }
                i46.f("callback");
                throw null;
        }
    }
}
