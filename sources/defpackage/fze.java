package defpackage;
public final class fze implements Runnable {
    public final byte a;
    public final oze b;

    public fze(oze ozeVar, byte b) {
        this.a = b;
        this.b = ozeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oze ozeVar = this.b;
        switch (b) {
            case 0:
                ozeVar.x();
                return;
            case 1:
                mze mzeVar = ozeVar.Q;
                if (mzeVar != null) {
                    long j = mzeVar.a;
                    if (j > 0) {
                        ozeVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                hze hzeVar = ozeVar.a;
                if (hzeVar != null) {
                    hzeVar.n0();
                    return;
                }
                return;
            default:
                hze hzeVar2 = ozeVar.a;
                if (hzeVar2 != null) {
                    hzeVar2.v();
                    return;
                }
                return;
        }
    }
}
