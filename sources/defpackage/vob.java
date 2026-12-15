package defpackage;

import java.util.List;
public abstract class vob extends pc3 implements oob {
    public oob a;
    public long b;

    @Override
    public final int b(long j) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.b(j - this.b);
    }

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final long d(int i) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.d(i) + this.b;
    }

    @Override
    public final List g(long j) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.g(j - this.b);
    }

    @Override
    public final int h() {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.h();
    }
}
