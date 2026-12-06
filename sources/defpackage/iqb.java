package defpackage;
public class iqb {
    public int a;
    public int b;
    public int c;

    public iqb() {
        c();
    }

    public int a(rqb rqbVar, kqb kqbVar, dqb dqbVar, int i, boolean z) {
        return this.a - dqbVar.a(kqbVar, i);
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
            dqb dqbVar = rqb.U;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
