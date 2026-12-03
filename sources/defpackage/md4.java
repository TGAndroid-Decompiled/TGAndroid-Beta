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

    public static void b(pm2 pm2Var, s9d s9dVar, int i, Object obj) {
        if (s9dVar == s9d.d) {
            pm2Var.A(i, 3);
            ((p3) obj).b(pm2Var);
            pm2Var.A(i, 4);
            return;
        }
        pm2Var.A(i, s9dVar.b);
        switch (s9dVar.ordinal()) {
            case 0:
                pm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                pm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                pm2Var.E(((Long) obj).longValue());
                return;
            case 3:
                pm2Var.E(((Long) obj).longValue());
                return;
            case 4:
                pm2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                pm2Var.t(((Long) obj).longValue());
                return;
            case 6:
                pm2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                pm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof m61) {
                    pm2Var.p((m61) obj);
                    return;
                } else {
                    pm2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(pm2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                pm2Var.C(((tx4) p3Var).a(null));
                p3Var.b(pm2Var);
                return;
            case 11:
                if (obj instanceof m61) {
                    pm2Var.p((m61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                pm2Var.C(length);
                pm2Var.m(bArr, 0, length);
                return;
            case 12:
                pm2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                pm2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                pm2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                pm2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                pm2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                pm2Var.E((longValue << 1) ^ (longValue >> 63));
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
            if (d.getValue() instanceof tx4) {
                tx4 tx4Var = (tx4) d.getValue();
                tx4Var.getClass();
                y19 y19Var = y19.c;
                y19Var.getClass();
                y19Var.a(tx4Var.getClass()).c(tx4Var);
                tx4Var.h();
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
