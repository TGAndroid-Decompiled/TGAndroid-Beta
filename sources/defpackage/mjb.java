package defpackage;
public final class mjb implements Runnable {
    public final byte a;
    public final vjb b;

    public mjb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vjb vjbVar = this.b;
        switch (b) {
            case 0:
                vjbVar.V = false;
                return;
            case 1:
                bkb bkbVar = vjbVar.a0;
                e41.h(bkbVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                vjbVar.w.setLoading(false);
                bkb bkbVar2 = vjbVar.a0;
                bkbVar2.A0();
                bkbVar2.h1.E(0);
                return;
            case 3:
                bkb bkbVar3 = vjbVar.a0;
                bkbVar3.C1 = 6;
                bkbVar3.h1.E(1);
                return;
            case 4:
                vjbVar.n.g(2);
                vjbVar.f.forceLayout();
                vjbVar.k();
                return;
            default:
                int i = vjbVar.a;
                bkb bkbVar4 = vjbVar.a0;
                if (i == 0) {
                    bkbVar4.dismiss();
                    return;
                } else {
                    bkbVar4.onBackPressed();
                    return;
                }
        }
    }
}
