package defpackage;
public abstract class ekb {
    public j9c b;
    public ga4 c;
    public sx7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final qx7 a = new qx7();
    public dkb j = new dkb((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(l48 l48Var) {
        byte[] bArr = l48Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                l48Var.O(4);
                l48Var.I();
            }
            int b = zte.b(i, l48Var);
            l48Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(l48 l48Var, long j, dkb dkbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new dkb((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
