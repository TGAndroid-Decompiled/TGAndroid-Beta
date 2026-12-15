package defpackage;
public class tsb {
    public int a;
    public int b;
    public int c;

    public tsb() {
        c();
    }

    public int a(ctb ctbVar, vsb vsbVar, osb osbVar, int i, boolean z) {
        return this.a - osbVar.a(vsbVar, i);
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
            osb osbVar = ctb.U;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
