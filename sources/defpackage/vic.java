package defpackage;
public final class vic implements Runnable {
    public final byte a = 0;
    public final ufb b;
    public final long c;
    public final int d;

    public vic(ufb ufbVar, int i, long j) {
        this.b = ufbVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((xic) ufbVar.c)).a.s;
                uk R = mb3Var.R((s17) mb3Var.d.e);
                mb3Var.V(R, 1018, new ib3(R, i, j));
                return;
            default:
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) ((xic) ufbVar.c)).a.s;
                uk R2 = mb3Var2.R((s17) mb3Var2.d.e);
                mb3Var2.V(R2, 1021, new ib3(R2, j, i));
                return;
        }
    }

    public vic(ufb ufbVar, long j, int i) {
        this.b = ufbVar;
        this.c = j;
        this.d = i;
    }
}
