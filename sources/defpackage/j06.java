package defpackage;

import java.util.Set;
public final class j06 extends jr {
    public final sq9 E() {
        if (this.b == 0) {
            return sq9.r;
        }
        return new sq9(this.b, (Object[]) this.c);
    }

    public final void F(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override
    public final x06 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override
    public final jr x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override
    public final jr y(Set set) {
        super.y(set);
        return this;
    }
}
