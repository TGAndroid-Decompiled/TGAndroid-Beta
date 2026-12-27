package defpackage;
public final class btb implements Runnable {
    public final byte a;
    public final ktb b;

    public btb(ktb ktbVar, byte b) {
        this.a = b;
        this.b = ktbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ktb ktbVar = this.b;
        switch (b) {
            case 0:
                ktbVar.b0 = false;
                return;
            case 1:
                ptb ptbVar = ktbVar.d0;
                q51.h(ptbVar.c);
                super/*d01*/.dismiss();
                return;
            case 2:
                ktbVar.w.setLoading(false);
                ptb ptbVar2 = ktbVar.d0;
                ptbVar2.B0();
                ptbVar2.k1.E(0);
                return;
            case 3:
                ptb ptbVar3 = ktbVar.d0;
                ptbVar3.F1 = 6;
                ptbVar3.k1.E(1);
                return;
            case 4:
                ktbVar.n.g(2);
                ktbVar.f.forceLayout();
                ktbVar.k();
                return;
            default:
                int i = ktbVar.a;
                ptb ptbVar4 = ktbVar.d0;
                if (i == 0) {
                    ptbVar4.dismiss();
                    return;
                } else {
                    ptbVar4.onBackPressed();
                    return;
                }
        }
    }
}
