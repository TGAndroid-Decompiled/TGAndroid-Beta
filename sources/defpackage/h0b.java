package defpackage;
public final class h0b implements Runnable {
    public final byte a;
    public final j0b b;

    public h0b(j0b j0bVar, byte b) {
        this.a = b;
        this.b = j0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.b();
                return;
            case 1:
                j0bVar.a();
                return;
            default:
                c41 c41Var = j0bVar.d;
                l0b l0bVar = j0bVar.q;
                h0b h0bVar = j0bVar.p;
                z77 z77Var = j0bVar.b;
                if (!j0bVar.l) {
                    j0bVar.l = true;
                    z77Var.f((int) j0bVar.k, j0bVar.c(), true);
                    long j = l0bVar.g;
                    int i = l0bVar.a;
                    l0bVar.g = j + j0bVar.k;
                    ws7.f(i).k(228, new Object[0]);
                    j0bVar.k = 0L;
                    ws7.f(i).k(106, Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()), z77Var.k.reactions);
                }
                if (!j0bVar.m) {
                    j0bVar.m = true;
                    j0bVar.f.b = 5000L;
                    pm.r(h0bVar);
                    pm.i3(h0bVar, 5000L);
                    c41Var.k(true);
                    c41Var.w = h0bVar;
                }
                j0bVar.e.b.setText(j0bVar.d());
                return;
        }
    }
}
