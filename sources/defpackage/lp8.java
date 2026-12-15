package defpackage;
public final class lp8 extends vs4 {
    public final i2c f;

    public lp8(j2c j2cVar) {
        super(j2cVar);
        this.f = new i2c();
    }

    @Override
    public final g2c f(int i, g2c g2cVar, boolean z) {
        j2c j2cVar = this.e;
        g2c f = j2cVar.f(i, g2cVar, z);
        if (j2cVar.m(f.c, this.f, 0L).a()) {
            Object obj = g2cVar.a;
            Object obj2 = g2cVar.b;
            int i2 = g2cVar.c;
            long j = g2cVar.d;
            long j2 = g2cVar.e;
            ha haVar = ha.c;
            f.h(obj, obj2, i2, j, j2, true);
            return f;
        }
        f.f = true;
        return f;
    }
}
