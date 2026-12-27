package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class tt2 extends AbstractSet {
    public final byte a;
    public final wt2 b;

    public tt2(wt2 wt2Var, byte b) {
        this.a = b;
        this.b = wt2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                wt2Var.clear();
                return;
            default:
                wt2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map d = wt2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = wt2Var.f(entry.getKey());
                    if (f != -1 && z2h.a(wt2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return wt2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map d = wt2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new st2(wt2Var, (byte) 1);
            default:
                Map d2 = wt2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new st2(wt2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                Map d = wt2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (wt2Var.i()) {
                    return false;
                }
                int e = wt2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = wt2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = wt2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = wt2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = wt2Var.e;
                Objects.requireNonNull(objArr2);
                int c = wkg.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                wt2Var.h(c, e);
                wt2Var.h--;
                wt2Var.f += 32;
                return true;
            default:
                Map d2 = wt2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (wt2Var.j(obj) == wt2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        wt2 wt2Var = this.b;
        switch (b) {
            case 0:
                return wt2Var.size();
            default:
                return wt2Var.size();
        }
    }
}
