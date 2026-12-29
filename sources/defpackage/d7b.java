package defpackage;
public final class d7b implements Runnable {
    public final byte a;
    public final f7b b;

    public d7b(f7b f7bVar, byte b) {
        this.a = b;
        this.b = f7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f7b f7bVar = this.b;
        switch (b) {
            case 0:
                f7bVar.b();
                return;
            case 1:
                f7bVar.a();
                return;
            default:
                o41 o41Var = f7bVar.d;
                h7b h7bVar = f7bVar.q;
                d7b d7bVar = f7bVar.p;
                dc7 dc7Var = f7bVar.b;
                if (!f7bVar.l) {
                    f7bVar.l = true;
                    dc7Var.f((int) f7bVar.k, f7bVar.c(), true);
                    long j = h7bVar.g;
                    int i = h7bVar.a;
                    h7bVar.g = j + f7bVar.k;
                    ex7.f(i).k(228, new Object[0]);
                    f7bVar.k = 0L;
                    ex7.f(i).k(106, Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), dc7Var.k.reactions);
                }
                if (!f7bVar.m) {
                    f7bVar.m = true;
                    f7bVar.f.b = 5000L;
                    nm.r(d7bVar);
                    nm.i3(d7bVar, 5000L);
                    o41Var.k(true);
                    o41Var.w = d7bVar;
                }
                f7bVar.e.b.setText(f7bVar.d());
                return;
        }
    }
}
