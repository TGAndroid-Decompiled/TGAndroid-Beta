package defpackage;
public abstract class sgb {
    public v5c b;
    public r84 c;
    public ou7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final mu7 a = new mu7();
    public gbb j = new gbb((byte) 1, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(i18 i18Var) {
        byte[] bArr = i18Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                i18Var.O(4);
                i18Var.I();
            }
            int b = cqe.b(i, i18Var);
            i18Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(i18 i18Var, long j, gbb gbbVar);

    public void d(boolean z) {
        if (z) {
            this.j = new gbb((byte) 1, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
