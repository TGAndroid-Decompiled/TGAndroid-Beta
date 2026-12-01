package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class rc4 {
    public static final int c = 0;
    public final nsa a = nsa.g();
    public boolean b;

    static {
        new rc4(0);
    }

    public rc4(int i) {
        a();
        a();
    }

    public static void b(am2 am2Var, t8d t8dVar, int i, Object obj) {
        if (t8dVar == t8d.d) {
            am2Var.A(i, 3);
            ((p3) obj).b(am2Var);
            am2Var.A(i, 4);
            return;
        }
        am2Var.A(i, t8dVar.b);
        switch (t8dVar.ordinal()) {
            case 0:
                am2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                am2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                am2Var.E(((Long) obj).longValue());
                return;
            case 3:
                am2Var.E(((Long) obj).longValue());
                return;
            case 4:
                am2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                am2Var.t(((Long) obj).longValue());
                return;
            case 6:
                am2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                am2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof z51) {
                    am2Var.p((z51) obj);
                    return;
                } else {
                    am2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(am2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                am2Var.C(((yw4) p3Var).a(null));
                p3Var.b(am2Var);
                return;
            case 11:
                if (obj instanceof z51) {
                    am2Var.p((z51) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                am2Var.C(length);
                am2Var.m(bArr, 0, length);
                return;
            case 12:
                am2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                am2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                am2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                am2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                am2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                am2Var.E((longValue << 1) ^ (longValue >> 63));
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
        nsa nsaVar = this.a;
        int size = nsaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = nsaVar.d(i);
            if (d.getValue() instanceof yw4) {
                yw4 yw4Var = (yw4) d.getValue();
                yw4Var.getClass();
                g19 g19Var = g19.c;
                g19Var.getClass();
                g19Var.a(yw4Var.getClass()).c(yw4Var);
                yw4Var.h();
            }
        }
        if (!nsaVar.c) {
            if (nsaVar.a.size() <= 0) {
                Iterator it = nsaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    kic.d();
                    return;
                }
            } else {
                nsaVar.d(0).getKey().getClass();
                kic.d();
                return;
            }
        }
        if (!nsaVar.c) {
            if (nsaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(nsaVar.b);
            }
            nsaVar.b = unmodifiableMap;
            if (nsaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(nsaVar.e);
            }
            nsaVar.e = unmodifiableMap2;
            nsaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        rc4 rc4Var = new rc4();
        nsa nsaVar = this.a;
        if (nsaVar.a.size() <= 0) {
            Iterator it = nsaVar.e().iterator();
            if (!it.hasNext()) {
                return rc4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                kic.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = nsaVar.d(0);
        if (d.getKey() != null) {
            kic.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc4)) {
            return false;
        }
        return this.a.equals(((rc4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public rc4() {
    }
}
