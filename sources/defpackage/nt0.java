package defpackage;
public final class nt0 implements ss7 {
    public final long a;
    public final ss7[] b;
    public final int c;
    public final jt0 d;

    public nt0(long j, ss7[] ss7VarArr, int i, jt0 jt0Var) {
        this.a = j;
        this.b = ss7VarArr;
        this.c = i;
        this.d = jt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bm6 bm6Var;
        int i3 = ws7.y0;
        if (i == i3 && (bm6Var = (bm6) objArr[0]) != null) {
            long j = this.a;
            if (bm6Var.d(j)) {
                tcd tcdVar = (tcd) bm6Var.f(j);
                ss7[] ss7VarArr = this.b;
                if (ss7VarArr[0] != null) {
                    ws7.f(this.c).n(ss7VarArr[0], i3);
                    ss7VarArr[0] = null;
                }
                if (!(tcdVar instanceof edd)) {
                    tcdVar = null;
                }
                this.d.a(tcdVar);
            }
        }
    }
}
