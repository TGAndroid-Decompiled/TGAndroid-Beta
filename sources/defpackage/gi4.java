package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class gi4 {
    public static final int c = 0;
    public final c5b a = c5b.g();
    public boolean b;

    static {
        new gi4(0);
    }

    public gi4(int i) {
        a();
        a();
    }

    public static void b(mo2 mo2Var, pod podVar, int i, Object obj) {
        if (podVar == pod.d) {
            mo2Var.A(i, 3);
            ((p3) obj).b(mo2Var);
            mo2Var.A(i, 4);
            return;
        }
        mo2Var.A(i, podVar.b);
        switch (podVar.ordinal()) {
            case 0:
                mo2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                mo2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                mo2Var.E(((Long) obj).longValue());
                return;
            case 3:
                mo2Var.E(((Long) obj).longValue());
                return;
            case 4:
                mo2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                mo2Var.t(((Long) obj).longValue());
                return;
            case 6:
                mo2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                mo2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof q71) {
                    mo2Var.p((q71) obj);
                    return;
                } else {
                    mo2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(mo2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                mo2Var.C(((d35) p3Var).a(null));
                p3Var.b(mo2Var);
                return;
            case 11:
                if (obj instanceof q71) {
                    mo2Var.p((q71) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                mo2Var.C(length);
                mo2Var.m(bArr, 0, length);
                return;
            case 12:
                mo2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                mo2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                mo2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                mo2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                mo2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                mo2Var.E((longValue << 1) ^ (longValue >> 63));
                return;
            default:
                return;
        }
    }

    public final void a() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.b) {
            return;
        }
        c5b c5bVar = this.a;
        int size = c5bVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = c5bVar.d(i);
            if (d.getValue() instanceof d35) {
                d35 d35Var = (d35) d.getValue();
                d35Var.getClass();
                oc9 oc9Var = oc9.c;
                oc9Var.getClass();
                oc9Var.a(d35Var.getClass()).c(d35Var);
                d35Var.h();
            }
        }
        if (!c5bVar.c) {
            if (c5bVar.a.size() <= 0) {
                Iterator it = c5bVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    nhc.g();
                    return;
                }
            } else {
                c5bVar.d(0).getKey().getClass();
                nhc.g();
                return;
            }
        }
        if (!c5bVar.c) {
            if (c5bVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(c5bVar.b);
            }
            c5bVar.b = unmodifiableMap;
            if (c5bVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(c5bVar.e);
            }
            c5bVar.e = unmodifiableMap2;
            c5bVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        gi4 gi4Var = new gi4();
        c5b c5bVar = this.a;
        if (c5bVar.a.size() <= 0) {
            Iterator it = c5bVar.e().iterator();
            if (!it.hasNext()) {
                return gi4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                nhc.g();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = c5bVar.d(0);
        if (d.getKey() != null) {
            nhc.g();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi4)) {
            return false;
        }
        return this.a.equals(((gi4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public gi4() {
    }
}
