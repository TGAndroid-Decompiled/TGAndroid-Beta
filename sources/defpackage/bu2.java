package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class bu2 extends AbstractSet {
    public final byte a;
    public final eu2 b;

    public bu2(eu2 eu2Var, byte b) {
        this.a = b;
        this.b = eu2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                eu2Var.clear();
                return;
            default:
                eu2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = eu2Var.f(entry.getKey());
                    if (f != -1 && pjf.a(eu2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return eu2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new au2(eu2Var, (byte) 1);
            default:
                Map d2 = eu2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new au2(eu2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                Map d = eu2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (eu2Var.i()) {
                    return false;
                }
                int e = eu2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = eu2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = eu2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = eu2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = eu2Var.e;
                Objects.requireNonNull(objArr2);
                int c = k1f.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                eu2Var.h(c, e);
                eu2Var.h--;
                eu2Var.f += 32;
                return true;
            default:
                Map d2 = eu2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (eu2Var.j(obj) == eu2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        eu2 eu2Var = this.b;
        switch (b) {
            case 0:
                return eu2Var.size();
            default:
                return eu2Var.size();
        }
    }
}
