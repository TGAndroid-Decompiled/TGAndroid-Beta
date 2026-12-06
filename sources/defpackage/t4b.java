package defpackage;
public final class t4b implements Runnable {
    public final byte a;
    public final v4b b;

    public t4b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.b();
                return;
            case 1:
                v4bVar.a();
                return;
            default:
                z31 z31Var = v4bVar.d;
                x4b x4bVar = v4bVar.q;
                t4b t4bVar = v4bVar.p;
                k97 k97Var = v4bVar.b;
                if (!v4bVar.l) {
                    v4bVar.l = true;
                    k97Var.f((int) v4bVar.k, v4bVar.c(), true);
                    long j = x4bVar.g;
                    int i = x4bVar.a;
                    x4bVar.g = j + v4bVar.k;
                    yt7.f(i).k(225, new Object[0]);
                    v4bVar.k = 0L;
                    yt7.f(i).k(106, Long.valueOf(k97.B0(k97Var.k)), Integer.valueOf(k97Var.f1()), k97Var.k.reactions);
                }
                if (!v4bVar.m) {
                    v4bVar.m = true;
                    v4bVar.f.b = 5000L;
                    ul.r(t4bVar);
                    ul.f3(t4bVar, 5000L);
                    z31Var.k(true);
                    z31Var.w = t4bVar;
                }
                v4bVar.e.b.setText(v4bVar.d());
                return;
        }
    }
}
