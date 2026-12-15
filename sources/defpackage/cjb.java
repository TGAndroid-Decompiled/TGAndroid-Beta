package defpackage;
public final class cjb implements Runnable {
    public final byte a;
    public final ljb b;

    public cjb(ljb ljbVar, byte b) {
        this.a = b;
        this.b = ljbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ljb ljbVar = this.b;
        switch (b) {
            case 0:
                ljbVar.V = false;
                return;
            case 1:
                rjb rjbVar = ljbVar.a0;
                e41.h(rjbVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                ljbVar.w.setLoading(false);
                rjb rjbVar2 = ljbVar.a0;
                rjbVar2.A0();
                rjbVar2.h1.E(0);
                return;
            case 3:
                rjb rjbVar3 = ljbVar.a0;
                rjbVar3.C1 = 6;
                rjbVar3.h1.E(1);
                return;
            case 4:
                ljbVar.n.g(2);
                ljbVar.f.forceLayout();
                ljbVar.k();
                return;
            default:
                int i = ljbVar.a;
                rjb rjbVar4 = ljbVar.a0;
                if (i == 0) {
                    rjbVar4.dismiss();
                    return;
                } else {
                    rjbVar4.onBackPressed();
                    return;
                }
        }
    }
}
