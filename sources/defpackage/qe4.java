package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class qe4 {
    public static final int c = 0;
    public final axa a = axa.g();
    public boolean b;

    static {
        new qe4(0);
    }

    public qe4(int i) {
        a();
        a();
    }

    public static void b(jn2 jn2Var, rdd rddVar, int i, Object obj) {
        if (rddVar == rdd.d) {
            jn2Var.A(i, 3);
            ((p3) obj).b(jn2Var);
            jn2Var.A(i, 4);
            return;
        }
        jn2Var.A(i, rddVar.b);
        switch (rddVar.ordinal()) {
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
                jn2Var.C(((xy4) p3Var).a(null));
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
        axa axaVar = this.a;
        int size = axaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = axaVar.d(i);
            if (d.getValue() instanceof xy4) {
                xy4 xy4Var = (xy4) d.getValue();
                xy4Var.getClass();
                q59 q59Var = q59.c;
                q59Var.getClass();
                q59Var.a(xy4Var.getClass()).c(xy4Var);
                xy4Var.h();
            }
        }
        if (!axaVar.c) {
            if (axaVar.a.size() <= 0) {
                Iterator it = axaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    gfc.e();
                    return;
                }
            } else {
                axaVar.d(0).getKey().getClass();
                gfc.e();
                return;
            }
        }
        if (!axaVar.c) {
            if (axaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(axaVar.b);
            }
            axaVar.b = unmodifiableMap;
            if (axaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(axaVar.e);
            }
            axaVar.e = unmodifiableMap2;
            axaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        qe4 qe4Var = new qe4();
        axa axaVar = this.a;
        if (axaVar.a.size() <= 0) {
            Iterator it = axaVar.e().iterator();
            if (!it.hasNext()) {
                return qe4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                gfc.e();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = axaVar.d(0);
        if (d.getKey() != null) {
            gfc.e();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe4)) {
            return false;
        }
        return this.a.equals(((qe4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public qe4() {
    }
}
