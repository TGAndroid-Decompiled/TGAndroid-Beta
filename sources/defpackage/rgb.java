package defpackage;
public final class rgb implements Runnable {
    public final byte a;
    public final ahb b;

    public rgb(ahb ahbVar, byte b) {
        this.a = b;
        this.b = ahbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ahb ahbVar = this.b;
        switch (b) {
            case 0:
                ahbVar.V = false;
                return;
            case 1:
                fhb fhbVar = ahbVar.a0;
                u31.h(fhbVar.c);
                super/*ly0*/.dismiss();
                return;
            case 2:
                ahbVar.w.setLoading(false);
                fhb fhbVar2 = ahbVar.a0;
                fhbVar2.A0();
                fhbVar2.h1.D(0);
                return;
            case 3:
                fhb fhbVar3 = ahbVar.a0;
                fhbVar3.C1 = 6;
                fhbVar3.h1.D(1);
                return;
            case 4:
                ahbVar.n.g(2);
                ahbVar.f.forceLayout();
                ahbVar.k();
                return;
            default:
                int i = ahbVar.a;
                fhb fhbVar4 = ahbVar.a0;
                if (i == 0) {
                    fhbVar4.dismiss();
                    return;
                } else {
                    fhbVar4.onBackPressed();
                    return;
                }
        }
    }
}
