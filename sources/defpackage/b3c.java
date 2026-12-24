package defpackage;
public class b3c {
    public int a;
    public int b;
    public int c;

    public b3c() {
        c();
    }

    public int a(k3c k3cVar, d3c d3cVar, w2c w2cVar, int i, boolean z) {
        return this.a - w2cVar.a(d3cVar, i);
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
            w2c w2cVar = k3c.a0;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
