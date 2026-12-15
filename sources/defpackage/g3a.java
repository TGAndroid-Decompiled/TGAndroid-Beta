package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class g3a {
    public static final Class a;
    public static final bkc b;
    public static final bkc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        u59 u59Var = u59.c;
        bkc bkcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            u59 u59Var2 = u59.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                bkcVar = (bkc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = bkcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof px5) {
            px5 px5Var = (px5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jn2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jn2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jn2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof px5) {
            px5 px5Var = (px5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jn2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qo6) {
            qo6 qo6Var = (qo6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jn2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof px5) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += jn2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof qo6) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += jn2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof px5) {
            px5 px5Var = (px5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jn2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qo6) {
            qo6 qo6Var = (qo6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jn2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(bkc bkcVar, Object obj, Object obj2) {
        bkcVar.getClass();
        az4 az4Var = (az4) obj;
        akc akcVar = az4Var.unknownFields;
        akc akcVar2 = ((az4) obj2).unknownFields;
        akc akcVar3 = akc.f;
        if (!akcVar3.equals(akcVar2)) {
            if (akcVar3.equals(akcVar)) {
                int i = akcVar.a + akcVar2.a;
                int[] copyOf = Arrays.copyOf(akcVar.b, i);
                System.arraycopy(akcVar2.b, 0, copyOf, akcVar.a, akcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(akcVar.c, i);
                System.arraycopy(akcVar2.c, 0, copyOf2, akcVar.a, akcVar2.a);
                akcVar = new akc(i, copyOf, copyOf2, true);
            } else {
                akcVar.getClass();
                if (!akcVar2.equals(akcVar3)) {
                    if (akcVar.e) {
                        int i2 = akcVar.a + akcVar2.a;
                        akcVar.a(i2);
                        System.arraycopy(akcVar2.b, 0, akcVar.b, akcVar.a, akcVar2.a);
                        System.arraycopy(akcVar2.c, 0, akcVar.c, akcVar.a, akcVar2.a);
                        akcVar.a = i2;
                    } else {
                        zad.b();
                        return;
                    }
                }
            }
        }
        az4Var.unknownFields = akcVar;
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

    public static void m(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof pn0)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void n(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof os3)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void o(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jn2.i(((Integer) list.get(i4)).intValue());
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void p(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void q(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof qo6)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void r(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof so4)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void s(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jn2.i(((Integer) list.get(i4)).intValue());
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void t(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof qo6)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jn2.i(((Long) list.get(i4)).longValue());
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void u(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void v(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof qo6)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void w(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += jn2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        jn2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    jn2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void x(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof qo6)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += jn2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        jn2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    jn2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void y(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof px5)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jn2.h(((Integer) list.get(i4)).intValue());
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void z(int i, List list, yi9 yi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) yi9Var.a;
            if (!(list instanceof qo6)) {
                int i2 = 0;
                if (z) {
                    jn2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jn2.i(((Long) list.get(i4)).longValue());
                    }
                    jn2Var.C(i3);
                    while (i2 < list.size()) {
                        jn2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jn2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static Object j(Object obj, int i, yx5 yx5Var, Object obj2, bkc bkcVar) {
        return obj2;
    }
}
