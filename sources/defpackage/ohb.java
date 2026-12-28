package defpackage;
public final class ohb implements Runnable {
    public final byte a;
    public final xhb b;

    public ohb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                xhbVar.b0 = false;
                return;
            case 1:
                cib cibVar = xhbVar.d0;
                n41.h(cibVar.c);
                super/*dz0*/.dismiss();
                return;
            case 2:
                xhbVar.w.setLoading(false);
                cib cibVar2 = xhbVar.d0;
                cibVar2.B0();
                cibVar2.k1.E(0);
                return;
            case 3:
                cib cibVar3 = xhbVar.d0;
                cibVar3.F1 = 6;
                cibVar3.k1.E(1);
                return;
            case 4:
                xhbVar.n.g(2);
                xhbVar.f.forceLayout();
                xhbVar.k();
                return;
            default:
                int i = xhbVar.a;
                cib cibVar4 = xhbVar.d0;
                if (i == 0) {
                    cibVar4.dismiss();
                    return;
                } else {
                    cibVar4.onBackPressed();
                    return;
                }
        }
    }
}
