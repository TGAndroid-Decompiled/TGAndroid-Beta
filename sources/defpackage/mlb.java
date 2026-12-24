package defpackage;
public final class mlb implements Runnable {
    public final byte a;
    public final vlb b;

    public mlb(vlb vlbVar, byte b) {
        this.a = b;
        this.b = vlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vlb vlbVar = this.b;
        switch (b) {
            case 0:
                vlbVar.V = false;
                return;
            case 1:
                bmb bmbVar = vlbVar.a0;
                b41.h(bmbVar.c);
                super/*ry0*/.dismiss();
                return;
            case 2:
                vlbVar.w.setLoading(false);
                bmb bmbVar2 = vlbVar.a0;
                bmbVar2.B0();
                bmbVar2.h1.E(0);
                return;
            case 3:
                bmb bmbVar3 = vlbVar.a0;
                bmbVar3.C1 = 6;
                bmbVar3.h1.E(1);
                return;
            case 4:
                vlbVar.n.g(2);
                vlbVar.f.forceLayout();
                vlbVar.k();
                return;
            default:
                int i = vlbVar.a;
                bmb bmbVar4 = vlbVar.a0;
                if (i == 0) {
                    bmbVar4.dismiss();
                    return;
                } else {
                    bmbVar4.onBackPressed();
                    return;
                }
        }
    }
}
