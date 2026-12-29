package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class h4a {
    public static final Class a;
    public static final o8f b;
    public static final o8f c;

    static {
        Class<?> cls;
        Class<?> cls2;
        x69 x69Var = x69.c;
        o8f o8fVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            x69 x69Var2 = x69.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                o8fVar = (o8f) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = o8fVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gy5) {
            gy5 gy5Var = (gy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (sm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (sm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof gy5) {
            gy5 gy5Var = (gy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof op6) {
            op6 op6Var = (op6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof gy5) {
                eu2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += sm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof op6) {
                eu2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += sm2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof gy5) {
            gy5 gy5Var = (gy5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof op6) {
            op6 op6Var = (op6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += sm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(o8f o8fVar, Object obj, Object obj2) {
        o8fVar.getClass();
        c05 c05Var = (c05) obj;
        n8f n8fVar = c05Var.unknownFields;
        n8f n8fVar2 = ((c05) obj2).unknownFields;
        n8f n8fVar3 = n8f.f;
        if (!n8fVar3.equals(n8fVar2)) {
            if (n8fVar3.equals(n8fVar)) {
                int i = n8fVar.a + n8fVar2.a;
                int[] copyOf = Arrays.copyOf(n8fVar.b, i);
                System.arraycopy(n8fVar2.b, 0, copyOf, n8fVar.a, n8fVar2.a);
                Object[] copyOf2 = Arrays.copyOf(n8fVar.c, i);
                System.arraycopy(n8fVar2.c, 0, copyOf2, n8fVar.a, n8fVar2.a);
                n8fVar = new n8f(i, copyOf, copyOf2, true);
            } else {
                n8fVar.getClass();
                if (!n8fVar2.equals(n8fVar3)) {
                    if (n8fVar.e) {
                        int i2 = n8fVar.a + n8fVar2.a;
                        n8fVar.a(i2);
                        System.arraycopy(n8fVar2.b, 0, n8fVar.b, n8fVar.a, n8fVar2.a);
                        System.arraycopy(n8fVar2.c, 0, n8fVar.c, n8fVar.a, n8fVar2.a);
                        n8fVar.a = i2;
                    } else {
                        i3g.b();
                        return;
                    }
                }
            }
        }
        c05Var.unknownFields = n8fVar;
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

    public static void m(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof go0)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void n(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof et3)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void o(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += sm2.i(((Integer) list.get(i4)).intValue());
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void p(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void q(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof op6)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void r(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof mp4)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void s(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += sm2.i(((Integer) list.get(i4)).intValue());
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void t(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof op6)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += sm2.i(((Long) list.get(i4)).longValue());
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void u(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void v(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof op6)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void w(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += sm2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        sm2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    sm2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void x(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof op6)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += sm2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        sm2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    sm2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void y(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof gy5)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += sm2.h(((Integer) list.get(i4)).intValue());
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void z(int i, List list, oag oagVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            sm2 sm2Var = (sm2) oagVar.a;
            if (!(list instanceof op6)) {
                int i2 = 0;
                if (z) {
                    sm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += sm2.i(((Long) list.get(i4)).longValue());
                    }
                    sm2Var.C(i3);
                    while (i2 < list.size()) {
                        sm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    sm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static Object j(Object obj, int i, py5 py5Var, Object obj2, o8f o8fVar) {
        return obj2;
    }
}
