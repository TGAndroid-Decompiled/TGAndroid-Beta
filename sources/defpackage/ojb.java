package defpackage;
public final class ojb implements Runnable {
    public final byte a;
    public final xjb b;

    public ojb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.V = false;
                return;
            case 1:
                dkb dkbVar = xjbVar.a0;
                e41.h(dkbVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                xjbVar.w.setLoading(false);
                dkb dkbVar2 = xjbVar.a0;
                dkbVar2.A0();
                dkbVar2.h1.E(0);
                return;
            case 3:
                dkb dkbVar3 = xjbVar.a0;
                dkbVar3.C1 = 6;
                dkbVar3.h1.E(1);
                return;
            case 4:
                xjbVar.n.g(2);
                xjbVar.f.forceLayout();
                xjbVar.k();
                return;
            default:
                int i = xjbVar.a;
                dkb dkbVar4 = xjbVar.a0;
                if (i == 0) {
                    dkbVar4.dismiss();
                    return;
                } else {
                    dkbVar4.onBackPressed();
                    return;
                }
        }
    }
}
