package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class qc4 {
    public static final int c = 0;
    public final osa a = osa.g();
    public boolean b;

    static {
        new qc4(0);
    }

    public qc4(int i) {
        a();
        a();
    }

    public static void b(am2 am2Var, u8d u8dVar, int i, Object obj) {
        if (u8dVar == u8d.d) {
            am2Var.A(i, 3);
            ((p3) obj).b(am2Var);
            am2Var.A(i, 4);
            return;
        }
        am2Var.A(i, u8dVar.b);
        switch (u8dVar.ordinal()) {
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
                am2Var.C(((xw4) p3Var).a(null));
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
        osa osaVar = this.a;
        int size = osaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = osaVar.d(i);
            if (d.getValue() instanceof xw4) {
                xw4 xw4Var = (xw4) d.getValue();
                xw4Var.getClass();
                h19 h19Var = h19.c;
                h19Var.getClass();
                h19Var.a(xw4Var.getClass()).c(xw4Var);
                xw4Var.h();
            }
        }
        if (!osaVar.c) {
            if (osaVar.a.size() <= 0) {
                Iterator it = osaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    nic.d();
                    return;
                }
            } else {
                osaVar.d(0).getKey().getClass();
                nic.d();
                return;
            }
        }
        if (!osaVar.c) {
            if (osaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(osaVar.b);
            }
            osaVar.b = unmodifiableMap;
            if (osaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(osaVar.e);
            }
            osaVar.e = unmodifiableMap2;
            osaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        qc4 qc4Var = new qc4();
        osa osaVar = this.a;
        if (osaVar.a.size() <= 0) {
            Iterator it = osaVar.e().iterator();
            if (!it.hasNext()) {
                return qc4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                nic.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = osaVar.d(0);
        if (d.getKey() != null) {
            nic.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc4)) {
            return false;
        }
        return this.a.equals(((qc4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public qc4() {
    }
}
