package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class pp2 extends AbstractSet {
    public final byte a;
    public final sp2 b;

    public pp2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.clear();
                return;
            default:
                sp2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = sp2Var.f(entry.getKey());
                    if (f != -1 && Objects.equals(sp2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return sp2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new op2(sp2Var, (byte) 1);
            default:
                Map d2 = sp2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new op2(sp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                Map d = sp2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (sp2Var.i()) {
                    return false;
                }
                int e = sp2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = sp2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = sp2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = sp2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = sp2Var.e;
                Objects.requireNonNull(objArr2);
                int c = uoh.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                sp2Var.h(c, e);
                sp2Var.h--;
                sp2Var.f += 32;
                return true;
            default:
                Map d2 = sp2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (sp2Var.j(obj) == sp2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                return sp2Var.size();
            default:
                return sp2Var.size();
        }
    }
}
