package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
public final class sea extends AbstractSet {
    public final byte a;
    public final hs5 b;
    public final hs5 c;

    public sea(hs5 hs5Var, hs5 hs5Var2, byte b) {
        this.a = b;
        this.b = hs5Var;
        this.c = hs5Var2;
    }

    public static int k(Set set) {
        if (set instanceof sea) {
            return ((sea) set).h();
        }
        return set.size();
    }

    @Override
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final hs5 c() {
        int k = k(this.b);
        if (k == 0) {
            return de9.s;
        }
        knh.b(k, "expectedSize");
        ?? pr5Var = new pr5(k);
        pr5Var.d = new Object[hs5.o(k)];
        vgf g = g();
        while (true) {
            ey5 ey5Var = (ey5) g;
            if (ey5Var.hasNext()) {
                Object next = ey5Var.next();
                next.getClass();
                pr5Var.f(next);
            } else {
                return pr5Var.h();
            }
        }
    }

    @Override
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5 hs5Var2 = this.b;
        switch (b) {
            case 0:
                if (!hs5Var2.contains(obj) || !hs5Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!hs5Var2.contains(obj) || ((vpa) hs5Var).d.equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                if (this.b.containsAll(collection) && this.c.containsAll(collection)) {
                    return true;
                }
                return false;
            default:
                return super.containsAll(collection);
        }
    }

    @Override
    public final boolean equals(Object obj) {
        Set set;
        int k;
        int size;
        if (obj != this) {
            if ((obj instanceof Set) && l() <= (k = k((set = (Set) obj)))) {
                if (set instanceof sea) {
                    size = ((sea) set).l();
                } else {
                    size = set.size();
                }
                if (h() >= size) {
                    vgf g = g();
                    int i = 0;
                    while (true) {
                        ey5 ey5Var = (ey5) g;
                        if (ey5Var.hasNext()) {
                            try {
                                if (!set.contains(ey5Var.next())) {
                                    break;
                                }
                                i++;
                            } catch (ClassCastException | NullPointerException unused) {
                            }
                        } else if (i != k) {
                            if (i >= size) {
                                Iterator it = set.iterator();
                                int i2 = 0;
                                while (it.hasNext()) {
                                    it.next();
                                    i2++;
                                    if (i2 > i) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final vgf g() {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5 hs5Var2 = this.b;
        switch (b) {
            case 0:
                return new ey5(hs5Var2, hs5Var);
            default:
                return new ey5(hs5Var2, (vpa) hs5Var);
        }
    }

    public final int h() {
        byte b = this.a;
        hs5 hs5Var = this.b;
        switch (b) {
            case 0:
                return Math.min(k(hs5Var), k(this.c));
            default:
                return k(hs5Var);
        }
    }

    @Override
    public final boolean isEmpty() {
        byte b = this.a;
        hs5 hs5Var = this.b;
        hs5 hs5Var2 = this.c;
        switch (b) {
            case 0:
                return Collections.disjoint(hs5Var2, hs5Var);
            default:
                return ((vpa) hs5Var2).containsAll(hs5Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return g();
            default:
                return g();
        }
    }

    public final int l() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return Math.max(this.b.size() - k((vpa) this.c), 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int size() {
        byte b = this.a;
        hs5 hs5Var = this.c;
        hs5<Object> hs5Var2 = this.b;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : hs5Var2) {
                    if (hs5Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : hs5Var2) {
                    if (!((vpa) hs5Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
