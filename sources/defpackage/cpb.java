package defpackage;

import java.util.List;
public abstract class cpb extends zb3 implements vob {
    public vob a;
    public long b;

    @Override
    public final long G(int i) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.G(i) + this.b;
    }

    @Override
    public final List V(long j) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.V(j - this.b);
    }

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final int g(long j) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.g(j - this.b);
    }

    @Override
    public final int o0() {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.o0();
    }
}
