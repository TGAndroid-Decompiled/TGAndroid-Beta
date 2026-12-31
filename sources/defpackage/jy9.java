package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class jy9 {
    public static final Class a;
    public static final sgf b;
    public static final sgf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        q19 q19Var = q19.c;
        sgf sgfVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            q19 q19Var2 = q19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                sgfVar = (sgf) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = sgfVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wu5) {
            wu5 wu5Var = (wu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fl2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (fl2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wu5) {
            wu5 wu5Var = (wu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.i(((Integer) list.get(i2)).intValue());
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
            i += fl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof wu5) {
                os2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += fl2.h((intValue << 1) ^ (intValue >> 31));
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
                os2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += fl2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof wu5) {
            wu5 wu5Var = (wu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fl2.h(((Integer) list.get(i2)).intValue());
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
            i += fl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(sgf sgfVar, Object obj, Object obj2) {
        sgfVar.getClass();
        mx4 mx4Var = (mx4) obj;
        rgf rgfVar = mx4Var.unknownFields;
        rgf rgfVar2 = ((mx4) obj2).unknownFields;
        rgf rgfVar3 = rgf.f;
        if (!rgfVar3.equals(rgfVar2)) {
            if (rgfVar3.equals(rgfVar)) {
                int i = rgfVar.a + rgfVar2.a;
                int[] copyOf = Arrays.copyOf(rgfVar.b, i);
                System.arraycopy(rgfVar2.b, 0, copyOf, rgfVar.a, rgfVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rgfVar.c, i);
                System.arraycopy(rgfVar2.c, 0, copyOf2, rgfVar.a, rgfVar2.a);
                rgfVar = new rgf(i, copyOf, copyOf2, true);
            } else {
                rgfVar.getClass();
                if (!rgfVar2.equals(rgfVar3)) {
                    if (rgfVar.e) {
                        int i2 = rgfVar.a + rgfVar2.a;
                        rgfVar.a(i2);
                        System.arraycopy(rgfVar2.b, 0, rgfVar.b, rgfVar.a, rgfVar2.a);
                        System.arraycopy(rgfVar2.c, 0, rgfVar.c, rgfVar.a, rgfVar2.a);
                        rgfVar.a = i2;
                    } else {
                        scg.a();
                        return;
                    }
                }
            }
        }
        mx4Var.unknownFields = rgfVar;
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

    public static void m(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof ao0)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void n(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof or3)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void o(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += fl2.i(((Integer) list.get(i4)).intValue());
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void p(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void q(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void r(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof an4)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void s(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += fl2.i(((Integer) list.get(i4)).intValue());
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void t(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += fl2.i(((Long) list.get(i4)).longValue());
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void u(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void v(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void w(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += fl2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        fl2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    fl2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void x(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += fl2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        fl2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    fl2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void y(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof wu5)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += fl2.h(((Integer) list.get(i4)).intValue());
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void z(int i, List list, tm6 tm6Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            fl2 fl2Var = (fl2) tm6Var.b;
            if (!(list instanceof xl6)) {
                int i2 = 0;
                if (z) {
                    fl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += fl2.i(((Long) list.get(i4)).longValue());
                    }
                    fl2Var.C(i3);
                    while (i2 < list.size()) {
                        fl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    fl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static Object j(Object obj, int i, fv5 fv5Var, Object obj2, sgf sgfVar) {
        return obj2;
    }
}
