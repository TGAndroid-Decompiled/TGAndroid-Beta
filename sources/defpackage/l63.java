package defpackage;
public final class l63 implements Runnable {
    public final byte a;
    public final p63 b;
    public final t53 c;

    public l63(p63 p63Var, t53 t53Var, byte b) {
        this.a = b;
        this.b = p63Var;
        this.c = t53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p63 p63Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = p63Var.f;
                if (g73Var != null) {
                    g73Var.b(obj);
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = p63Var.f;
                if (g73Var2 != null) {
                    if (obj == null) {
                        obj = new s53("No provider data returned", (byte) 2);
                    }
                    g73Var2.b(obj);
                    return;
                }
                n46.e("callback");
                throw null;
        }
    }
}
