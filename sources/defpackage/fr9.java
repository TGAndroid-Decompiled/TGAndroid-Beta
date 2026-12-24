package defpackage;
public final class fr9 extends l16 {
    public static final fr9 n;
    public final transient v68 e;
    public final transient int f;
    public transient k16 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new fr9(obj);
    }

    public fr9(v68 v68Var) {
        this.e = v68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = v68Var.c;
            if (i < i2) {
                alf.j(i, i2);
                j += v68Var.b[i];
                i++;
            } else {
                this.f = oef.e(j);
                return;
            }
        }
    }

    @Override
    public final boolean m() {
        throw null;
    }

    @Override
    public final n16 o() {
        k16 k16Var = this.h;
        if (k16Var == null) {
            k16 k16Var2 = new k16(this, (byte) 1);
            this.h = k16Var2;
            return k16Var2;
        }
        return k16Var;
    }

    @Override
    public final int size() {
        return this.f;
    }
}
