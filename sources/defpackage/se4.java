package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class se4 {
    public static final int c = 0;
    public final dxa a = dxa.g();
    public boolean b;

    static {
        new se4(0);
    }

    public se4(int i) {
        a();
        a();
    }

    public static void b(jn2 jn2Var, aed aedVar, int i, Object obj) {
        if (aedVar == aed.d) {
            jn2Var.A(i, 3);
            ((p3) obj).b(jn2Var);
            jn2Var.A(i, 4);
            return;
        }
        jn2Var.A(i, aedVar.b);
        switch (aedVar.ordinal()) {
            case 0:
                jn2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                jn2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                jn2Var.E(((Long) obj).longValue());
                return;
            case 3:
                jn2Var.E(((Long) obj).longValue());
                return;
            case 4:
                jn2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                jn2Var.t(((Long) obj).longValue());
                return;
            case 6:
                jn2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                jn2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof z61) {
                    jn2Var.p((z61) obj);
                    return;
                } else {
                    jn2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(jn2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                jn2Var.C(((zy4) p3Var).a(null));
                p3Var.b(jn2Var);
                return;
            case 11:
                if (obj instanceof z61) {
                    jn2Var.p((z61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                jn2Var.C(length);
                jn2Var.m(bArr, 0, length);
                return;
            case 12:
                jn2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                jn2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                jn2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                jn2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                jn2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                jn2Var.E((longValue << 1) ^ (longValue >> 63));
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
        dxa dxaVar = this.a;
        int size = dxaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = dxaVar.d(i);
            if (d.getValue() instanceof zy4) {
                zy4 zy4Var = (zy4) d.getValue();
                zy4Var.getClass();
                t59 t59Var = t59.c;
                t59Var.getClass();
                t59Var.a(zy4Var.getClass()).c(zy4Var);
                zy4Var.h();
            }
        }
        if (!dxaVar.c) {
            if (dxaVar.a.size() <= 0) {
                Iterator it = dxaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    nfc.e();
                    return;
                }
            } else {
                dxaVar.d(0).getKey().getClass();
                nfc.e();
                return;
            }
        }
        if (!dxaVar.c) {
            if (dxaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(dxaVar.b);
            }
            dxaVar.b = unmodifiableMap;
            if (dxaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(dxaVar.e);
            }
            dxaVar.e = unmodifiableMap2;
            dxaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        se4 se4Var = new se4();
        dxa dxaVar = this.a;
        if (dxaVar.a.size() <= 0) {
            Iterator it = dxaVar.e().iterator();
            if (!it.hasNext()) {
                return se4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                nfc.e();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = dxaVar.d(0);
        if (d.getKey() != null) {
            nfc.e();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se4)) {
            return false;
        }
        return this.a.equals(((se4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public se4() {
    }
}
