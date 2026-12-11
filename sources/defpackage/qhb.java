package defpackage;
public final class qhb implements Runnable {
    public final byte a;
    public final zhb b;

    public qhb(zhb zhbVar, byte b) {
        this.a = b;
        this.b = zhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zhb zhbVar = this.b;
        switch (b) {
            case 0:
                zhbVar.V = false;
                return;
            case 1:
                eib eibVar = zhbVar.a0;
                e41.h(eibVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                zhbVar.w.setLoading(false);
                eib eibVar2 = zhbVar.a0;
                eibVar2.A0();
                eibVar2.h1.C(0);
                return;
            case 3:
                eib eibVar3 = zhbVar.a0;
                eibVar3.C1 = 6;
                eibVar3.h1.C(1);
                return;
            case 4:
                zhbVar.n.g(2);
                zhbVar.f.forceLayout();
                zhbVar.k();
                return;
            default:
                int i = zhbVar.a;
                eib eibVar4 = zhbVar.a0;
                if (i == 0) {
                    eibVar4.dismiss();
                    return;
                } else {
                    eibVar4.onBackPressed();
                    return;
                }
        }
    }
}
