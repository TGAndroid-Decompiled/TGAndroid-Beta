package defpackage;

import java.util.List;
public abstract class qob extends pc3 implements job {
    public job a;
    public long b;

    @Override
    public final int b(long j) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.b(j - this.b);
    }

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final long d(int i) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.d(i) + this.b;
    }

    @Override
    public final List g(long j) {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.g(j - this.b);
    }

    @Override
    public final int h() {
        job jobVar = this.a;
        jobVar.getClass();
        return jobVar.h();
    }
}
