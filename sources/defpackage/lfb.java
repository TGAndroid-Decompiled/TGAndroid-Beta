package defpackage;
public abstract class lfb {
    public m8f b;
    public y94 c;
    public jx7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final hx7 a = new hx7();
    public xc9 j = new xc9((byte) 12, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(h48 h48Var) {
        byte[] bArr = h48Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                h48Var.O(4);
                h48Var.I();
            }
            int b = bxh.b(i, h48Var);
            h48Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(h48 h48Var, long j, xc9 xc9Var);

    public void d(boolean z) {
        if (z) {
            this.j = new xc9((byte) 12, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
