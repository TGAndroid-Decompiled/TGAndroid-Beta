package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class te4 {
    public static final int c = 0;
    public final gxa a = gxa.g();
    public boolean b;

    static {
        new te4(0);
    }

    public te4(int i) {
        a();
        a();
    }

    public static void b(jn2 jn2Var, eed eedVar, int i, Object obj) {
        if (eedVar == eed.d) {
            jn2Var.A(i, 3);
            ((p3) obj).b(jn2Var);
            jn2Var.A(i, 4);
            return;
        }
        jn2Var.A(i, eedVar.b);
        switch (eedVar.ordinal()) {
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
                jn2Var.C(((cz4) p3Var).a(null));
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
        gxa gxaVar = this.a;
        int size = gxaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = gxaVar.d(i);
            if (d.getValue() instanceof cz4) {
                cz4 cz4Var = (cz4) d.getValue();
                cz4Var.getClass();
                w59 w59Var = w59.c;
                w59Var.getClass();
                w59Var.a(cz4Var.getClass()).c(cz4Var);
                cz4Var.h();
            }
        }
        if (!gxaVar.c) {
            if (gxaVar.a.size() <= 0) {
                Iterator it = gxaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    rfc.e();
                    return;
                }
            } else {
                gxaVar.d(0).getKey().getClass();
                rfc.e();
                return;
            }
        }
        if (!gxaVar.c) {
            if (gxaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(gxaVar.b);
            }
            gxaVar.b = unmodifiableMap;
            if (gxaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(gxaVar.e);
            }
            gxaVar.e = unmodifiableMap2;
            gxaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        te4 te4Var = new te4();
        gxa gxaVar = this.a;
        if (gxaVar.a.size() <= 0) {
            Iterator it = gxaVar.e().iterator();
            if (!it.hasNext()) {
                return te4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                rfc.e();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = gxaVar.d(0);
        if (d.getKey() != null) {
            rfc.e();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te4)) {
            return false;
        }
        return this.a.equals(((te4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public te4() {
    }
}
