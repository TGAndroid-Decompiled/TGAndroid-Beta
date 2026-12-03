package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class rz9 {
    public static final Class a;
    public static final sfc b;
    public static final sfc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        x19 x19Var = x19.c;
        sfc sfcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            x19 x19Var2 = x19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                sfcVar = (sfc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = sfcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zu5) {
            zu5 zu5Var = (zu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (om2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (om2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zu5) {
            zu5 zu5Var = (zu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vl6) {
            vl6 vl6Var = (vl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof zu5) {
                wt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += om2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof vl6) {
                wt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += om2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zu5) {
            zu5 zu5Var = (zu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vl6) {
            vl6 vl6Var = (vl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(sfc sfcVar, Object obj, Object obj2) {
        sfcVar.getClass();
        rx4 rx4Var = (rx4) obj;
        rfc rfcVar = rx4Var.unknownFields;
        rfc rfcVar2 = ((rx4) obj2).unknownFields;
        rfc rfcVar3 = rfc.f;
        if (!rfcVar3.equals(rfcVar2)) {
            if (rfcVar3.equals(rfcVar)) {
                int i = rfcVar.a + rfcVar2.a;
                int[] copyOf = Arrays.copyOf(rfcVar.b, i);
                System.arraycopy(rfcVar2.b, 0, copyOf, rfcVar.a, rfcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rfcVar.c, i);
                System.arraycopy(rfcVar2.c, 0, copyOf2, rfcVar.a, rfcVar2.a);
                rfcVar = new rfc(i, copyOf, copyOf2, true);
            } else {
                rfcVar.getClass();
                if (!rfcVar2.equals(rfcVar3)) {
                    if (rfcVar.e) {
                        int i2 = rfcVar.a + rfcVar2.a;
                        rfcVar.a(i2);
                        System.arraycopy(rfcVar2.b, 0, rfcVar.b, rfcVar.a, rfcVar2.a);
                        System.arraycopy(rfcVar2.c, 0, rfcVar.c, rfcVar.a, rfcVar2.a);
                        rfcVar.a = i2;
                    } else {
                        g7d.b();
                        return;
                    }
                }
            }
        }
        rx4Var.unknownFields = rfcVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof dn0)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void n(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof pr3)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void o(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void p(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void q(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof vl6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void r(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof ln4)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void s(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void t(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof vl6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Long) list.get(i4)).longValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void u(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void v(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof vl6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void w(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += om2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        om2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    om2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void x(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof vl6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += om2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        om2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    om2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void y(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof zu5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.h(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void z(int i, List list, uu2 uu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) uu2Var.a;
            if (!(list instanceof vl6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Long) list.get(i4)).longValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static Object j(Object obj, int i, iv5 iv5Var, Object obj2, sfc sfcVar) {
        return obj2;
    }
}
