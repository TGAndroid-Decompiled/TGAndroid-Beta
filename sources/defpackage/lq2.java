package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class lq2 extends AbstractSet {
    public final byte a;
    public final oq2 b;

    public lq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.clear();
                return;
            default:
                oq2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = oq2Var.f(entry.getKey());
                    if (f != -1 && p0f.a(oq2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return oq2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new kq2(oq2Var, (byte) 1);
            default:
                Map d2 = oq2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new kq2(oq2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map d = oq2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (oq2Var.i()) {
                    return false;
                }
                int e = oq2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = oq2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = oq2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = oq2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = oq2Var.e;
                Objects.requireNonNull(objArr2);
                int c = a4e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                oq2Var.h(c, e);
                oq2Var.h--;
                oq2Var.f += 32;
                return true;
            default:
                Map d2 = oq2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (oq2Var.j(obj) == oq2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                return oq2Var.size();
            default:
                return oq2Var.size();
        }
    }
}
