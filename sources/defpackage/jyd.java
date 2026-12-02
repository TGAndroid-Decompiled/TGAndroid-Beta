package defpackage;

import java.util.Iterator;
public final class jyd extends wtd {
    public final transient Object s;

    public jyd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final htd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            nrd nrdVar = htd.n;
            if (objArr[i] == null) {
                h7d.j(dn9.k(i, "at index "));
                return null;
            }
        }
        return htd.A(1, objArr);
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
        return new qvd(this.s);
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
        return jg4.y("[", this.s.toString(), "]");
    }

    @Override
    public final vfc u() {
        return new qvd(this.s);
    }
}
