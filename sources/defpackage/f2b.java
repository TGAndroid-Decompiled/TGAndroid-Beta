package defpackage;
public final class f2b implements Runnable {
    public final byte a;
    public final h2b b;

    public f2b(h2b h2bVar, byte b) {
        this.a = b;
        this.b = h2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h2b h2bVar = this.b;
        switch (b) {
            case 0:
                h2bVar.b();
                return;
            case 1:
                h2bVar.a();
                return;
            default:
                h31 h31Var = h2bVar.d;
                j2b j2bVar = h2bVar.q;
                f2b f2bVar = h2bVar.p;
                z77 z77Var = h2bVar.b;
                if (!h2bVar.l) {
                    h2bVar.l = true;
                    z77Var.f((int) h2bVar.k, h2bVar.c(), true);
                    long j = j2bVar.g;
                    int i = j2bVar.a;
                    j2bVar.g = j + h2bVar.k;
                    or7.f(i).k(223, new Object[0]);
                    h2bVar.k = 0L;
                    or7.f(i).k(104, Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()), z77Var.k.reactions);
                }
                if (!h2bVar.m) {
                    h2bVar.m = true;
                    h2bVar.f.b = 5000L;
                    gl.r(f2bVar);
                    gl.e3(f2bVar, 5000L);
                    h31Var.k(true);
                    h31Var.w = f2bVar;
                }
                h2bVar.e.b.setText(h2bVar.d());
                return;
        }
    }
}
