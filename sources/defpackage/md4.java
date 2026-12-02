package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class md4 {
    public static final int c = 0;
    public final hta a = hta.g();
    public boolean b;

    static {
        new md4(0);
    }

    public md4(int i) {
        a();
        a();
    }

    public static void b(om2 om2Var, t9d t9dVar, int i, Object obj) {
        if (t9dVar == t9d.d) {
            om2Var.A(i, 3);
            ((p3) obj).b(om2Var);
            om2Var.A(i, 4);
            return;
        }
        om2Var.A(i, t9dVar.b);
        switch (t9dVar.ordinal()) {
            case 0:
                om2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                om2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                om2Var.E(((Long) obj).longValue());
                return;
            case 3:
                om2Var.E(((Long) obj).longValue());
                return;
            case 4:
                om2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                om2Var.t(((Long) obj).longValue());
                return;
            case 6:
                om2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                om2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof l61) {
                    om2Var.p((l61) obj);
                    return;
                } else {
                    om2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(om2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                om2Var.C(((sx4) p3Var).a(null));
                p3Var.b(om2Var);
                return;
            case 11:
                if (obj instanceof l61) {
                    om2Var.p((l61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                om2Var.C(length);
                om2Var.m(bArr, 0, length);
                return;
            case 12:
                om2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                om2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                om2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                om2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                om2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                om2Var.E((longValue << 1) ^ (longValue >> 63));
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
        hta htaVar = this.a;
        int size = htaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = htaVar.d(i);
            if (d.getValue() instanceof sx4) {
                sx4 sx4Var = (sx4) d.getValue();
                sx4Var.getClass();
                y19 y19Var = y19.c;
                y19Var.getClass();
                y19Var.a(sx4Var.getClass()).c(sx4Var);
                sx4Var.h();
            }
        }
        if (!htaVar.c) {
            if (htaVar.a.size() <= 0) {
                Iterator it = htaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rkc.c();
                    return;
                }
            } else {
                htaVar.d(0).getKey().getClass();
                rkc.c();
                return;
            }
        }
        if (!htaVar.c) {
            if (htaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(htaVar.b);
            }
            htaVar.b = unmodifiableMap;
            if (htaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(htaVar.e);
            }
            htaVar.e = unmodifiableMap2;
            htaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        md4 md4Var = new md4();
        hta htaVar = this.a;
        if (htaVar.a.size() <= 0) {
            Iterator it = htaVar.e().iterator();
            if (!it.hasNext()) {
                return md4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                rkc.c();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = htaVar.d(0);
        if (d.getKey() != null) {
            rkc.c();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md4)) {
            return false;
        }
        return this.a.equals(((md4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public md4() {
    }
}
