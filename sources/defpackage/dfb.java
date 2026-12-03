package defpackage;
public final class dfb implements Runnable {
    public final byte a;
    public final nfb b;

    public dfb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                nfbVar.V = false;
                return;
            case 1:
                sfb sfbVar = nfbVar.a0;
                u31.h(sfbVar.c);
                super/*ly0*/.dismiss();
                return;
            case 2:
                nfbVar.w.setLoading(false);
                sfb sfbVar2 = nfbVar.a0;
                sfbVar2.A0();
                sfbVar2.h1.D(0);
                return;
            case 3:
                sfb sfbVar3 = nfbVar.a0;
                sfbVar3.C1 = 6;
                sfbVar3.h1.D(1);
                return;
            case 4:
                nfbVar.n.g(2);
                nfbVar.f.forceLayout();
                nfbVar.k();
                return;
            default:
                int i = nfbVar.a;
                sfb sfbVar4 = nfbVar.a0;
                if (i == 0) {
                    sfbVar4.dismiss();
                    return;
                } else {
                    sfbVar4.onBackPressed();
                    return;
                }
        }
    }
}
