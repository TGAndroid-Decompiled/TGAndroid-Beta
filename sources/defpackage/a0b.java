package defpackage;
public final class a0b implements Runnable {
    public final byte a;
    public final c0b b;

    public a0b(c0b c0bVar, byte b) {
        this.a = b;
        this.b = c0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c0b c0bVar = this.b;
        switch (b) {
            case 0:
                c0bVar.b();
                return;
            case 1:
                c0bVar.a();
                return;
            default:
                v31 v31Var = c0bVar.d;
                e0b e0bVar = c0bVar.q;
                a0b a0bVar = c0bVar.p;
                s67 s67Var = c0bVar.b;
                if (!c0bVar.l) {
                    c0bVar.l = true;
                    s67Var.f((int) c0bVar.k, c0bVar.c(), true);
                    long j = e0bVar.g;
                    int i = e0bVar.a;
                    e0bVar.g = j + c0bVar.k;
                    op7.f(i).k(223, new Object[0]);
                    c0bVar.k = 0L;
                    op7.f(i).k(104, Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()), s67Var.k.reactions);
                }
                if (!c0bVar.m) {
                    c0bVar.m = true;
                    c0bVar.f.b = 5000L;
                    hm.r(a0bVar);
                    hm.d3(a0bVar, 5000L);
                    v31Var.k(true);
                    v31Var.w = a0bVar;
                }
                c0bVar.e.b.setText(c0bVar.d());
                return;
        }
    }
}
