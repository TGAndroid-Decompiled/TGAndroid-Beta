package defpackage;
public final class a1b implements Runnable {
    public final byte a;
    public final c1b b;

    public a1b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                c1bVar.b();
                return;
            case 1:
                c1bVar.a();
                return;
            default:
                w21 w21Var = c1bVar.d;
                e1b e1bVar = c1bVar.q;
                a1b a1bVar = c1bVar.p;
                a77 a77Var = c1bVar.b;
                if (!c1bVar.l) {
                    c1bVar.l = true;
                    a77Var.f((int) c1bVar.k, c1bVar.c(), true);
                    long j = e1bVar.g;
                    int i = e1bVar.a;
                    e1bVar.g = j + c1bVar.k;
                    lq7.f(i).k(223, new Object[0]);
                    c1bVar.k = 0L;
                    lq7.f(i).k(104, Long.valueOf(a77.B0(a77Var.k)), Integer.valueOf(a77Var.e1()), a77Var.k.reactions);
                }
                if (!c1bVar.m) {
                    c1bVar.m = true;
                    c1bVar.f.b = 5000L;
                    hl.r(a1bVar);
                    hl.e3(a1bVar, 5000L);
                    w21Var.k(true);
                    w21Var.w = a1bVar;
                }
                c1bVar.e.b.setText(c1bVar.d());
                return;
        }
    }
}
