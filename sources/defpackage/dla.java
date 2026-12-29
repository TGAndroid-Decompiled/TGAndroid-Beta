package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class dla extends gla {
    public final byte b;
    public final rv5 c;
    public final rv5 d;

    public dla(rv5 rv5Var, rv5 rv5Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = rv5Var;
        this.d = rv5Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        rv5 rv5Var = this.d;
        rv5 rv5Var2 = this.c;
        switch (b) {
            case 0:
                if (!rv5Var2.contains(obj) || !rv5Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!rv5Var2.contains(obj) || ((mwa) rv5Var).d.equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                if (this.c.containsAll(collection) && this.d.containsAll(collection)) {
                    return true;
                }
                return false;
            default:
                return super.containsAll(collection);
        }
    }

    @Override
    public final boolean isEmpty() {
        byte b = this.b;
        rv5 rv5Var = this.c;
        rv5 rv5Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(rv5Var2, rv5Var);
            default:
                return ((mwa) rv5Var2).containsAll(rv5Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new p16(this);
            default:
                return new p16(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        rv5 rv5Var = this.d;
        rv5<Object> rv5Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : rv5Var2) {
                    if (rv5Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : rv5Var2) {
                    if (!((mwa) rv5Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
