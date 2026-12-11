package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class hr2 extends AbstractSet {
    public final byte a;
    public final kr2 b;

    public hr2(kr2 kr2Var, byte b) {
        this.a = b;
        this.b = kr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                kr2Var.clear();
                return;
            default:
                kr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = kr2Var.f(entry.getKey());
                    if (f != -1 && z3f.a(kr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return kr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new gr2(kr2Var, (byte) 1);
            default:
                Map d2 = kr2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new gr2(kr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                Map d = kr2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (kr2Var.i()) {
                    return false;
                }
                int e = kr2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = kr2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = kr2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = kr2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = kr2Var.e;
                Objects.requireNonNull(objArr2);
                int c = g7e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                kr2Var.h(c, e);
                kr2Var.h--;
                kr2Var.f += 32;
                return true;
            default:
                Map d2 = kr2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (kr2Var.j(obj) == kr2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        kr2 kr2Var = this.b;
        switch (b) {
            case 0:
                return kr2Var.size();
            default:
                return kr2Var.size();
        }
    }
}
