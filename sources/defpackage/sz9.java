package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class sz9 {
    public static final Class a;
    public static final tfc b;
    public static final tfc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        y19 y19Var = y19.c;
        tfc tfcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            y19 y19Var2 = y19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                tfcVar = (tfc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = tfcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bv5) {
            bv5 bv5Var = (bv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += pm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bv5) {
            bv5 bv5Var = (bv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += pm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xl6) {
            xl6 xl6Var = (xl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += pm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof bv5) {
                zt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += pm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof xl6) {
                zt2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += pm2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof bv5) {
            bv5 bv5Var = (bv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += pm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xl6) {
            xl6 xl6Var = (xl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += pm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(tfc tfcVar, Object obj, Object obj2) {
        tfcVar.getClass();
        tx4 tx4Var = (tx4) obj;
        sfc sfcVar = tx4Var.unknownFields;
        sfc sfcVar2 = ((tx4) obj2).unknownFields;
        sfc sfcVar3 = sfc.f;
        if (!sfcVar3.equals(sfcVar2)) {
            if (sfcVar3.equals(sfcVar)) {
                int i = sfcVar.a + sfcVar2.a;
                int[] copyOf = Arrays.copyOf(sfcVar.b, i);
                System.arraycopy(sfcVar2.b, 0, copyOf, sfcVar.a, sfcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(sfcVar.c, i);
                System.arraycopy(sfcVar2.c, 0, copyOf2, sfcVar.a, sfcVar2.a);
                sfcVar = new sfc(i, copyOf, copyOf2, true);
            } else {
                sfcVar.getClass();
                if (!sfcVar2.equals(sfcVar3)) {
                    if (sfcVar.e) {
                        int i2 = sfcVar.a + sfcVar2.a;
                        sfcVar.a(i2);
                        System.arraycopy(sfcVar2.b, 0, sfcVar.b, sfcVar.a, sfcVar2.a);
                        System.arraycopy(sfcVar2.c, 0, sfcVar.c, sfcVar.a, sfcVar2.a);
                        sfcVar.a = i2;
                    } else {
                        h7d.b();
                        return;
                    }
                }
            }
        }
        tx4Var.unknownFields = sfcVar;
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

    public static void m(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof en0)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void n(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof qr3)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void o(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += pm2.i(((Integer) list.get(i4)).intValue());
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void p(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void q(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void r(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof nn4)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void s(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += pm2.i(((Integer) list.get(i4)).intValue());
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void t(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += pm2.i(((Long) list.get(i4)).longValue());
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void u(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void v(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void w(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += pm2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        pm2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    pm2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void x(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += pm2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        pm2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    pm2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void y(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof bv5)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += pm2.h(((Integer) list.get(i4)).intValue());
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void z(int i, List list, vu2 vu2Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            pm2 pm2Var = (pm2) vu2Var.a;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    pm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += pm2.i(((Long) list.get(i4)).longValue());
                    }
                    pm2Var.C(i3);
                    while (i2 < list.size()) {
                        pm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    pm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static Object j(Object obj, int i, kv5 kv5Var, Object obj2, tfc tfcVar) {
        return obj2;
    }
}
