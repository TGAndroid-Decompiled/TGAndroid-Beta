package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class khh {
    public static final klf a;

    static {
        egh eghVar = egh.c;
        a = new Object();
    }

    public static void a(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        int g = f8hVar.g(i4);
                        i3 += a2h.b((g << 1) ^ (g >> 31));
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        int g2 = f8hVar.g(i2);
                        a2hVar.o((g2 << 1) ^ (g2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    int g3 = f8hVar.g(i2);
                    a2hVar.n(i, (g3 << 1) ^ (g3 >> 31));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    i5 += a2h.b((intValue << 1) ^ (intValue >> 31));
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    a2hVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    a2hVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof jch)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += a2h.c((longValue << 1) ^ (longValue >> 63));
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        a2hVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    a2hVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void c(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        i3 += a2h.b(f8hVar.g(i4));
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        a2hVar.o(f8hVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    a2hVar.n(i, f8hVar.g(i2));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a2h.b(((Integer) list.get(i6)).intValue());
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    a2hVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a2hVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof jch)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += a2h.c(((Long) list.get(i4)).longValue());
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f8h) {
            f8h f8hVar = (f8h) list;
            int i2 = 0;
            while (i < size) {
                i2 += a2h.c(f8hVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a2h.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (a2h.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (a2h.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f8h) {
            f8h f8hVar = (f8h) list;
            int i2 = 0;
            while (i < size) {
                i2 += a2h.c(f8hVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a2h.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jch) {
            jch jchVar = (jch) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += a2h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f8h) {
            f8h f8hVar = (f8h) list;
            int i2 = 0;
            while (i < size) {
                int g = f8hVar.g(i);
                i2 += a2h.b((g << 1) ^ (g >> 31));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i3 += a2h.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jch) {
            jch jchVar = (jch) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += a2h.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f8h) {
            f8h f8hVar = (f8h) list;
            int i2 = 0;
            while (i < size) {
                i2 += a2h.b(f8hVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a2h.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jch) {
            jch jchVar = (jch) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += a2h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        a8h a8hVar = (a8h) obj;
        dkh dkhVar = a8hVar.zzc;
        dkh dkhVar2 = ((a8h) obj2).zzc;
        dkh dkhVar3 = dkh.f;
        if (!dkhVar3.equals(dkhVar2)) {
            if (dkhVar3.equals(dkhVar)) {
                int i = dkhVar.a + dkhVar2.a;
                int[] copyOf = Arrays.copyOf(dkhVar.b, i);
                System.arraycopy(dkhVar2.b, 0, copyOf, dkhVar.a, dkhVar2.a);
                Object[] copyOf2 = Arrays.copyOf(dkhVar.c, i);
                System.arraycopy(dkhVar2.c, 0, copyOf2, dkhVar.a, dkhVar2.a);
                dkhVar = new dkh(i, copyOf, copyOf2, true);
            } else {
                dkhVar.getClass();
                if (!dkhVar2.equals(dkhVar3)) {
                    if (dkhVar.e) {
                        int i2 = dkhVar.a + dkhVar2.a;
                        dkhVar.e(i2);
                        System.arraycopy(dkhVar2.b, 0, dkhVar.b, dkhVar.a, dkhVar2.a);
                        System.arraycopy(dkhVar2.c, 0, dkhVar.c, dkhVar.a, dkhVar2.a);
                        dkhVar.a = i2;
                    } else {
                        i3g.b();
                        return;
                    }
                }
            }
        }
        a8hVar.zzc = dkhVar;
    }

    public static void p(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = a2hVar.c;
            byte[] bArr = a2hVar.b;
            if (!(list instanceof syg)) {
                int i3 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    a2hVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = a2hVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            a2hVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new rm2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    a2hVar.o(i << 3);
                    int i8 = a2hVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        a2hVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new rm2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            cze.e();
        }
    }

    public static void q(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof x2h)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void r(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        i3 += a2h.c(f8hVar.g(i4));
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        a2hVar.k(f8hVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    a2hVar.j(i, f8hVar.g(i2));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a2h.c(((Integer) list.get(i6)).intValue());
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    a2hVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a2hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        f8hVar.g(i4);
                        i3 += 4;
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        a2hVar.g(f8hVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    a2hVar.f(i, f8hVar.g(i2));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    a2hVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a2hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof jch)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void u(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof i5h)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void v(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        i3 += a2h.c(f8hVar.g(i4));
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        a2hVar.k(f8hVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    a2hVar.j(i, f8hVar.g(i2));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a2h.c(((Integer) list.get(i6)).intValue());
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    a2hVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a2hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof jch)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += a2h.c(((Long) list.get(i4)).longValue());
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }

    public static void x(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            int i2 = 0;
            if (list instanceof f8h) {
                f8h f8hVar = (f8h) list;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < f8hVar.c; i4++) {
                        f8hVar.g(i4);
                        i3 += 4;
                    }
                    a2hVar.o(i3);
                    while (i2 < f8hVar.c) {
                        a2hVar.g(f8hVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < f8hVar.c) {
                    a2hVar.f(i, f8hVar.g(i2));
                    i2++;
                }
            } else if (z) {
                a2hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                a2hVar.o(i5);
                while (i2 < list.size()) {
                    a2hVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a2hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a2h a2hVar = (a2h) ovfVar.b;
            if (!(list instanceof jch)) {
                int i2 = 0;
                if (z) {
                    a2hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a2hVar.o(i3);
                    while (i2 < list.size()) {
                        a2hVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a2hVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            cze.e();
        }
    }
}
