package defpackage;

import java.util.Set;
public final class kz5 extends lq {
    public final gp9 D() {
        if (this.b == 0) {
            return gp9.r;
        }
        return new gp9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override
    public final yz5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override
    public final lq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override
    public final lq y(Set set) {
        super.y(set);
        return this;
    }
}
