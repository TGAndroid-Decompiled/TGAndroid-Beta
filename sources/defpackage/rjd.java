package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class rjd extends AbstractSet {
    public final byte a;
    public final gr2 b;

    public rjd(gr2 gr2Var, byte b) {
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
                Map m = gr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = gr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = gr2Var.e;
                        objArr.getClass();
                        if (vef.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = gr2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new yid(gr2Var, (byte) 1);
            default:
                Map m2 = gr2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new yid(gr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map m = gr2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!gr2Var.p()) {
                        int q = gr2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = gr2Var.b;
                        obj2.getClass();
                        int[] iArr = gr2Var.c;
                        iArr.getClass();
                        Object[] objArr = gr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = gr2Var.e;
                        objArr2.getClass();
                        int a = vcf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            gr2Var.o(a, q);
                            gr2Var.h--;
                            gr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = gr2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (gr2Var.v(obj) != gr2.x) {
                    return true;
                }
                return false;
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
