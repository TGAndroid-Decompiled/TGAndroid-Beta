package defpackage;
public class qnb {
    public int a;
    public int b;
    public int c;

    public qnb() {
        c();
    }

    public int a(znb znbVar, snb snbVar, lnb lnbVar, int i, boolean z) {
        return this.a - lnbVar.a(snbVar, i);
    }

    public void b(int i, int i2) {
        this.a = Math.max(this.a, i);
        this.b = Math.max(this.b, i2);
    }

    public void c() {
        this.a = Integer.MIN_VALUE;
        this.b = Integer.MIN_VALUE;
        this.c = 2;
    }

    public int d(boolean z) {
        if (!z) {
            int i = this.c;
            lnb lnbVar = znb.U;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
