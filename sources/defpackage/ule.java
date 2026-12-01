package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class ule {
    public static final ggd a;

    static {
        oke okeVar = oke.c;
        a = new Object();
    }

    public static void a(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        int i5 = nceVar.i(i4);
                        i3 += i6e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        int i6 = nceVar.i(i2);
                        i6eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    int i7 = nceVar.i(i2);
                    i6eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += i6e.b((intValue << 1) ^ (intValue >> 31));
                }
                i6eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    i6eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    i6eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof sge)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += i6e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        i6eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    i6eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void c(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        i3 += i6e.b(nceVar.i(i4));
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        i6eVar.o(nceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    i6eVar.n(i, nceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i6e.b(((Integer) list.get(i6)).intValue());
                }
                i6eVar.o(i5);
                while (i2 < list.size()) {
                    i6eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i6eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof sge)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += i6e.c(((Long) list.get(i4)).longValue());
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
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
        if (list instanceof nce) {
            nce nceVar = (nce) list;
            int i2 = 0;
            while (i < size) {
                i2 += i6e.c(nceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i6e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i6e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i6e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof nce) {
            nce nceVar = (nce) list;
            int i2 = 0;
            while (i < size) {
                i2 += i6e.c(nceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i6e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sge) {
            sge sgeVar = (sge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof nce) {
            nce nceVar = (nce) list;
            int i2 = 0;
            while (i < size) {
                int i3 = nceVar.i(i);
                i2 += i6e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += i6e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sge) {
            sge sgeVar = (sge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += i6e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof nce) {
            nce nceVar = (nce) list;
            int i2 = 0;
            while (i < size) {
                i2 += i6e.b(nceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i6e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sge) {
            sge sgeVar = (sge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        ice iceVar = (ice) obj;
        noe noeVar = iceVar.zzc;
        noe noeVar2 = ((ice) obj2).zzc;
        noe noeVar3 = noe.f;
        if (!noeVar3.equals(noeVar2)) {
            if (noeVar3.equals(noeVar)) {
                int i = noeVar.a + noeVar2.a;
                int[] copyOf = Arrays.copyOf(noeVar.b, i);
                System.arraycopy(noeVar2.b, 0, copyOf, noeVar.a, noeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(noeVar.c, i);
                System.arraycopy(noeVar2.c, 0, copyOf2, noeVar.a, noeVar2.a);
                noeVar = new noe(i, copyOf, copyOf2, true);
            } else {
                noeVar.getClass();
                if (!noeVar2.equals(noeVar3)) {
                    if (noeVar.e) {
                        int i2 = noeVar.a + noeVar2.a;
                        noeVar.e(i2);
                        System.arraycopy(noeVar2.b, 0, noeVar.b, noeVar.a, noeVar2.a);
                        System.arraycopy(noeVar2.c, 0, noeVar.c, noeVar.a, noeVar2.a);
                        noeVar.a = i2;
                    } else {
                        p5d.b();
                        return;
                    }
                }
            }
        }
        iceVar.zzc = noeVar;
    }

    public static void p(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = i6eVar.c;
            byte[] bArr = i6eVar.b;
            if (!(list instanceof y2e)) {
                int i3 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    i6eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = i6eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            i6eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new zl2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    i6eVar.o(i << 3);
                    int i8 = i6eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        i6eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zl2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            hic.d();
        }
    }

    public static void q(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof f7e)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void r(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        i3 += i6e.c(nceVar.i(i4));
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        i6eVar.k(nceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    i6eVar.j(i, nceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i6e.c(((Integer) list.get(i6)).intValue());
                }
                i6eVar.o(i5);
                while (i2 < list.size()) {
                    i6eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        nceVar.i(i4);
                        i3 += 4;
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        i6eVar.g(nceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    i6eVar.f(i, nceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                i6eVar.o(i5);
                while (i2 < list.size()) {
                    i6eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof sge)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void u(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof q9e)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void v(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        i3 += i6e.c(nceVar.i(i4));
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        i6eVar.k(nceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    i6eVar.j(i, nceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i6e.c(((Integer) list.get(i6)).intValue());
                }
                i6eVar.o(i5);
                while (i2 < list.size()) {
                    i6eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof sge)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += i6e.c(((Long) list.get(i4)).longValue());
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void x(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            int i2 = 0;
            if (list instanceof nce) {
                nce nceVar = (nce) list;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < nceVar.c; i4++) {
                        nceVar.i(i4);
                        i3 += 4;
                    }
                    i6eVar.o(i3);
                    while (i2 < nceVar.c) {
                        i6eVar.g(nceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < nceVar.c) {
                    i6eVar.f(i, nceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                i6eVar.o(i5);
                while (i2 < list.size()) {
                    i6eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, xb9 xb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i6e i6eVar = (i6e) xb9Var.b;
            if (!(list instanceof sge)) {
                int i2 = 0;
                if (z) {
                    i6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i6eVar.o(i3);
                    while (i2 < list.size()) {
                        i6eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i6eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }
}
