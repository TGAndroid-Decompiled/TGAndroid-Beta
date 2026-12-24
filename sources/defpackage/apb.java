package defpackage;
public abstract class apb {
    public wec b;
    public bb4 c;
    public j18 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final h18 a = new h18();
    public zob j = new zob((byte) 0, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(m88 m88Var) {
        byte[] bArr = m88Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                m88Var.O(4);
                m88Var.I();
            }
            int b = yze.b(i, m88Var);
            m88Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(m88 m88Var, long j, zob zobVar);

    public void d(boolean z) {
        if (z) {
            this.j = new zob((byte) 0, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
