package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class isa extends lsa {
    public final byte b;
    public final g06 c;
    public final g06 d;

    public isa(g06 g06Var, g06 g06Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = g06Var;
        this.d = g06Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        g06 g06Var = this.d;
        g06 g06Var2 = this.c;
        switch (b) {
            case 0:
                if (!g06Var2.contains(obj) || !g06Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!g06Var2.contains(obj) || ((e4b) g06Var).d.equals(obj)) {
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
        g06 g06Var = this.c;
        g06 g06Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(g06Var2, g06Var);
            default:
                return ((e4b) g06Var2).containsAll(g06Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new g66(this);
            default:
                return new g66(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        g06 g06Var = this.d;
        g06<Object> g06Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : g06Var2) {
                    if (g06Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : g06Var2) {
                    if (!((e4b) g06Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
