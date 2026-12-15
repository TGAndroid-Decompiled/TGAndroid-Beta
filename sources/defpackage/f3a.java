package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class f3a {
    public static final Class a;
    public static final zjc b;
    public static final zjc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        t59 t59Var = t59.c;
        zjc zjcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            t59 t59Var2 = t59.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                zjcVar = (zjc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = zjcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ox5) {
            ox5 ox5Var = (ox5) list;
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
        if (list instanceof ox5) {
            ox5 ox5Var = (ox5) list;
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
        if (list instanceof po6) {
            po6 po6Var = (po6) list;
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
            if (list instanceof ox5) {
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
            if (list instanceof po6) {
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
        if (list instanceof ox5) {
            ox5 ox5Var = (ox5) list;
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
        if (list instanceof po6) {
            po6 po6Var = (po6) list;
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

    public static void k(zjc zjcVar, Object obj, Object obj2) {
        zjcVar.getClass();
        zy4 zy4Var = (zy4) obj;
        yjc yjcVar = zy4Var.unknownFields;
        yjc yjcVar2 = ((zy4) obj2).unknownFields;
        yjc yjcVar3 = yjc.f;
        if (!yjcVar3.equals(yjcVar2)) {
            if (yjcVar3.equals(yjcVar)) {
                int i = yjcVar.a + yjcVar2.a;
                int[] copyOf = Arrays.copyOf(yjcVar.b, i);
                System.arraycopy(yjcVar2.b, 0, copyOf, yjcVar.a, yjcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(yjcVar.c, i);
                System.arraycopy(yjcVar2.c, 0, copyOf2, yjcVar.a, yjcVar2.a);
                yjcVar = new yjc(i, copyOf, copyOf2, true);
            } else {
                yjcVar.getClass();
                if (!yjcVar2.equals(yjcVar3)) {
                    if (yjcVar.e) {
                        int i2 = yjcVar.a + yjcVar2.a;
                        yjcVar.a(i2);
                        System.arraycopy(yjcVar2.b, 0, yjcVar.b, yjcVar.a, yjcVar2.a);
                        System.arraycopy(yjcVar2.c, 0, yjcVar.c, yjcVar.a, yjcVar2.a);
                        yjcVar.a = i2;
                    } else {
                        xad.b();
                        return;
                    }
                }
            }
        }
        zy4Var.unknownFields = yjcVar;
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

    public static void m(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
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
            nfc.e();
        }
    }

    public static void n(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ns3)) {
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
            nfc.e();
        }
    }

    public static void o(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void p(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void q(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof po6)) {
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
            nfc.e();
        }
    }

    public static void r(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ro4)) {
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
            nfc.e();
        }
    }

    public static void s(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void t(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof po6)) {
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
            nfc.e();
        }
    }

    public static void u(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void v(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof po6)) {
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
            nfc.e();
        }
    }

    public static void w(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void x(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof po6)) {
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
            nfc.e();
        }
    }

    public static void y(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof ox5)) {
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
            nfc.e();
        }
    }

    public static void z(int i, List list, xi9 xi9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jn2 jn2Var = (jn2) xi9Var.a;
            if (!(list instanceof po6)) {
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
            nfc.e();
        }
    }

    public static Object j(Object obj, int i, xx5 xx5Var, Object obj2, zjc zjcVar) {
        return obj2;
    }
}
