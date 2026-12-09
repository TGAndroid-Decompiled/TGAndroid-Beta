package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class f2a {
    public static final Class a;
    public static final jic b;
    public static final jic c;

    static {
        Class<?> cls;
        Class<?> cls2;
        z49 z49Var = z49.c;
        jic jicVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            z49 z49Var2 = z49.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                jicVar = (jic) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = jicVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sw5) {
            sw5 sw5Var = (sw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sw5) {
            sw5 sw5Var = (sw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sn6) {
            sn6 sn6Var = (sn6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof sw5) {
                lu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += xm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof sn6) {
                lu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += xm2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof sw5) {
            sw5 sw5Var = (sw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sn6) {
            sn6 sn6Var = (sn6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(jic jicVar, Object obj, Object obj2) {
        jicVar.getClass();
        ly4 ly4Var = (ly4) obj;
        iic iicVar = ly4Var.unknownFields;
        iic iicVar2 = ((ly4) obj2).unknownFields;
        iic iicVar3 = iic.f;
        if (!iicVar3.equals(iicVar2)) {
            if (iicVar3.equals(iicVar)) {
                int i = iicVar.a + iicVar2.a;
                int[] copyOf = Arrays.copyOf(iicVar.b, i);
                System.arraycopy(iicVar2.b, 0, copyOf, iicVar.a, iicVar2.a);
                Object[] copyOf2 = Arrays.copyOf(iicVar.c, i);
                System.arraycopy(iicVar2.c, 0, copyOf2, iicVar.a, iicVar2.a);
                iicVar = new iic(i, copyOf, copyOf2, true);
            } else {
                iicVar.getClass();
                if (!iicVar2.equals(iicVar3)) {
                    if (iicVar.e) {
                        int i2 = iicVar.a + iicVar2.a;
                        iicVar.a(i2);
                        System.arraycopy(iicVar2.b, 0, iicVar.b, iicVar.a, iicVar2.a);
                        System.arraycopy(iicVar2.c, 0, iicVar.c, iicVar.a, iicVar2.a);
                        iicVar.a = i2;
                    } else {
                        c9d.b();
                        return;
                    }
                }
            }
        }
        ly4Var.unknownFields = iicVar;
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

    public static void m(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof on0)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void n(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof zr3)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void o(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void p(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void q(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void r(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof co4)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void s(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void t(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Long) list.get(i4)).longValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void u(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void v(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void w(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += xm2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        xm2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    xm2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void x(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += xm2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        xm2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    xm2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void y(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.h(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void z(int i, List list, xu9 xu9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) xu9Var.b;
            if (!(list instanceof sn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Long) list.get(i4)).longValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static Object j(Object obj, int i, bx5 bx5Var, Object obj2, jic jicVar) {
        return obj2;
    }
}
