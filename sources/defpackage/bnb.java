package defpackage;
public abstract class bnb {
    public hcc b;
    public eb4 c;
    public wz7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final uz7 a = new uz7();
    public rq4 j = new rq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(v68 v68Var) {
        byte[] bArr = v68Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                v68Var.O(4);
                v68Var.I();
            }
            int b = axe.b(i, v68Var);
            v68Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(v68 v68Var, long j, rq4 rq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new rq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
