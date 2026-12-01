package defpackage;
public abstract class uhb {
    public x6c b;
    public m94 c;
    public pv7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final nv7 a = new nv7();
    public thb j = new thb((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(j28 j28Var) {
        byte[] bArr = j28Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                j28Var.O(4);
                j28Var.I();
            }
            int b = hre.b(i, j28Var);
            j28Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(j28 j28Var, long j, thb thbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new thb((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
