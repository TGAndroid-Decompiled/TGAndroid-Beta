package defpackage;
public abstract class rib {
    public v7c b;
    public ha4 c;
    public jw7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final hw7 a = new hw7();
    public qib j = new qib((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(d38 d38Var) {
        byte[] bArr = d38Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                d38Var.O(4);
                d38Var.I();
            }
            int b = jse.b(i, d38Var);
            d38Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(d38 d38Var, long j, qib qibVar);

    public void d(boolean z) {
        if (z) {
            this.j = new qib((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
