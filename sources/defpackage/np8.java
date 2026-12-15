package defpackage;
public final class np8 extends vs4 {
    public final k2c f;

    public np8(l2c l2cVar) {
        super(l2cVar);
        this.f = new k2c();
    }

    @Override
    public final i2c f(int i, i2c i2cVar, boolean z) {
        l2c l2cVar = this.e;
        i2c f = l2cVar.f(i, i2cVar, z);
        if (l2cVar.m(f.c, this.f, 0L).a()) {
            Object obj = i2cVar.a;
            Object obj2 = i2cVar.b;
            int i2 = i2cVar.c;
            long j = i2cVar.d;
            long j2 = i2cVar.e;
            ha haVar = ha.c;
            f.h(obj, obj2, i2, j, j2, true);
            return f;
        }
        f.f = true;
        return f;
    }
}
