package defpackage;

import java.util.Iterator;
public final class epg extends skg {
    public final transient Object s;

    public epg(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final dkg A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            jig jigVar = dkg.n;
            if (objArr[i] == null) {
                i1g.h(emb.j(i, "at index "));
                return null;
            }
        }
        return dkg.A(1, objArr);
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
        return new mmg(this.s);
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
        return ss6.o("[", this.s.toString(), "]");
    }

    @Override
    public final b5f u() {
        return new mmg(this.s);
    }
}
