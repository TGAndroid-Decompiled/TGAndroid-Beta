package defpackage;
public final class keb implements Runnable {
    public final byte a;
    public final ueb b;

    public keb(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                uebVar.V = false;
                return;
            case 1:
                zeb zebVar = uebVar.a0;
                h31.h(zebVar.c);
                super/*yx0*/.dismiss();
                return;
            case 2:
                uebVar.w.setLoading(false);
                zeb zebVar2 = uebVar.a0;
                zebVar2.A0();
                zebVar2.h1.E(0);
                return;
            case 3:
                zeb zebVar3 = uebVar.a0;
                zebVar3.C1 = 6;
                zebVar3.h1.E(1);
                return;
            case 4:
                uebVar.n.g(2);
                uebVar.f.forceLayout();
                uebVar.k();
                return;
            default:
                int i = uebVar.a;
                zeb zebVar4 = uebVar.a0;
                if (i == 0) {
                    zebVar4.dismiss();
                    return;
                } else {
                    zebVar4.onBackPressed();
                    return;
                }
        }
    }
}
