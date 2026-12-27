package defpackage;
public abstract class nwb {
    public z5e b;
    public of4 c;
    public q78 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final o78 a = new o78();
    public l8b j = new l8b((byte) 2, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(te8 te8Var) {
        byte[] bArr = te8Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                te8Var.O(4);
                te8Var.I();
            }
            int b = iug.b(i, te8Var);
            te8Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(te8 te8Var, long j, l8b l8bVar);

    public void d(boolean z) {
        if (z) {
            this.j = new l8b((byte) 2, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
