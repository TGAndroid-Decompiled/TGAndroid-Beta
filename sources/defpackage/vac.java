package defpackage;
public final class vac implements Runnable {
    public final byte a;
    public final fbc b;

    public vac(fbc fbcVar, byte b) {
        this.a = b;
        this.b = fbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fbc fbcVar = this.b;
        switch (b) {
            case 0:
                dbc dbcVar = fbcVar.Q;
                if (dbcVar != null) {
                    long j = dbcVar.a;
                    if (j > 0) {
                        fbcVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zac zacVar = fbcVar.a;
                if (zacVar != null) {
                    zacVar.u0();
                    return;
                }
                return;
            default:
                zac zacVar2 = fbcVar.a;
                if (zacVar2 != null) {
                    zacVar2.H();
                    return;
                }
                return;
        }
    }
}
