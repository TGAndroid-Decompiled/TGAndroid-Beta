package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class mca {
    public static final Class a;
    public static final bvc b;
    public static final bvc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ge9 ge9Var = ge9.c;
        bvc bvcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            ge9 ge9Var2 = ge9.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                bvcVar = (bvc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = bvcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof b46) {
            b46 b46Var = (b46) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += op2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (op2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (op2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof b46) {
            b46 b46Var = (b46) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += op2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof iv6) {
            iv6 iv6Var = (iv6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += op2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof b46) {
                ax2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += op2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof iv6) {
                ax2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += op2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof b46) {
            b46 b46Var = (b46) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += op2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof iv6) {
            iv6 iv6Var = (iv6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += op2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(bvc bvcVar, Object obj, Object obj2) {
        bvcVar.getClass();
        h45 h45Var = (h45) obj;
        avc avcVar = h45Var.unknownFields;
        avc avcVar2 = ((h45) obj2).unknownFields;
        avc avcVar3 = avc.f;
        if (!avcVar3.equals(avcVar2)) {
            if (avcVar3.equals(avcVar)) {
                int i = avcVar.a + avcVar2.a;
                int[] copyOf = Arrays.copyOf(avcVar.b, i);
                System.arraycopy(avcVar2.b, 0, copyOf, avcVar.a, avcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(avcVar.c, i);
                System.arraycopy(avcVar2.c, 0, copyOf2, avcVar.a, avcVar2.a);
                avcVar = new avc(i, copyOf, copyOf2, true);
            } else {
                avcVar.getClass();
                if (!avcVar2.equals(avcVar3)) {
                    if (avcVar.e) {
                        int i2 = avcVar.a + avcVar2.a;
                        avcVar.a(i2);
                        System.arraycopy(avcVar2.b, 0, avcVar.b, avcVar.a, avcVar2.a);
                        System.arraycopy(avcVar2.c, 0, avcVar.c, avcVar.a, avcVar2.a);
                        avcVar.a = i2;
                    } else {
                        uod.b();
                        return;
                    }
                }
            }
        }
        h45Var.unknownFields = avcVar;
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

    public static void m(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof gp0)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void n(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof lw3)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void o(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += op2.i(((Integer) list.get(i4)).intValue());
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void p(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void q(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof iv6)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void r(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof qt4)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void s(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += op2.i(((Integer) list.get(i4)).intValue());
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void t(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof iv6)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += op2.i(((Long) list.get(i4)).longValue());
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void u(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void v(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof iv6)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void w(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += op2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        op2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    op2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void x(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof iv6)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += op2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        op2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    op2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void y(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof b46)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += op2.h(((Integer) list.get(i4)).intValue());
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static void z(int i, List list, fxd fxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            op2 op2Var = (op2) fxdVar.b;
            if (!(list instanceof iv6)) {
                int i2 = 0;
                if (z) {
                    op2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += op2.i(((Long) list.get(i4)).longValue());
                    }
                    op2Var.C(i3);
                    while (i2 < list.size()) {
                        op2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    op2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            w5c.o();
        }
    }

    public static Object j(Object obj, int i, k46 k46Var, Object obj2, bvc bvcVar) {
        return obj2;
    }
}
