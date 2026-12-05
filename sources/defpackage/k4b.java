package defpackage;
public final class k4b implements Runnable {
    public final byte a;
    public final m4b b;

    public k4b(m4b m4bVar, byte b) {
        this.a = b;
        this.b = m4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m4b m4bVar = this.b;
        switch (b) {
            case 0:
                m4bVar.b();
                return;
            case 1:
                m4bVar.a();
                return;
            default:
                u31 u31Var = m4bVar.d;
                o4b o4bVar = m4bVar.q;
                k4b k4bVar = m4bVar.p;
                e97 e97Var = m4bVar.b;
                if (!m4bVar.l) {
                    m4bVar.l = true;
                    e97Var.f((int) m4bVar.k, m4bVar.c(), true);
                    long j = o4bVar.g;
                    int i = o4bVar.a;
                    o4bVar.g = j + m4bVar.k;
                    rt7.f(i).k(225, new Object[0]);
                    m4bVar.k = 0L;
                    rt7.f(i).k(106, Long.valueOf(e97.B0(e97Var.k)), Integer.valueOf(e97Var.f1()), e97Var.k.reactions);
                }
                if (!m4bVar.m) {
                    m4bVar.m = true;
                    m4bVar.f.b = 5000L;
                    pl.r(k4bVar);
                    pl.f3(k4bVar, 5000L);
                    u31Var.k(true);
                    u31Var.w = k4bVar;
                }
                m4bVar.e.b.setText(m4bVar.d());
                return;
        }
    }
}
