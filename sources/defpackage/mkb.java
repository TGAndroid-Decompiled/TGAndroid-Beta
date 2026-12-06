package defpackage;
public abstract class mkb {
    public p9c b;
    public ka4 c;
    public zx7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final xx7 a = new xx7();
    public xp4 j = new xp4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(r48 r48Var) {
        byte[] bArr = r48Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                r48Var.O(4);
                r48Var.I();
            }
            int b = eue.b(i, r48Var);
            r48Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(r48 r48Var, long j, xp4 xp4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new xp4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
