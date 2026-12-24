package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class rr2 extends AbstractSet {
    public final byte a;
    public final ur2 b;

    public rr2(ur2 ur2Var, byte b) {
        this.a = b;
        this.b = ur2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                ur2Var.clear();
                return;
            default:
                ur2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = ur2Var.f(entry.getKey());
                    if (f != -1 && o9f.a(ur2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return ur2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new qr2(ur2Var, (byte) 1);
            default:
                Map d2 = ur2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new qr2(ur2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map d = ur2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (ur2Var.i()) {
                    return false;
                }
                int e = ur2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = ur2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = ur2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = ur2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = ur2Var.e;
                Objects.requireNonNull(objArr2);
                int c = cce.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                ur2Var.h(c, e);
                ur2Var.h--;
                ur2Var.f += 32;
                return true;
            default:
                Map d2 = ur2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (ur2Var.j(obj) == ur2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                return ur2Var.size();
            default:
                return ur2Var.size();
        }
    }
}
