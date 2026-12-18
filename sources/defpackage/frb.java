package defpackage;
public final class frb implements Runnable {
    public final byte a;
    public final prb b;

    public frb(prb prbVar, byte b) {
        this.a = b;
        this.b = prbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        prb prbVar = this.b;
        switch (b) {
            case 0:
                prbVar.b0 = false;
                return;
            case 1:
                urb urbVar = prbVar.d0;
                w41.h(urbVar.c);
                super/*jz0*/.dismiss();
                return;
            case 2:
                prbVar.w.setLoading(false);
                urb urbVar2 = prbVar.d0;
                urbVar2.A0();
                urbVar2.k1.E(0);
                return;
            case 3:
                urb urbVar3 = prbVar.d0;
                urbVar3.F1 = 6;
                urbVar3.k1.E(1);
                return;
            case 4:
                prbVar.n.g(2);
                prbVar.f.forceLayout();
                prbVar.k();
                return;
            default:
                int i = prbVar.a;
                urb urbVar4 = prbVar.d0;
                if (i == 0) {
                    urbVar4.dismiss();
                    return;
                } else {
                    urbVar4.onBackPressed();
                    return;
                }
        }
    }
}
