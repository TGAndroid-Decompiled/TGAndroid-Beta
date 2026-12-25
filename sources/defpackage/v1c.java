package defpackage;
public class v1c {
    public int a;
    public int b;
    public int c;

    public v1c() {
        c();
    }

    public int a(e2c e2cVar, x1c x1cVar, q1c q1cVar, int i, boolean z) {
        return this.a - q1cVar.a(x1cVar, i);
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
            q1c q1cVar = e2c.a0;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
