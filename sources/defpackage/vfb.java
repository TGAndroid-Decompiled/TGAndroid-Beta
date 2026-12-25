package defpackage;
public final class vfb implements Runnable {
    public final byte a;
    public final xfb b;

    public vfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.b();
                return;
            case 1:
                xfbVar.a();
                return;
            default:
                u51 u51Var = xfbVar.d;
                zfb zfbVar = xfbVar.q;
                vfb vfbVar = xfbVar.p;
                qh7 qh7Var = xfbVar.b;
                if (!xfbVar.l) {
                    xfbVar.l = true;
                    qh7Var.f((int) xfbVar.k, xfbVar.c(), true);
                    long j = zfbVar.g;
                    int i = zfbVar.a;
                    zfbVar.g = j + xfbVar.k;
                    v28.f(i).k(228, new Object[0]);
                    xfbVar.k = 0L;
                    v28.f(i).k(106, Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()), qh7Var.k.reactions);
                }
                if (!xfbVar.m) {
                    xfbVar.m = true;
                    xfbVar.f.b = 5000L;
                    cn.r(vfbVar);
                    cn.h3(vfbVar, 5000L);
                    u51Var.k(true);
                    u51Var.w = vfbVar;
                }
                xfbVar.e.b.setText(xfbVar.d());
                return;
        }
    }
}
