package defpackage;
public abstract class dlb {
    public dac b;
    public na4 c;
    public ry7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final py7 a = new py7();
    public bq4 j = new bq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(o58 o58Var) {
        byte[] bArr = o58Var.a;
        if (bArr[0] == -1) {
            int i = (bArr[2] & 255) >> 4;
            if (i == 6 || i == 7) {
                o58Var.O(4);
                o58Var.I();
            }
            int b = pue.b(i, o58Var);
            o58Var.N(0);
            return b;
        }
        return -1L;
    }

    public abstract boolean c(o58 o58Var, long j, bq4 bq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new bq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
