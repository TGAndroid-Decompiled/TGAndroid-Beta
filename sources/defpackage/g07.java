package defpackage;
public abstract class g07 extends hm2 {
    public final long s;

    public g07(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(mc3Var, sc3Var, 1, ix4Var, i, obj, j, j2, str);
        ix4Var.getClass();
        this.s = j3;
    }

    public long b() {
        long j = this.s;
        if (j == -1) {
            return -1L;
        }
        return j + 1;
    }

    public boolean c() {
        throw null;
    }
}
