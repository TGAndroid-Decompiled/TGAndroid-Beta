package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class ija extends lja {
    public final byte b;
    public final pv5 c;
    public final pv5 d;

    public ija(pv5 pv5Var, pv5 pv5Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = pv5Var;
        this.d = pv5Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        pv5 pv5Var = this.d;
        pv5 pv5Var2 = this.c;
        switch (b) {
            case 0:
                if (!pv5Var2.contains(obj) || !pv5Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!pv5Var2.contains(obj) || ((sua) pv5Var).d.equals(obj)) {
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
        pv5 pv5Var = this.c;
        pv5 pv5Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(pv5Var2, pv5Var);
            default:
                return ((sua) pv5Var2).containsAll(pv5Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new o16(this);
            default:
                return new o16(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        pv5 pv5Var = this.d;
        pv5<Object> pv5Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : pv5Var2) {
                    if (pv5Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : pv5Var2) {
                    if (!((sua) pv5Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
