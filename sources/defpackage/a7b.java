package defpackage;
public final class a7b implements Runnable {
    public final byte a;
    public final c7b b;

    public a7b(c7b c7bVar, byte b) {
        this.a = b;
        this.b = c7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c7b c7bVar = this.b;
        switch (b) {
            case 0:
                c7bVar.b();
                return;
            case 1:
                c7bVar.a();
                return;
            default:
                e41 e41Var = c7bVar.d;
                e7b e7bVar = c7bVar.q;
                a7b a7bVar = c7bVar.p;
                bb7 bb7Var = c7bVar.b;
                if (!c7bVar.l) {
                    c7bVar.l = true;
                    bb7Var.f((int) c7bVar.k, c7bVar.c(), true);
                    long j = e7bVar.g;
                    int i = e7bVar.a;
                    e7bVar.g = j + c7bVar.k;
                    sv7.f(i).k(225, new Object[0]);
                    c7bVar.k = 0L;
                    sv7.f(i).k(106, Long.valueOf(bb7.B0(bb7Var.k)), Integer.valueOf(bb7Var.f1()), bb7Var.k.reactions);
                }
                if (!c7bVar.m) {
                    c7bVar.m = true;
                    c7bVar.f.b = 5000L;
                    bm.r(a7bVar);
                    bm.g3(a7bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = a7bVar;
                }
                c7bVar.e.b.setText(c7bVar.d());
                return;
        }
    }
}
