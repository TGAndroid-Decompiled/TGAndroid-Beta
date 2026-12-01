package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class cz9 {
    public static final Class a;
    public static final yec b;
    public static final yec c;

    static {
        Class<?> cls;
        Class<?> cls2;
        h19 h19Var = h19.c;
        yec yecVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            h19 h19Var2 = h19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                yecVar = (yec) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = yecVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (am2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (am2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bl6) {
            bl6 bl6Var = (bl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fu5) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += am2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof bl6) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += am2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bl6) {
            bl6 bl6Var = (bl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(yec yecVar, Object obj, Object obj2) {
        yecVar.getClass();
        xw4 xw4Var = (xw4) obj;
        xec xecVar = xw4Var.unknownFields;
        xec xecVar2 = ((xw4) obj2).unknownFields;
        xec xecVar3 = xec.f;
        if (!xecVar3.equals(xecVar2)) {
            if (xecVar3.equals(xecVar)) {
                int i = xecVar.a + xecVar2.a;
                int[] copyOf = Arrays.copyOf(xecVar.b, i);
                System.arraycopy(xecVar2.b, 0, copyOf, xecVar.a, xecVar2.a);
                Object[] copyOf2 = Arrays.copyOf(xecVar.c, i);
                System.arraycopy(xecVar2.c, 0, copyOf2, xecVar.a, xecVar2.a);
                xecVar = new xec(i, copyOf, copyOf2, true);
            } else {
                xecVar.getClass();
                if (!xecVar2.equals(xecVar3)) {
                    if (xecVar.e) {
                        int i2 = xecVar.a + xecVar2.a;
                        xecVar.a(i2);
                        System.arraycopy(xecVar2.b, 0, xecVar.b, xecVar.a, xecVar2.a);
                        System.arraycopy(xecVar2.c, 0, xecVar.c, xecVar.a, xecVar2.a);
                        xecVar.a = i2;
                    } else {
                        u5d.b();
                        return;
                    }
                }
            }
        }
        xw4Var.unknownFields = xecVar;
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

    public static void m(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof rm0)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void n(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof vq3)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void o(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void p(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void q(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void r(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof sm4)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void s(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void t(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Long) list.get(i4)).longValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void u(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void v(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void w(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += am2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        am2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    am2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void x(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += am2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        am2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    am2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void y(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.h(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static void z(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Long) list.get(i4)).longValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nic.d();
        }
    }

    public static Object j(Object obj, int i, ou5 ou5Var, Object obj2, yec yecVar) {
        return obj2;
    }
}
