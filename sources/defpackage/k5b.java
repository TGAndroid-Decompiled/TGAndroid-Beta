package defpackage;
public final class k5b implements Runnable {
    public final byte a;
    public final m5b b;

    public k5b(m5b m5bVar, byte b) {
        this.a = b;
        this.b = m5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5b m5bVar = this.b;
        switch (b) {
            case 0:
                m5bVar.b();
                return;
            case 1:
                m5bVar.a();
                return;
            default:
                n41 n41Var = m5bVar.d;
                o5b o5bVar = m5bVar.q;
                k5b k5bVar = m5bVar.p;
                xa7 xa7Var = m5bVar.b;
                if (!m5bVar.l) {
                    m5bVar.l = true;
                    xa7Var.f((int) m5bVar.k, m5bVar.c(), true);
                    long j = o5bVar.g;
                    int i = o5bVar.a;
                    o5bVar.g = j + m5bVar.k;
                    yv7.f(i).k(228, new Object[0]);
                    m5bVar.k = 0L;
                    yv7.f(i).k(106, Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), xa7Var.k.reactions);
                }
                if (!m5bVar.m) {
                    m5bVar.m = true;
                    m5bVar.f.b = 5000L;
                    nm.r(k5bVar);
                    nm.i3(k5bVar, 5000L);
                    n41Var.k(true);
                    n41Var.w = k5bVar;
                }
                m5bVar.e.b.setText(m5bVar.d());
                return;
        }
    }
}
