package defpackage;
public final class hcb implements Runnable {
    public final byte a;
    public final rcb b;

    public hcb(rcb rcbVar, byte b) {
        this.a = b;
        this.b = rcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rcb rcbVar = this.b;
        switch (b) {
            case 0:
                rcbVar.V = false;
                return;
            case 1:
                wcb wcbVar = rcbVar.a0;
                v31.h(wcbVar.c);
                super/*my0*/.dismiss();
                return;
            case 2:
                rcbVar.w.setLoading(false);
                wcb wcbVar2 = rcbVar.a0;
                wcbVar2.G0();
                wcbVar2.l1.F(0);
                return;
            case 3:
                wcb wcbVar3 = rcbVar.a0;
                wcbVar3.G1 = 6;
                wcbVar3.l1.F(1);
                return;
            case 4:
                rcbVar.n.g(2);
                rcbVar.f.forceLayout();
                rcbVar.k();
                return;
            default:
                int i = rcbVar.a;
                wcb wcbVar4 = rcbVar.a0;
                if (i == 0) {
                    wcbVar4.dismiss();
                    return;
                } else {
                    wcbVar4.onBackPressed();
                    return;
                }
        }
    }
}
