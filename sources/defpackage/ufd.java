package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class ufd extends AbstractSet {
    public final byte a;
    public final vp2 b;

    public ufd(vp2 vp2Var, byte b) {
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
                Map m = vp2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = vp2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = vp2Var.e;
                        objArr.getClass();
                        if (vaf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = vp2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new bfd(vp2Var, (byte) 1);
            default:
                Map m2 = vp2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new bfd(vp2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        vp2 vp2Var = this.b;
        switch (b) {
            case 0:
                Map m = vp2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!vp2Var.p()) {
                        int q = vp2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = vp2Var.b;
                        obj2.getClass();
                        int[] iArr = vp2Var.c;
                        iArr.getClass();
                        Object[] objArr = vp2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = vp2Var.e;
                        objArr2.getClass();
                        int a = u8f.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            vp2Var.o(a, q);
                            vp2Var.h--;
                            vp2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = vp2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (vp2Var.v(obj) != vp2.x) {
                    return true;
                }
                return false;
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
