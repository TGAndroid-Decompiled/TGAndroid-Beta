package defpackage;
public final class c47 implements Runnable {
    public final byte a;
    public final i47 b;
    public final po8 c;

    public c47(i47 i47Var, po8 po8Var, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = po8Var;
    }

    @Override
    public final void run() {
        o0c o0cVar;
        byte b = this.a;
        po8 po8Var = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.p.S(i47Var.f0(po8Var));
                i80 i80Var = i47Var.l;
                if (po8Var.q().a(17)) {
                    o0cVar = po8Var.y0();
                } else {
                    o0cVar = o0c.a;
                }
                i80Var.w(o0cVar);
                return;
            default:
                i47Var.p.S(i47Var.f0(po8Var));
                return;
        }
    }
}
