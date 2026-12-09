package defpackage;

import java.util.List;
public abstract class cnb extends dc3 implements vmb {
    public vmb a;
    public long b;

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final int g(long j) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.g(j - this.b);
    }

    @Override
    public final long i(int i) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.i(i) + this.b;
    }

    @Override
    public final List m(long j) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.m(j - this.b);
    }

    @Override
    public final int q() {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.q();
    }
}
