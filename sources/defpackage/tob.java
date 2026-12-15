package defpackage;

import java.util.List;
public abstract class tob extends pc3 implements mob {
    public mob a;
    public long b;

    @Override
    public final int b(long j) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.b(j - this.b);
    }

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final long d(int i) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.d(i) + this.b;
    }

    @Override
    public final List g(long j) {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.g(j - this.b);
    }

    @Override
    public final int h() {
        mob mobVar = this.a;
        mobVar.getClass();
        return mobVar.h();
    }
}
