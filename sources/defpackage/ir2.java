package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ir2 extends AbstractSet {
    public final byte a;
    public final lr2 b;

    public ir2(lr2 lr2Var, byte b) {
        this.a = b;
        this.b = lr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                lr2Var.clear();
                return;
            default:
                lr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = lr2Var.f(entry.getKey());
                    if (f != -1 && i4f.a(lr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return lr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new hr2(lr2Var, (byte) 1);
            default:
                Map d2 = lr2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new hr2(lr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map d = lr2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (lr2Var.i()) {
                    return false;
                }
                int e = lr2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = lr2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = lr2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = lr2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = lr2Var.e;
                Objects.requireNonNull(objArr2);
                int c = n7e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                lr2Var.h(c, e);
                lr2Var.h--;
                lr2Var.f += 32;
                return true;
            default:
                Map d2 = lr2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (lr2Var.j(obj) == lr2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                return lr2Var.size();
            default:
                return lr2Var.size();
        }
    }
}
