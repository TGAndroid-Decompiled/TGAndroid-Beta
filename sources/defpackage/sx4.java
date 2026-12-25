package defpackage;
public abstract class sx4 implements iga {
    public final iga a;

    public sx4(iga igaVar) {
        this.a = igaVar;
    }

    @Override
    public final boolean c() {
        return this.a.c();
    }

    @Override
    public final boolean e() {
        return this.a.e();
    }

    @Override
    public hga f(long j) {
        return this.a.f(j);
    }

    @Override
    public long h() {
        return this.a.h();
    }
}
