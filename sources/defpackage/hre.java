package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class hre {
    public static final tld a;

    static {
        bqe bqeVar = bqe.c;
        a = new Object();
    }

    public static void a(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        int i5 = aieVar.i(i4);
                        i3 += vbe.b((i5 << 1) ^ (i5 >> 31));
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        int i6 = aieVar.i(i2);
                        vbeVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    int i7 = aieVar.i(i2);
                    vbeVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += vbe.b((intValue << 1) ^ (intValue >> 31));
                }
                vbeVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    vbeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    vbeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof fme)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += vbe.c((longValue << 1) ^ (longValue >> 63));
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        vbeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    vbeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void c(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        i3 += vbe.b(aieVar.i(i4));
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        vbeVar.o(aieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    vbeVar.n(i, aieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += vbe.b(((Integer) list.get(i6)).intValue());
                }
                vbeVar.o(i5);
                while (i2 < list.size()) {
                    vbeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    vbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof fme)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += vbe.c(((Long) list.get(i4)).longValue());
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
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
        if (list instanceof aie) {
            aie aieVar = (aie) list;
            int i2 = 0;
            while (i < size) {
                i2 += vbe.c(aieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (vbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aie) {
            aie aieVar = (aie) list;
            int i2 = 0;
            while (i < size) {
                i2 += vbe.c(aieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            fme fmeVar = (fme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aie) {
            aie aieVar = (aie) list;
            int i2 = 0;
            while (i < size) {
                int i3 = aieVar.i(i);
                i2 += vbe.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += vbe.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            fme fmeVar = (fme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += vbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof aie) {
            aie aieVar = (aie) list;
            int i2 = 0;
            while (i < size) {
                i2 += vbe.b(aieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += vbe.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fme) {
            fme fmeVar = (fme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += vbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        vhe vheVar = (vhe) obj;
        aue aueVar = vheVar.zzc;
        aue aueVar2 = ((vhe) obj2).zzc;
        aue aueVar3 = aue.f;
        if (!aueVar3.equals(aueVar2)) {
            if (aueVar3.equals(aueVar)) {
                int i = aueVar.a + aueVar2.a;
                int[] copyOf = Arrays.copyOf(aueVar.b, i);
                System.arraycopy(aueVar2.b, 0, copyOf, aueVar.a, aueVar2.a);
                Object[] copyOf2 = Arrays.copyOf(aueVar.c, i);
                System.arraycopy(aueVar2.c, 0, copyOf2, aueVar.a, aueVar2.a);
                aueVar = new aue(i, copyOf, copyOf2, true);
            } else {
                aueVar.getClass();
                if (!aueVar2.equals(aueVar3)) {
                    if (aueVar.e) {
                        int i2 = aueVar.a + aueVar2.a;
                        aueVar.e(i2);
                        System.arraycopy(aueVar2.b, 0, aueVar.b, aueVar.a, aueVar2.a);
                        System.arraycopy(aueVar2.c, 0, aueVar.c, aueVar.a, aueVar2.a);
                        aueVar.a = i2;
                    } else {
                        zad.b();
                        return;
                    }
                }
            }
        }
        vheVar.zzc = aueVar;
    }

    public static void p(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = vbeVar.c;
            byte[] bArr = vbeVar.b;
            if (!(list instanceof m8e)) {
                int i3 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    vbeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = vbeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            vbeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new in2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    vbeVar.o(i << 3);
                    int i8 = vbeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        vbeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new in2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            pfc.e();
        }
    }

    public static void q(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof sce)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void r(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        i3 += vbe.c(aieVar.i(i4));
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        vbeVar.k(aieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    vbeVar.j(i, aieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += vbe.c(((Integer) list.get(i6)).intValue());
                }
                vbeVar.o(i5);
                while (i2 < list.size()) {
                    vbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    vbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        aieVar.i(i4);
                        i3 += 4;
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        vbeVar.g(aieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    vbeVar.f(i, aieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                vbeVar.o(i5);
                while (i2 < list.size()) {
                    vbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    vbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof fme)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void u(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof dfe)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void v(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        i3 += vbe.c(aieVar.i(i4));
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        vbeVar.k(aieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    vbeVar.j(i, aieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += vbe.c(((Integer) list.get(i6)).intValue());
                }
                vbeVar.o(i5);
                while (i2 < list.size()) {
                    vbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    vbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof fme)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += vbe.c(((Long) list.get(i4)).longValue());
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }

    public static void x(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            int i2 = 0;
            if (list instanceof aie) {
                aie aieVar = (aie) list;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < aieVar.c; i4++) {
                        aieVar.i(i4);
                        i3 += 4;
                    }
                    vbeVar.o(i3);
                    while (i2 < aieVar.c) {
                        vbeVar.g(aieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < aieVar.c) {
                    vbeVar.f(i, aieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                vbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                vbeVar.o(i5);
                while (i2 < list.size()) {
                    vbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    vbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, s89 s89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            vbe vbeVar = (vbe) s89Var.b;
            if (!(list instanceof fme)) {
                int i2 = 0;
                if (z) {
                    vbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    vbeVar.o(i3);
                    while (i2 < list.size()) {
                        vbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    vbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            pfc.e();
        }
    }
}
