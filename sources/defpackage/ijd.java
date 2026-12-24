package defpackage;
public final class ijd implements Runnable {
    public final byte a = 1;
    public final kjd b;
    public final jjd c;
    public final xid d;

    public ijd(kjd kjdVar, xid xidVar, jjd jjdVar) {
        this.b = kjdVar;
        this.d = xidVar;
        this.c = jjdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xid xidVar = this.d;
        jjd jjdVar = this.c;
        kjd kjdVar = this.b;
        switch (b) {
            case 0:
                if (xidVar != null) {
                    kjdVar.a(jjdVar, xidVar);
                    return;
                } else if (jjdVar.e != null) {
                    kjdVar.c(jjdVar);
                    return;
                } else {
                    kjdVar.e(jjdVar);
                    return;
                }
            default:
                kjdVar.a(jjdVar, xidVar);
                return;
        }
    }

    public ijd(kjd kjdVar, jjd jjdVar, xid xidVar) {
        this.b = kjdVar;
        this.c = jjdVar;
        this.d = xidVar;
    }
}
