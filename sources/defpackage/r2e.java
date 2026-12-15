package defpackage;

import java.util.Iterator;
public final class r2e extends eyd {
    public final transient Object s;

    public r2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final oxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            uvd uvdVar = oxd.n;
            if (objArr[i] == null) {
                xad.f(ps9.j(i, "at index "));
                return null;
            }
        }
        return oxd.A(1, objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override
    public final Iterator iterator() {
        return new yzd(this.s);
    }

    @Override
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override
    public final int size() {
        return 1;
    }

    @Override
    public final String toString() {
        return io4.x("[", this.s.toString(), "]");
    }

    @Override
    public final bkc u() {
        return new yzd(this.s);
    }
}
