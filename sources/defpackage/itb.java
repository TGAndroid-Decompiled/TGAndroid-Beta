package defpackage;
public final class itb implements Runnable {
    public final byte a;
    public final rtb b;

    public itb(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.b;
        switch (b) {
            case 0:
                rtbVar.b0 = false;
                return;
            case 1:
                wtb wtbVar = rtbVar.d0;
                w51.h(wtbVar.c);
                super/*i01*/.dismiss();
                return;
            case 2:
                rtbVar.w.setLoading(false);
                wtb wtbVar2 = rtbVar.d0;
                wtbVar2.B0();
                wtbVar2.k1.E(0);
                return;
            case 3:
                wtb wtbVar3 = rtbVar.d0;
                wtbVar3.F1 = 6;
                wtbVar3.k1.E(1);
                return;
            case 4:
                rtbVar.n.g(2);
                rtbVar.f.forceLayout();
                rtbVar.k();
                return;
            default:
                int i = rtbVar.a;
                wtb wtbVar4 = rtbVar.d0;
                if (i == 0) {
                    wtbVar4.dismiss();
                    return;
                } else {
                    wtbVar4.onBackPressed();
                    return;
                }
        }
    }
}
