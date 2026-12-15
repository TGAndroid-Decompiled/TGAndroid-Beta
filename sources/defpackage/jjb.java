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
                sjbVar.V = false;
                return;
            case 1:
                yjb yjbVar = sjbVar.a0;
                e41.h(yjbVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                sjbVar.w.setLoading(false);
                yjb yjbVar2 = sjbVar.a0;
                yjbVar2.A0();
                yjbVar2.h1.E(0);
                return;
            case 3:
                yjb yjbVar3 = sjbVar.a0;
                yjbVar3.C1 = 6;
                yjbVar3.h1.E(1);
                return;
            case 4:
                sjbVar.n.g(2);
                sjbVar.f.forceLayout();
                sjbVar.k();
                return;
            default:
                int i = sjbVar.a;
                yjb yjbVar4 = sjbVar.a0;
                if (i == 0) {
                    yjbVar4.dismiss();
                    return;
                } else {
                    yjbVar4.onBackPressed();
                    return;
                }
        }
    }
}
