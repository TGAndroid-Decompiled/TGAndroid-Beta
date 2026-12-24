package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class rpd extends AbstractSet {
    public final byte a;
    public final ur2 b;

    public rpd(ur2 ur2Var, byte b) {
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
                Map m = ur2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = ur2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = ur2Var.e;
                        objArr.getClass();
                        if (ukf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = ur2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new yod(ur2Var, (byte) 1);
            default:
                Map m2 = ur2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new yod(ur2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map m = ur2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!ur2Var.p()) {
                        int q = ur2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = ur2Var.b;
                        obj2.getClass();
                        int[] iArr = ur2Var.c;
                        iArr.getClass();
                        Object[] objArr = ur2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = ur2Var.e;
                        objArr2.getClass();
                        int a = uif.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            ur2Var.o(a, q);
                            ur2Var.h--;
                            ur2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = ur2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (ur2Var.v(obj) != ur2.x) {
                    return true;
                }
                return false;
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
