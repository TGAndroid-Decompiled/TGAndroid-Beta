package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class m2a {
    public static final Class a;
    public static final w4f b;
    public static final w4f c;

    static {
        Class<?> cls;
        Class<?> cls2;
        f59 f59Var = f59.c;
        w4f w4fVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            f59 f59Var2 = f59.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                w4fVar = (w4f) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = w4fVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fy5) {
            fy5 fy5Var = (fy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (rm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (rm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fy5) {
            fy5 fy5Var = (fy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof to6) {
            to6 to6Var = (to6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fy5) {
                du2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += rm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof to6) {
                du2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += rm2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof fy5) {
            fy5 fy5Var = (fy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof to6) {
            to6 to6Var = (to6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += rm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(w4f w4fVar, Object obj, Object obj2) {
        w4fVar.getClass();
        b05 b05Var = (b05) obj;
        v4f v4fVar = b05Var.unknownFields;
        v4f v4fVar2 = ((b05) obj2).unknownFields;
        v4f v4fVar3 = v4f.f;
        if (!v4fVar3.equals(v4fVar2)) {
            if (v4fVar3.equals(v4fVar)) {
                int i = v4fVar.a + v4fVar2.a;
                int[] copyOf = Arrays.copyOf(v4fVar.b, i);
                System.arraycopy(v4fVar2.b, 0, copyOf, v4fVar.a, v4fVar2.a);
                Object[] copyOf2 = Arrays.copyOf(v4fVar.c, i);
                System.arraycopy(v4fVar2.c, 0, copyOf2, v4fVar.a, v4fVar2.a);
                v4fVar = new v4f(i, copyOf, copyOf2, true);
            } else {
                v4fVar.getClass();
                if (!v4fVar2.equals(v4fVar3)) {
                    if (v4fVar.e) {
                        int i2 = v4fVar.a + v4fVar2.a;
                        v4fVar.a(i2);
                        System.arraycopy(v4fVar2.b, 0, v4fVar.b, v4fVar.a, v4fVar2.a);
                        System.arraycopy(v4fVar2.c, 0, v4fVar.c, v4fVar.a, v4fVar2.a);
                        v4fVar.a = i2;
                    } else {
                        i1g.a();
                        return;
                    }
                }
            }
        }
        b05Var.unknownFields = v4fVar;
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

    public static void m(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof go0)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void n(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof dt3)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void o(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += rm2.i(((Integer) list.get(i4)).intValue());
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void p(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void q(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof to6)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void r(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof lp4)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void s(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += rm2.i(((Integer) list.get(i4)).intValue());
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void t(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof to6)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += rm2.i(((Long) list.get(i4)).longValue());
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void u(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void v(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof to6)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void w(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += rm2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        rm2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    rm2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void x(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof to6)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += rm2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        rm2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    rm2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void y(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof fy5)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += rm2.h(((Integer) list.get(i4)).intValue());
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static void z(int i, List list, u6g u6gVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            rm2 rm2Var = (rm2) u6gVar.a;
            if (!(list instanceof to6)) {
                int i2 = 0;
                if (z) {
                    rm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += rm2.i(((Long) list.get(i4)).longValue());
                    }
                    rm2Var.C(i3);
                    while (i2 < list.size()) {
                        rm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    rm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wte.g();
        }
    }

    public static Object j(Object obj, int i, oy5 oy5Var, Object obj2, w4f w4fVar) {
        return obj2;
    }
}
