package defpackage;

import java.util.Set;
public final class n06 extends lr {
    public final yp9 D() {
        if (this.b == 0) {
            return yp9.r;
        }
        return new yp9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override
    public final b16 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override
    public final lr x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override
    public final lr y(Set set) {
        super.y(set);
        return this;
    }
}
