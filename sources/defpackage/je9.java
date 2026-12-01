package defpackage;
public final class je9 extends yr5 {
    public static final je9 n;
    public final transient ev7 e;
    public final transient int f;
    public transient xr5 h;

    static {
        ?? obj = new Object();
        obj.d(3);
        n = new je9(obj);
    }

    public je9(ev7 ev7Var) {
        this.e = ev7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = ev7Var.c;
            if (i < i2) {
                y1f.j(i, i2);
                j += ev7Var.b[i];
                i++;
            } else {
                this.f = wve.d(j);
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
