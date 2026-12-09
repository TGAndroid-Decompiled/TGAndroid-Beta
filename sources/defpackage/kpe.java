package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class kpe {
    public static final wjd a;

    static {
        eoe eoeVar = eoe.c;
        a = new Object();
    }

    public static void a(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        int i5 = dgeVar.i(i4);
                        i3 += y9e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        int i6 = dgeVar.i(i2);
                        y9eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    int i7 = dgeVar.i(i2);
                    y9eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += y9e.b((intValue << 1) ^ (intValue >> 31));
                }
                y9eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    y9eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    y9eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof ike)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += y9e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        y9eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    y9eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void c(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        i3 += y9e.b(dgeVar.i(i4));
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        y9eVar.o(dgeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    y9eVar.n(i, dgeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y9e.b(((Integer) list.get(i6)).intValue());
                }
                y9eVar.o(i5);
                while (i2 < list.size()) {
                    y9eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y9eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof ike)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += y9e.c(((Long) list.get(i4)).longValue());
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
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
        if (list instanceof dge) {
            dge dgeVar = (dge) list;
            int i2 = 0;
            while (i < size) {
                i2 += y9e.c(dgeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y9e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (y9e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (y9e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dge) {
            dge dgeVar = (dge) list;
            int i2 = 0;
            while (i < size) {
                i2 += y9e.c(dgeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y9e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ike) {
            ike ikeVar = (ike) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += y9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dge) {
            dge dgeVar = (dge) list;
            int i2 = 0;
            while (i < size) {
                int i3 = dgeVar.i(i);
                i2 += y9e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += y9e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ike) {
            ike ikeVar = (ike) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += y9e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dge) {
            dge dgeVar = (dge) list;
            int i2 = 0;
            while (i < size) {
                i2 += y9e.b(dgeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y9e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ike) {
            ike ikeVar = (ike) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += y9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        yfe yfeVar = (yfe) obj;
        dse dseVar = yfeVar.zzc;
        dse dseVar2 = ((yfe) obj2).zzc;
        dse dseVar3 = dse.f;
        if (!dseVar3.equals(dseVar2)) {
            if (dseVar3.equals(dseVar)) {
                int i = dseVar.a + dseVar2.a;
                int[] copyOf = Arrays.copyOf(dseVar.b, i);
                System.arraycopy(dseVar2.b, 0, copyOf, dseVar.a, dseVar2.a);
                Object[] copyOf2 = Arrays.copyOf(dseVar.c, i);
                System.arraycopy(dseVar2.c, 0, copyOf2, dseVar.a, dseVar2.a);
                dseVar = new dse(i, copyOf, copyOf2, true);
            } else {
                dseVar.getClass();
                if (!dseVar2.equals(dseVar3)) {
                    if (dseVar.e) {
                        int i2 = dseVar.a + dseVar2.a;
                        dseVar.e(i2);
                        System.arraycopy(dseVar2.b, 0, dseVar.b, dseVar.a, dseVar2.a);
                        System.arraycopy(dseVar2.c, 0, dseVar.c, dseVar.a, dseVar2.a);
                        dseVar.a = i2;
                    } else {
                        c9d.b();
                        return;
                    }
                }
            }
        }
        yfeVar.zzc = dseVar;
    }

    public static void p(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = y9eVar.c;
            byte[] bArr = y9eVar.b;
            if (!(list instanceof p6e)) {
                int i3 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    y9eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = y9eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            y9eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new wm2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    y9eVar.o(i << 3);
                    int i8 = y9eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        y9eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new wm2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            ffc.d();
        }
    }

    public static void q(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof vae)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void r(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        i3 += y9e.c(dgeVar.i(i4));
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        y9eVar.k(dgeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    y9eVar.j(i, dgeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y9e.c(((Integer) list.get(i6)).intValue());
                }
                y9eVar.o(i5);
                while (i2 < list.size()) {
                    y9eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        dgeVar.i(i4);
                        i3 += 4;
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        y9eVar.g(dgeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    y9eVar.f(i, dgeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                y9eVar.o(i5);
                while (i2 < list.size()) {
                    y9eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof ike)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void u(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof gde)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void v(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        i3 += y9e.c(dgeVar.i(i4));
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        y9eVar.k(dgeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    y9eVar.j(i, dgeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y9e.c(((Integer) list.get(i6)).intValue());
                }
                y9eVar.o(i5);
                while (i2 < list.size()) {
                    y9eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof ike)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += y9e.c(((Long) list.get(i4)).longValue());
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }

    public static void x(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            int i2 = 0;
            if (list instanceof dge) {
                dge dgeVar = (dge) list;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < dgeVar.c; i4++) {
                        dgeVar.i(i4);
                        i3 += 4;
                    }
                    y9eVar.o(i3);
                    while (i2 < dgeVar.c) {
                        y9eVar.g(dgeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < dgeVar.c) {
                    y9eVar.f(i, dgeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                y9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                y9eVar.o(i5);
                while (i2 < list.size()) {
                    y9eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y9e y9eVar = (y9e) ehdVar.b;
            if (!(list instanceof ike)) {
                int i2 = 0;
                if (z) {
                    y9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y9eVar.o(i3);
                    while (i2 < list.size()) {
                        y9eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y9eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ffc.d();
        }
    }
}
