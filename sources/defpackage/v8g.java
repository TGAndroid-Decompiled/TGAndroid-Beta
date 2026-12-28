package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
public final class v8g extends AbstractSet {
    public final byte a;
    public final hr2 b;

    public v8g(hr2 hr2Var, byte b) {
        this.a = b;
        this.b = hr2Var;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                hr2Var.clear();
                return;
            default:
                hr2Var.clear();
                return;
        }
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = hr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = hr2Var.e;
                        objArr.getClass();
                        if (h5i.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return hr2Var.containsKey(obj);
        }
    }

    @Override
    public final Iterator iterator() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                if (m != null) {
                    return m.entrySet().iterator();
                }
                return new f8g(hr2Var, (byte) 1);
            default:
                Map m2 = hr2Var.m();
                if (m2 != null) {
                    return m2.keySet().iterator();
                }
                return new f8g(hr2Var, (byte) 0);
        }
    }

    @Override
    public final boolean remove(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                if (m != null) {
                    return m.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!hr2Var.p()) {
                        int q = hr2Var.q();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = hr2Var.b;
                        obj2.getClass();
                        int[] iArr = hr2Var.c;
                        iArr.getClass();
                        Object[] objArr = hr2Var.d;
                        objArr.getClass();
                        Object[] objArr2 = hr2Var.e;
                        objArr2.getClass();
                        int a = n3i.a(key, value, q, obj2, iArr, objArr, objArr2);
                        if (a != -1) {
                            hr2Var.o(a, q);
                            hr2Var.h--;
                            hr2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map m2 = hr2Var.m();
                if (m2 != null) {
                    return m2.keySet().remove(obj);
                }
                if (hr2Var.v(obj) != hr2.x) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int size() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                return hr2Var.size();
            default:
                return hr2Var.size();
        }
    }
}
