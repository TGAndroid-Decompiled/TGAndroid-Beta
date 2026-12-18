package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class p1f {
    public static final j5d a;

    static {
        j0f j0fVar = j0f.c;
        a = new Object();
    }

    public static void a(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        int g = iseVar.g(i4);
                        i3 += dme.b((g << 1) ^ (g >> 31));
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        int g2 = iseVar.g(i2);
                        dmeVar.o((g2 << 1) ^ (g2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    int g3 = iseVar.g(i2);
                    dmeVar.n(i, (g3 << 1) ^ (g3 >> 31));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    i5 += dme.b((intValue << 1) ^ (intValue >> 31));
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    dmeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    dmeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof nwe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += dme.c((longValue << 1) ^ (longValue >> 63));
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        dmeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    dmeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void c(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        i3 += dme.b(iseVar.g(i4));
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        dmeVar.o(iseVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    dmeVar.n(i, iseVar.g(i2));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += dme.b(((Integer) list.get(i6)).intValue());
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    dmeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    dmeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof nwe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += dme.c(((Long) list.get(i4)).longValue());
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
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
        if (list instanceof ise) {
            ise iseVar = (ise) list;
            int i2 = 0;
            while (i < size) {
                i2 += dme.c(iseVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dme.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (dme.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (dme.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ise) {
            ise iseVar = (ise) list;
            int i2 = 0;
            while (i < size) {
                i2 += dme.c(iseVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dme.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof nwe) {
            nwe nweVar = (nwe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += dme.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ise) {
            ise iseVar = (ise) list;
            int i2 = 0;
            while (i < size) {
                int g = iseVar.g(i);
                i2 += dme.b((g << 1) ^ (g >> 31));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i3 += dme.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof nwe) {
            nwe nweVar = (nwe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += dme.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ise) {
            ise iseVar = (ise) list;
            int i2 = 0;
            while (i < size) {
                i2 += dme.b(iseVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dme.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof nwe) {
            nwe nweVar = (nwe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += dme.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        dse dseVar = (dse) obj;
        j4f j4fVar = dseVar.zzc;
        j4f j4fVar2 = ((dse) obj2).zzc;
        j4f j4fVar3 = j4f.f;
        if (!j4fVar3.equals(j4fVar2)) {
            if (j4fVar3.equals(j4fVar)) {
                int i = j4fVar.a + j4fVar2.a;
                int[] copyOf = Arrays.copyOf(j4fVar.b, i);
                System.arraycopy(j4fVar2.b, 0, copyOf, j4fVar.a, j4fVar2.a);
                Object[] copyOf2 = Arrays.copyOf(j4fVar.c, i);
                System.arraycopy(j4fVar2.c, 0, copyOf2, j4fVar.a, j4fVar2.a);
                j4fVar = new j4f(i, copyOf, copyOf2, true);
            } else {
                j4fVar.getClass();
                if (!j4fVar2.equals(j4fVar3)) {
                    if (j4fVar.e) {
                        int i2 = j4fVar.a + j4fVar2.a;
                        j4fVar.e(i2);
                        System.arraycopy(j4fVar2.b, 0, j4fVar.b, j4fVar.a, j4fVar2.a);
                        System.arraycopy(j4fVar2.c, 0, j4fVar.c, j4fVar.a, j4fVar2.a);
                        j4fVar.a = i2;
                    } else {
                        hpd.a();
                        return;
                    }
                }
            }
        }
        dseVar.zzc = j4fVar;
    }

    public static void p(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = dmeVar.c;
            byte[] bArr = dmeVar.b;
            if (!(list instanceof uie)) {
                int i3 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    dmeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = dmeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            dmeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new lo2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    dmeVar.o(i << 3);
                    int i8 = dmeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        dmeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new lo2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            nhc.g();
        }
    }

    public static void q(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof ane)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void r(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        i3 += dme.c(iseVar.g(i4));
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        dmeVar.k(iseVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    dmeVar.j(i, iseVar.g(i2));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += dme.c(((Integer) list.get(i6)).intValue());
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    dmeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    dmeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        iseVar.g(i4);
                        i3 += 4;
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        dmeVar.g(iseVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    dmeVar.f(i, iseVar.g(i2));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    dmeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    dmeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof nwe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void u(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof lpe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void v(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        i3 += dme.c(iseVar.g(i4));
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        dmeVar.k(iseVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    dmeVar.j(i, iseVar.g(i2));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += dme.c(((Integer) list.get(i6)).intValue());
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    dmeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    dmeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof nwe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += dme.c(((Long) list.get(i4)).longValue());
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void x(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            int i2 = 0;
            if (list instanceof ise) {
                ise iseVar = (ise) list;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < iseVar.c; i4++) {
                        iseVar.g(i4);
                        i3 += 4;
                    }
                    dmeVar.o(i3);
                    while (i2 < iseVar.c) {
                        dmeVar.g(iseVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < iseVar.c) {
                    dmeVar.f(i, iseVar.g(i2));
                    i2++;
                }
            } else if (z) {
                dmeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                dmeVar.o(i5);
                while (i2 < list.size()) {
                    dmeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    dmeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dme dmeVar = (dme) grdVar.b;
            if (!(list instanceof nwe)) {
                int i2 = 0;
                if (z) {
                    dmeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    dmeVar.o(i3);
                    while (i2 < list.size()) {
                        dmeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    dmeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }
}
