package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class vd4 {
    public static final int c = 0;
    public final tua a = tua.g();
    public boolean b;

    static {
        new vd4(0);
    }

    public vd4(int i) {
        a();
        a();
    }

    public static void b(om2 om2Var, hbd hbdVar, int i, Object obj) {
        if (hbdVar == hbd.d) {
            om2Var.A(i, 3);
            ((p3) obj).b(om2Var);
            om2Var.A(i, 4);
            return;
        }
        om2Var.A(i, hbdVar.b);
        switch (hbdVar.ordinal()) {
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
                if (obj instanceof m61) {
                    om2Var.p((m61) obj);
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
                om2Var.C(((by4) p3Var).a(null));
                p3Var.b(om2Var);
                return;
            case 11:
                if (obj instanceof m61) {
                    om2Var.p((m61) obj);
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
        tua tuaVar = this.a;
        int size = tuaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = tuaVar.d(i);
            if (d.getValue() instanceof by4) {
                by4 by4Var = (by4) d.getValue();
                by4Var.getClass();
                f39 f39Var = f39.c;
                f39Var.getClass();
                f39Var.a(by4Var.getClass()).c(by4Var);
                by4Var.h();
            }
        }
        if (!tuaVar.c) {
            if (tuaVar.a.size() <= 0) {
                Iterator it = tuaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    ucc.d();
                    return;
                }
            } else {
                tuaVar.d(0).getKey().getClass();
                ucc.d();
                return;
            }
        }
        if (!tuaVar.c) {
            if (tuaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(tuaVar.b);
            }
            tuaVar.b = unmodifiableMap;
            if (tuaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(tuaVar.e);
            }
            tuaVar.e = unmodifiableMap2;
            tuaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        vd4 vd4Var = new vd4();
        tua tuaVar = this.a;
        if (tuaVar.a.size() <= 0) {
            Iterator it = tuaVar.e().iterator();
            if (!it.hasNext()) {
                return vd4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                ucc.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = tuaVar.d(0);
        if (d.getKey() != null) {
            ucc.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd4)) {
            return false;
        }
        return this.a.equals(((vd4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public vd4() {
    }
}
