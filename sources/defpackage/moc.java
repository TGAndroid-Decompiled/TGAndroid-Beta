package defpackage;
public final class moc implements Runnable {
    public final byte a = 0;
    public final vec b;
    public final long c;
    public final int d;

    public moc(vec vecVar, int i, long j) {
        this.b = vecVar;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        vec vecVar = this.b;
        switch (b) {
            case 0:
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((ooc) vecVar.c)).a.s;
                ok R = nc3Var.R((n57) nc3Var.d.e);
                nc3Var.V(R, 1018, new jc3(R, i, j));
                return;
            default:
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) ((ooc) vecVar.c)).a.s;
                ok R2 = nc3Var2.R((n57) nc3Var2.d.e);
                nc3Var2.V(R2, 1021, new jc3(R2, j, i));
                return;
        }
    }

    public moc(vec vecVar, long j, int i) {
        this.b = vecVar;
        this.c = j;
        this.d = i;
    }
}
