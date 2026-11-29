package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class oq2 extends AbstractSet {
    public final byte a;
    public final rq2 b;

    public oq2(rq2 rq2Var, byte b) {
        this.a = b;
        this.b = rq2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                rq2Var.clear();
                return;
            default:
                rq2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = rq2Var.f(entry.getKey());
                    if (f != -1 && eye.a(rq2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return rq2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new nq2(rq2Var, (byte) 1);
            default:
                Map d2 = rq2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new nq2(rq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                Map d = rq2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (rq2Var.i()) {
                    return false;
                }
                int e = rq2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = rq2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = rq2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = rq2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = rq2Var.e;
                Objects.requireNonNull(objArr2);
                int c = h0e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                rq2Var.h(c, e);
                rq2Var.h--;
                rq2Var.f += 32;
                return true;
            default:
                Map d2 = rq2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (rq2Var.j(obj) == rq2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        rq2 rq2Var = this.b;
        switch (b) {
            case 0:
                return rq2Var.size();
            default:
                return rq2Var.size();
        }
    }
}
