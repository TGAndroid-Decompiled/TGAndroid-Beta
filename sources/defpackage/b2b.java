package defpackage;
public final class b2b implements Runnable {
    public final byte a;
    public final d2b b;

    public b2b(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.b();
                return;
            case 1:
                d2bVar.a();
                return;
            default:
                h31 h31Var = d2bVar.d;
                f2b f2bVar = d2bVar.q;
                b2b b2bVar = d2bVar.p;
                z77 z77Var = d2bVar.b;
                if (!d2bVar.l) {
                    d2bVar.l = true;
                    z77Var.f((int) d2bVar.k, d2bVar.c(), true);
                    long j = f2bVar.g;
                    int i = f2bVar.a;
                    f2bVar.g = j + d2bVar.k;
                    kr7.f(i).k(223, new Object[0]);
                    d2bVar.k = 0L;
                    kr7.f(i).k(104, Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()), z77Var.k.reactions);
                }
                if (!d2bVar.m) {
                    d2bVar.m = true;
                    d2bVar.f.b = 5000L;
                    gl.r(b2bVar);
                    gl.e3(b2bVar, 5000L);
                    h31Var.k(true);
                    h31Var.w = b2bVar;
                }
                d2bVar.e.b.setText(d2bVar.d());
                return;
        }
    }
}
