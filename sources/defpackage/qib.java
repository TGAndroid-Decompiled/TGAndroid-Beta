package defpackage;
public abstract class qib {
    public u7c b;
    public ga4 c;
    public iw7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final gw7 a = new gw7();
    public pib j = new pib((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(c38 c38Var) {
        byte[] bArr = c38Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                c38Var.O(4);
                c38Var.I();
            }
            int b = jse.b(i, c38Var);
            c38Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(c38 c38Var, long j, pib pibVar);

    public void d(boolean z) {
        if (z) {
            this.j = new pib((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
