package defpackage;
public abstract class vfb {
    public y4c b;
    public j94 c;
    public qt7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final ot7 a = new ot7();
    public ufb j = new ufb((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(n08 n08Var) {
        byte[] bArr = n08Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                n08Var.O(4);
                n08Var.I();
            }
            int b = uoe.b(i, n08Var);
            n08Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(n08 n08Var, long j, ufb ufbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new ufb((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
