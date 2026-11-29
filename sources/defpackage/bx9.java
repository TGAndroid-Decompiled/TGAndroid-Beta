package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class bx9 {
    public static final Class a;
    public static final vcc b;
    public static final vcc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        dz8 dz8Var = dz8.c;
        vcc vccVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            dz8 dz8Var2 = dz8.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                vccVar = (vcc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = vccVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof at5) {
            at5 at5Var = (at5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += em2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (em2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (em2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof at5) {
            at5 at5Var = (at5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += em2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vj6) {
            vj6 vj6Var = (vj6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += em2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof at5) {
                ht2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += em2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof vj6) {
                ht2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += em2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof at5) {
            at5 at5Var = (at5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += em2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vj6) {
            vj6 vj6Var = (vj6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += em2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(vcc vccVar, Object obj, Object obj2) {
        vccVar.getClass();
        bw4 bw4Var = (bw4) obj;
        ucc uccVar = bw4Var.unknownFields;
        ucc uccVar2 = ((bw4) obj2).unknownFields;
        ucc uccVar3 = ucc.f;
        if (!uccVar3.equals(uccVar2)) {
            if (uccVar3.equals(uccVar)) {
                int i = uccVar.a + uccVar2.a;
                int[] copyOf = Arrays.copyOf(uccVar.b, i);
                System.arraycopy(uccVar2.b, 0, copyOf, uccVar.a, uccVar2.a);
                Object[] copyOf2 = Arrays.copyOf(uccVar.c, i);
                System.arraycopy(uccVar2.c, 0, copyOf2, uccVar.a, uccVar2.a);
                uccVar = new ucc(i, copyOf, copyOf2, true);
            } else {
                uccVar.getClass();
                if (!uccVar2.equals(uccVar3)) {
                    if (uccVar.e) {
                        int i2 = uccVar.a + uccVar2.a;
                        uccVar.a(i2);
                        System.arraycopy(uccVar2.b, 0, uccVar.b, uccVar.a, uccVar2.a);
                        System.arraycopy(uccVar2.c, 0, uccVar.c, uccVar.a, uccVar2.a);
                        uccVar.a = i2;
                    } else {
                        w3d.b();
                        return;
                    }
                }
            }
        }
        bw4Var.unknownFields = uccVar;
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

    public static void m(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof gn0)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void n(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vq3)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void o(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += em2.i(((Integer) list.get(i4)).intValue());
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void p(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void q(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vj6)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void r(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof yl4)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void s(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += em2.i(((Integer) list.get(i4)).intValue());
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void t(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vj6)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += em2.i(((Long) list.get(i4)).longValue());
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void u(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void v(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vj6)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void w(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += em2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        em2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    em2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void x(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vj6)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += em2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        em2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    em2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void y(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof at5)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += em2.h(((Integer) list.get(i4)).intValue());
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static void z(int i, List list, jcd jcdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            em2 em2Var = (em2) jcdVar.b;
            if (!(list instanceof vj6)) {
                int i2 = 0;
                if (z) {
                    em2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += em2.i(((Long) list.get(i4)).longValue());
                    }
                    em2Var.C(i3);
                    while (i2 < list.size()) {
                        em2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    em2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xjc.d();
        }
    }

    public static Object j(Object obj, int i, jt5 jt5Var, Object obj2, vcc vccVar) {
        return obj2;
    }
}
