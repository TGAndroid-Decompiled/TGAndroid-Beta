package defpackage;
public class nob {
    public int a;
    public int b;
    public int c;

    public nob() {
        c();
    }

    public int a(wob wobVar, pob pobVar, iob iobVar, int i, boolean z) {
        return this.a - iobVar.a(pobVar, i);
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
            iob iobVar = wob.U;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
