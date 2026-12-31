package defpackage;
public final class ecb implements Runnable {
    public final byte a;
    public final ncb b;

    public ecb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.b0 = false;
                return;
            case 1:
                tcb tcbVar = ncbVar.d0;
                c41.h(tcbVar.c);
                super/*sy0*/.dismiss();
                return;
            case 2:
                ncbVar.w.setLoading(false);
                tcb tcbVar2 = ncbVar.d0;
                tcbVar2.A0();
                tcbVar2.k1.C(0);
                return;
            case 3:
                tcb tcbVar3 = ncbVar.d0;
                tcbVar3.F1 = 6;
                tcbVar3.k1.C(1);
                return;
            case 4:
                ncbVar.n.g(2);
                ncbVar.f.forceLayout();
                ncbVar.k();
                return;
            default:
                int i = ncbVar.a;
                tcb tcbVar4 = ncbVar.d0;
                if (i == 0) {
                    tcbVar4.dismiss();
                    return;
                } else {
                    tcbVar4.onBackPressed();
                    return;
                }
        }
    }
}
