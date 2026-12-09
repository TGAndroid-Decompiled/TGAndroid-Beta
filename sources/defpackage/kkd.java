package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class kkd extends AbstractSet {
    public final byte a;
    public final lr2 b;

    public kkd(lr2 lr2Var, byte b) {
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
                Map m = lr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = lr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = lr2Var.e;
                        objArr.getClass();
                        if (qff.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = lr2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new rjd(lr2Var, (byte) 1);
            default:
                Map m2 = lr2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new rjd(lr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        lr2 lr2Var = this.b;
        switch (b) {
            case 0:
                Map m = lr2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!lr2Var.p()) {
                        int q = lr2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = lr2Var.b;
                        obj2.getClass();
                        int[] iArr = lr2Var.c;
                        iArr.getClass();
                        Object[] objArr = lr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = lr2Var.e;
                        objArr2.getClass();
                        int a = pdf.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            lr2Var.o(a, q);
                            lr2Var.h--;
                            lr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = lr2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (lr2Var.v(obj) != lr2.x) {
                    return true;
                }
                return false;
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
