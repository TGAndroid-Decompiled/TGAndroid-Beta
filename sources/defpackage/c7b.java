package defpackage;
public final class c7b implements Runnable {
    public final byte a;
    public final e7b b;

    public c7b(e7b e7bVar, byte b) {
        this.a = b;
        this.b = e7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                e7bVar.b();
                return;
            case 1:
                e7bVar.a();
                return;
            default:
                e41 e41Var = e7bVar.d;
                g7b g7bVar = e7bVar.q;
                c7b c7bVar = e7bVar.p;
                db7 db7Var = e7bVar.b;
                if (!e7bVar.l) {
                    e7bVar.l = true;
                    db7Var.f((int) e7bVar.k, e7bVar.c(), true);
                    long j = g7bVar.g;
                    int i = g7bVar.a;
                    g7bVar.g = j + e7bVar.k;
                    uv7.f(i).k(225, new Object[0]);
                    e7bVar.k = 0L;
                    uv7.f(i).k(106, Long.valueOf(db7.B0(db7Var.k)), Integer.valueOf(db7Var.f1()), db7Var.k.reactions);
                }
                if (!e7bVar.m) {
                    e7bVar.m = true;
                    e7bVar.f.b = 5000L;
                    bm.r(c7bVar);
                    bm.g3(c7bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = c7bVar;
                }
                e7bVar.e.b.setText(e7bVar.d());
                return;
        }
    }
}
