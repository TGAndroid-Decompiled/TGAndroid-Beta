package defpackage;
public final class e2b implements Runnable {
    public final byte a;
    public final g2b b;

    public e2b(g2b g2bVar, byte b) {
        this.a = b;
        this.b = g2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g2b g2bVar = this.b;
        switch (b) {
            case 0:
                g2bVar.b();
                return;
            case 1:
                g2bVar.a();
                return;
            default:
                h31 h31Var = g2bVar.d;
                i2b i2bVar = g2bVar.q;
                e2b e2bVar = g2bVar.p;
                a87 a87Var = g2bVar.b;
                if (!g2bVar.l) {
                    g2bVar.l = true;
                    a87Var.f((int) g2bVar.k, g2bVar.c(), true);
                    long j = i2bVar.g;
                    int i = i2bVar.a;
                    i2bVar.g = j + g2bVar.k;
                    nr7.f(i).k(223, new Object[0]);
                    g2bVar.k = 0L;
                    nr7.f(i).k(104, Long.valueOf(a87.B0(a87Var.k)), Integer.valueOf(a87Var.e1()), a87Var.k.reactions);
                }
                if (!g2bVar.m) {
                    g2bVar.m = true;
                    g2bVar.f.b = 5000L;
                    gl.r(e2bVar);
                    gl.e3(e2bVar, 5000L);
                    h31Var.k(true);
                    h31Var.w = e2bVar;
                }
                g2bVar.e.b.setText(g2bVar.d());
                return;
        }
    }
}
