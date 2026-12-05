package defpackage;
public final class eg9 extends bt5 {
    public static final eg9 n;
    public final transient dx7 e;
    public final transient int f;
    public transient at5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new eg9(obj);
    }

    public eg9(dx7 dx7Var) {
        this.e = dx7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = dx7Var.c;
            if (i < i2) {
                q4f.j(i, i2);
                j += dx7Var.b[i];
                i++;
            } else {
                this.f = kye.d(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
