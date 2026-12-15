package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class tr2 extends AbstractSet {
    public final byte a;
    public final wr2 b;

    public tr2(wr2 wr2Var, byte b) {
        this.a = b;
        this.b = wr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                wr2Var.clear();
                return;
            default:
                wr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = wr2Var.f(entry.getKey());
                    if (f != -1 && k6f.a(wr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return wr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new sr2(wr2Var, (byte) 1);
            default:
                Map d2 = wr2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new sr2(wr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                Map d = wr2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (wr2Var.i()) {
                    return false;
                }
                int e = wr2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = wr2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = wr2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = wr2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = wr2Var.e;
                Objects.requireNonNull(objArr2);
                int c = s9e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                wr2Var.h(c, e);
                wr2Var.h--;
                wr2Var.f += 32;
                return true;
            default:
                Map d2 = wr2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (wr2Var.j(obj) == wr2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        wr2 wr2Var = this.b;
        switch (b) {
            case 0:
                return wr2Var.size();
            default:
                return wr2Var.size();
        }
    }
}
