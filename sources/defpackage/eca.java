package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class eca {
    public static final Class a;
    public static final fee b;
    public static final fee c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ce9 ce9Var = ce9.c;
        fee feeVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            ce9 ce9Var2 = ce9.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                feeVar = (fee) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = feeVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t36) {
            t36 t36Var = (t36) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gp2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gp2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof t36) {
            t36 t36Var = (t36) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gp2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bv6) {
            bv6 bv6Var = (bv6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof t36) {
                sw2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += gp2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof bv6) {
                sw2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += gp2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof t36) {
            t36 t36Var = (t36) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gp2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bv6) {
            bv6 bv6Var = (bv6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gp2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(fee feeVar, Object obj, Object obj2) {
        feeVar.getClass();
        c45 c45Var = (c45) obj;
        eee eeeVar = c45Var.unknownFields;
        eee eeeVar2 = ((c45) obj2).unknownFields;
        eee eeeVar3 = eee.f;
        if (!eeeVar3.equals(eeeVar2)) {
            if (eeeVar3.equals(eeeVar)) {
                int i = eeeVar.a + eeeVar2.a;
                int[] copyOf = Arrays.copyOf(eeeVar.b, i);
                System.arraycopy(eeeVar2.b, 0, copyOf, eeeVar.a, eeeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(eeeVar.c, i);
                System.arraycopy(eeeVar2.c, 0, copyOf2, eeeVar.a, eeeVar2.a);
                eeeVar = new eee(i, copyOf, copyOf2, true);
            } else {
                eeeVar.getClass();
                if (!eeeVar2.equals(eeeVar3)) {
                    if (eeeVar.e) {
                        int i2 = eeeVar.a + eeeVar2.a;
                        eeeVar.a(i2);
                        System.arraycopy(eeeVar2.b, 0, eeeVar.b, eeeVar.a, eeeVar2.a);
                        System.arraycopy(eeeVar2.c, 0, eeeVar.c, eeeVar.a, eeeVar2.a);
                        eeeVar.a = i2;
                    } else {
                        yaf.a();
                        return;
                    }
                }
            }
        }
        c45Var.unknownFields = eeeVar;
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

    public static void m(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof cp0)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void n(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof fw3)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void o(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gp2.i(((Integer) list.get(i4)).intValue());
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void p(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void q(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof bv6)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void r(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof jt4)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void s(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gp2.i(((Integer) list.get(i4)).intValue());
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void t(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof bv6)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gp2.i(((Long) list.get(i4)).longValue());
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void u(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void v(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof bv6)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void w(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += gp2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        gp2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    gp2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void x(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof bv6)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += gp2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        gp2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    gp2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void y(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof t36)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gp2.h(((Integer) list.get(i4)).intValue());
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void z(int i, List list, g4a g4aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gp2 gp2Var = (gp2) g4aVar.b;
            if (!(list instanceof bv6)) {
                int i2 = 0;
                if (z) {
                    gp2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gp2.i(((Long) list.get(i4)).longValue());
                    }
                    gp2Var.C(i3);
                    while (i2 < list.size()) {
                        gp2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gp2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static Object j(Object obj, int i, c46 c46Var, Object obj2, fee feeVar) {
        return obj2;
    }
}
