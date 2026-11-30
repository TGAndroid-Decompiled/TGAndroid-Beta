package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class rw9 {
    public static final Class a;
    public static final kcc b;
    public static final kcc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        uy8 uy8Var = uy8.c;
        kcc kccVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            uy8 uy8Var2 = uy8.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                kccVar = (kcc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = kccVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fs5) {
            fs5 fs5Var = (fs5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gl2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (gl2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fs5) {
            fs5 fs5Var = (fs5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zi6) {
            zi6 zi6Var = (zi6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fs5) {
                ks2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += gl2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof zi6) {
                ks2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += gl2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof fs5) {
            fs5 fs5Var = (fs5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gl2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zi6) {
            zi6 zi6Var = (zi6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += gl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(kcc kccVar, Object obj, Object obj2) {
        kccVar.getClass();
        gv4 gv4Var = (gv4) obj;
        jcc jccVar = gv4Var.unknownFields;
        jcc jccVar2 = ((gv4) obj2).unknownFields;
        jcc jccVar3 = jcc.f;
        if (!jccVar3.equals(jccVar2)) {
            if (jccVar3.equals(jccVar)) {
                int i = jccVar.a + jccVar2.a;
                int[] copyOf = Arrays.copyOf(jccVar.b, i);
                System.arraycopy(jccVar2.b, 0, copyOf, jccVar.a, jccVar2.a);
                Object[] copyOf2 = Arrays.copyOf(jccVar.c, i);
                System.arraycopy(jccVar2.c, 0, copyOf2, jccVar.a, jccVar2.a);
                jccVar = new jcc(i, copyOf, copyOf2, true);
            } else {
                jccVar.getClass();
                if (!jccVar2.equals(jccVar3)) {
                    if (jccVar.e) {
                        int i2 = jccVar.a + jccVar2.a;
                        jccVar.a(i2);
                        System.arraycopy(jccVar2.b, 0, jccVar.b, jccVar.a, jccVar2.a);
                        System.arraycopy(jccVar2.c, 0, jccVar.c, jccVar.a, jccVar2.a);
                        jccVar.a = i2;
                    } else {
                        m6d.a();
                        return;
                    }
                }
            }
        }
        gv4Var.unknownFields = jccVar;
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

    public static void m(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof gm0)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void n(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof yp3)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void o(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gl2.i(((Integer) list.get(i4)).intValue());
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void p(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void q(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof zi6)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void r(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof ql4)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void s(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gl2.i(((Integer) list.get(i4)).intValue());
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void t(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof zi6)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gl2.i(((Long) list.get(i4)).longValue());
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void u(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void v(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof zi6)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void w(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += gl2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        gl2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    gl2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void x(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof zi6)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += gl2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        gl2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    gl2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void y(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof fs5)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gl2.h(((Integer) list.get(i4)).intValue());
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static void z(int i, List list, wbd wbdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            gl2 gl2Var = (gl2) wbdVar.b;
            if (!(list instanceof zi6)) {
                int i2 = 0;
                if (z) {
                    gl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += gl2.i(((Long) list.get(i4)).longValue());
                    }
                    gl2Var.C(i3);
                    while (i2 < list.size()) {
                        gl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    gl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            wtb.o();
        }
    }

    public static Object j(Object obj, int i, os5 os5Var, Object obj2, kcc kccVar) {
        return obj2;
    }
}
