package defpackage;
public abstract class lfb {
    public o4c b;
    public p84 c;
    public gt7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final et7 a = new et7();
    public z9b j = new z9b((byte) 1, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(b08 b08Var) {
        byte[] bArr = b08Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                b08Var.O(4);
                b08Var.I();
            }
            int b = eoe.b(i, b08Var);
            b08Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(b08 b08Var, long j, z9b z9bVar);

    public void d(boolean z) {
        if (z) {
            this.j = new z9b((byte) 1, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
