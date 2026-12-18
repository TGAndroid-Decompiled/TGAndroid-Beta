package defpackage;
public class a1c {
    public int a;
    public int b;
    public int c;

    public a1c() {
        c();
    }

    public int a(j1c j1cVar, c1c c1cVar, v0c v0cVar, int i, boolean z) {
        return this.a - v0cVar.a(c1cVar, i);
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
            v0c v0cVar = j1c.a0;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
