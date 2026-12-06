package defpackage;

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class dr2 extends AbstractSet {
    public final byte a;
    public final gr2 b;

    public dr2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.clear();
                return;
            default:
                gr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = gr2Var.f(entry.getKey());
                    if (f != -1 && n3f.a(gr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return gr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                if (d != null) {
                    return d.entrySet().iterator();
                }
                return new cr2(gr2Var, (byte) 1);
            default:
                Map d2 = gr2Var.d();
                if (d2 != null) {
                    return d2.keySet().iterator();
                }
                return new cr2(gr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map d = gr2Var.d();
                if (d != null) {
                    return d.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (gr2Var.i()) {
                    return false;
                }
                int e = gr2Var.e();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = gr2Var.b;
                Objects.requireNonNull(obj2);
                int[] iArr = gr2Var.c;
                Objects.requireNonNull(iArr);
                Object[] objArr = gr2Var.d;
                Objects.requireNonNull(objArr);
                Object[] objArr2 = gr2Var.e;
                Objects.requireNonNull(objArr2);
                int c = u6e.c(key, value, e, obj2, iArr, objArr, objArr2);
                if (c == -1) {
                    return false;
                }
                gr2Var.h(c, e);
                gr2Var.h--;
                gr2Var.f += 32;
                return true;
            default:
                Map d2 = gr2Var.d();
                if (d2 != null) {
                    return d2.keySet().remove(obj);
                }
                if (gr2Var.j(obj) == gr2.w) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                return gr2Var.size();
            default:
                return gr2Var.size();
        }
    }
}
