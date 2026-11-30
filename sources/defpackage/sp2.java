package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class sp2 extends AbstractSet {
    public final byte a;
    public final vp2 b;

    public sp2(vp2 vp2Var, byte b) {
        this.a = b;
        this.b = vp2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                vp2Var.clear();
                return;
            default:
                vp2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map d = vp2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = vp2Var.f(entry.getKey());
                    if (f != -1 && mze.a(vp2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return vp2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map d = vp2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new rp2(vp2Var, (byte) 1);
            default:
                Map d2 = vp2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new rp2(vp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map d = vp2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (vp2Var.i()) {
                    return false;
                }
                int e = vp2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = vp2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = vp2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = vp2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = vp2Var.e;
                Objects.requireNonNull(objArr2);
                int c = f2e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                vp2Var.h(c, e);
                vp2Var.h--;
                vp2Var.f += 32;
                return true;
            default:
                Map d2 = vp2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (vp2Var.j(obj) == vp2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                return vp2Var.size();
            default:
                return vp2Var.size();
        }
    }
}
