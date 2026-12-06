package defpackage;
public final class ahb implements Runnable {
    public final byte a;
    public final jhb b;

    public ahb(jhb jhbVar, byte b) {
        this.a = b;
        this.b = jhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jhb jhbVar = this.b;
        switch (b) {
            case 0:
                jhbVar.V = false;
                return;
            case 1:
                ohb ohbVar = jhbVar.a0;
                z31.h(ohbVar.c);
                super/*qy0*/.dismiss();
                return;
            case 2:
                jhbVar.w.setLoading(false);
                ohb ohbVar2 = jhbVar.a0;
                ohbVar2.A0();
                ohbVar2.h1.E(0);
                return;
            case 3:
                ohb ohbVar3 = jhbVar.a0;
                ohbVar3.C1 = 6;
                ohbVar3.h1.E(1);
                return;
            case 4:
                jhbVar.n.g(2);
                jhbVar.f.forceLayout();
                jhbVar.k();
                return;
            default:
                int i = jhbVar.a;
                ohb ohbVar4 = jhbVar.a0;
                if (i == 0) {
                    ohbVar4.dismiss();
                    return;
                } else {
                    ohbVar4.onBackPressed();
                    return;
                }
        }
    }
}
