package defpackage;
public abstract class ilb {
    public jac b;
    public oa4 c;
    public ez7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final cz7 a = new cz7();
    public dq4 j = new dq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(z58 z58Var) {
        byte[] bArr = z58Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                z58Var.O(4);
                z58Var.I();
            }
            int b = xue.b(i, z58Var);
            z58Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(z58 z58Var, long j, dq4 dq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new dq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
