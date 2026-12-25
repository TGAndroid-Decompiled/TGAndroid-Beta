package defpackage;
public final class jsb implements Runnable {
    public final byte a;
    public final ssb b;

    public jsb(ssb ssbVar, byte b) {
        this.a = b;
        this.b = ssbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ssb ssbVar = this.b;
        switch (b) {
            case 0:
                ssbVar.b0 = false;
                return;
            case 1:
                ysb ysbVar = ssbVar.d0;
                u51.h(ysbVar.c);
                super/*h01*/.dismiss();
                return;
            case 2:
                ssbVar.w.setLoading(false);
                ysb ysbVar2 = ssbVar.d0;
                ysbVar2.B0();
                ysbVar2.k1.E(0);
                return;
            case 3:
                ysb ysbVar3 = ssbVar.d0;
                ysbVar3.F1 = 6;
                ysbVar3.k1.E(1);
                return;
            case 4:
                ssbVar.n.g(2);
                ssbVar.f.forceLayout();
                ssbVar.k();
                return;
            default:
                int i = ssbVar.a;
                ysb ysbVar4 = ssbVar.d0;
                if (i == 0) {
                    ysbVar4.dismiss();
                    return;
                } else {
                    ysbVar4.onBackPressed();
                    return;
                }
        }
    }
}
