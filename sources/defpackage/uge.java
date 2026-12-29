package defpackage;
public class uge {
    public int a;
    public int b;
    public int c;

    public uge() {
        c();
    }

    public int a(che cheVar, wge wgeVar, pge pgeVar, int i, boolean z) {
        return this.a - pgeVar.a(wgeVar, i);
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
            pge pgeVar = che.a0;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
