package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class rp2 extends AbstractSet {
    public final byte a;
    public final up2 b;

    public rp2(up2 up2Var, byte b) {
        this.a = b;
        this.b = up2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.clear();
                return;
            default:
                up2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = up2Var.f(entry.getKey());
                    if (f != -1 && sxe.a(up2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return up2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new qp2(up2Var, (byte) 1);
            default:
                Map d2 = up2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new qp2(up2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                Map d = up2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (up2Var.i()) {
                    return false;
                }
                int e = up2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = up2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = up2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = up2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = up2Var.e;
                Objects.requireNonNull(objArr2);
                int c = qzd.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                up2Var.h(c, e);
                up2Var.h--;
                up2Var.f += 32;
                return true;
            default:
                Map d2 = up2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (up2Var.j(obj) == up2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                return up2Var.size();
            default:
                return up2Var.size();
        }
    }
}
