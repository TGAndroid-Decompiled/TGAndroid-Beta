package defpackage;
public final class k53 implements Runnable {
    public final byte a;
    public final o53 b;
    public final t43 c;

    public k53(o53 o53Var, t43 t43Var, byte b) {
        this.a = b;
        this.b = o53Var;
        this.c = t43Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o53 o53Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = o53Var.f;
                if (e63Var != null) {
                    e63Var.b(obj);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = o53Var.f;
                if (e63Var2 != null) {
                    if (obj == null) {
                        obj = new s43("No provider data returned", (byte) 2);
                    }
                    e63Var2.b(obj);
                    return;
                }
                j36.e("callback");
                throw null;
        }
    }
}
