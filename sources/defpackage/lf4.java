package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class lf4 {
    public static final int c = 0;
    public final qva a = qva.g();
    public boolean b;

    static {
        new lf4(0);
    }

    public lf4(int i) {
        a();
        a();
    }

    public static void b(rm2 rm2Var, t0g t0gVar, int i, Object obj) {
        if (t0gVar == t0g.d) {
            rm2Var.A(i, 3);
            ((p3) obj).b(rm2Var);
            rm2Var.A(i, 4);
            return;
        }
        rm2Var.A(i, t0gVar.b);
        switch (t0gVar.ordinal()) {
            case 0:
                rm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                rm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                rm2Var.E(((Long) obj).longValue());
                return;
            case 3:
                rm2Var.E(((Long) obj).longValue());
                return;
            case 4:
                rm2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                rm2Var.t(((Long) obj).longValue());
                return;
            case 6:
                rm2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                rm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof g71) {
                    rm2Var.p((g71) obj);
                    return;
                } else {
                    rm2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(rm2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                rm2Var.C(((b05) p3Var).a(null));
                p3Var.b(rm2Var);
                return;
            case 11:
                if (obj instanceof g71) {
                    rm2Var.p((g71) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                rm2Var.C(length);
                rm2Var.m(bArr, 0, length);
                return;
            case 12:
                rm2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                rm2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                rm2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                rm2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                rm2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                rm2Var.E((longValue << 1) ^ (longValue >> 63));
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
        qva qvaVar = this.a;
        int size = qvaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = qvaVar.d(i);
            if (d.getValue() instanceof b05) {
                b05 b05Var = (b05) d.getValue();
                b05Var.getClass();
                f59 f59Var = f59.c;
                f59Var.getClass();
                f59Var.a(b05Var.getClass()).c(b05Var);
                b05Var.h();
            }
        }
        if (!qvaVar.c) {
            if (qvaVar.a.size() <= 0) {
                Iterator it = qvaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    wte.g();
                    return;
                }
            } else {
                qvaVar.d(0).getKey().getClass();
                wte.g();
                return;
            }
        }
        if (!qvaVar.c) {
            if (qvaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(qvaVar.b);
            }
            qvaVar.b = unmodifiableMap;
            if (qvaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(qvaVar.e);
            }
            qvaVar.e = unmodifiableMap2;
            qvaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        lf4 lf4Var = new lf4();
        qva qvaVar = this.a;
        if (qvaVar.a.size() <= 0) {
            Iterator it = qvaVar.e().iterator();
            if (!it.hasNext()) {
                return lf4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                wte.g();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = qvaVar.d(0);
        if (d.getKey() != null) {
            wte.g();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf4)) {
            return false;
        }
        return this.a.equals(((lf4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public lf4() {
    }
}
