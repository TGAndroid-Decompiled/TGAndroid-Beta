package defpackage;
public final class uwf implements Runnable {
    public final byte a = 0;
    public final wwf b;
    public final vwf c;
    public final kwf d;

    public uwf(wwf wwfVar, kwf kwfVar, vwf vwfVar) {
        this.b = wwfVar;
        this.d = kwfVar;
        this.c = vwfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kwf kwfVar = this.d;
        vwf vwfVar = this.c;
        wwf wwfVar = this.b;
        switch (b) {
            case 0:
                if (kwfVar != null) {
                    wwfVar.a(vwfVar, kwfVar);
                    return;
                } else if (vwfVar.e != null) {
                    wwfVar.c(vwfVar);
                    return;
                } else {
                    wwfVar.e(vwfVar);
                    return;
                }
            default:
                wwfVar.a(vwfVar, kwfVar);
                return;
        }
    }

    public uwf(wwf wwfVar, vwf vwfVar, kwf kwfVar) {
        this.b = wwfVar;
        this.c = vwfVar;
        this.d = kwfVar;
    }
}
