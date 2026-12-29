package defpackage;
public final class jjb implements Runnable {
    public final byte a;
    public final sjb b;

    public jjb(sjb sjbVar, byte b) {
        this.a = b;
        this.b = sjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sjb sjbVar = this.b;
        switch (b) {
            case 0:
                sjbVar.b0 = false;
                return;
            case 1:
                xjb xjbVar = sjbVar.d0;
                o41.h(xjbVar.c);
                super/*dz0*/.dismiss();
                return;
            case 2:
                sjbVar.w.setLoading(false);
                xjb xjbVar2 = sjbVar.d0;
                xjbVar2.B0();
                xjbVar2.k1.E(0);
                return;
            case 3:
                xjb xjbVar3 = sjbVar.d0;
                xjbVar3.F1 = 6;
                xjbVar3.k1.E(1);
                return;
            case 4:
                sjbVar.n.g(2);
                sjbVar.f.forceLayout();
                sjbVar.k();
                return;
            default:
                int i = sjbVar.a;
                xjb xjbVar4 = sjbVar.d0;
                if (i == 0) {
                    xjbVar4.dismiss();
                    return;
                } else {
                    xjbVar4.onBackPressed();
                    return;
                }
        }
    }
}
