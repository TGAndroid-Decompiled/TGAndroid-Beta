package defpackage;
public abstract class umb {
    public e0f b;
    public zb4 c;
    public r18 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final p18 a = new p18();
    public ul9 j = new ul9((byte) 8, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(r88 r88Var) {
        byte[] bArr = r88Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                r88Var.O(4);
                r88Var.I();
            }
            int b = soh.b(i, r88Var);
            r88Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(r88 r88Var, long j, ul9 ul9Var);

    public void d(boolean z) {
        if (z) {
            this.j = new ul9((byte) 8, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
