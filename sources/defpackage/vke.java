package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class vke {
    public static final gfd a;

    static {
        pje pjeVar = pje.c;
        a = new Object();
    }

    public static void a(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        int i5 = obeVar.i(i4);
                        i3 += i5e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        int i6 = obeVar.i(i2);
                        i5eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    int i7 = obeVar.i(i2);
                    i5eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += i5e.b((intValue << 1) ^ (intValue >> 31));
                }
                i5eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    i5eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    i5eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof sfe)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += i5e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        i5eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    i5eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void c(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        i3 += i5e.b(obeVar.i(i4));
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        i5eVar.o(obeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    i5eVar.n(i, obeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i5e.b(((Integer) list.get(i6)).intValue());
                }
                i5eVar.o(i5);
                while (i2 < list.size()) {
                    i5eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i5eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof sfe)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += i5e.c(((Long) list.get(i4)).longValue());
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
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
        if (list instanceof obe) {
            obe obeVar = (obe) list;
            int i2 = 0;
            while (i < size) {
                i2 += i5e.c(obeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i5e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i5e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i5e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof obe) {
            obe obeVar = (obe) list;
            int i2 = 0;
            while (i < size) {
                i2 += i5e.c(obeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i5e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            sfe sfeVar = (sfe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i5e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof obe) {
            obe obeVar = (obe) list;
            int i2 = 0;
            while (i < size) {
                int i3 = obeVar.i(i);
                i2 += i5e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += i5e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            sfe sfeVar = (sfe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += i5e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof obe) {
            obe obeVar = (obe) list;
            int i2 = 0;
            while (i < size) {
                i2 += i5e.b(obeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += i5e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            sfe sfeVar = (sfe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i5e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jbe jbeVar = (jbe) obj;
        one oneVar = jbeVar.zzc;
        one oneVar2 = ((jbe) obj2).zzc;
        one oneVar3 = one.f;
        if (!oneVar3.equals(oneVar2)) {
            if (oneVar3.equals(oneVar)) {
                int i = oneVar.a + oneVar2.a;
                int[] copyOf = Arrays.copyOf(oneVar.b, i);
                System.arraycopy(oneVar2.b, 0, copyOf, oneVar.a, oneVar2.a);
                Object[] copyOf2 = Arrays.copyOf(oneVar.c, i);
                System.arraycopy(oneVar2.c, 0, copyOf2, oneVar.a, oneVar2.a);
                oneVar = new one(i, copyOf, copyOf2, true);
            } else {
                oneVar.getClass();
                if (!oneVar2.equals(oneVar3)) {
                    if (oneVar.e) {
                        int i2 = oneVar.a + oneVar2.a;
                        oneVar.e(i2);
                        System.arraycopy(oneVar2.b, 0, oneVar.b, oneVar.a, oneVar2.a);
                        System.arraycopy(oneVar2.c, 0, oneVar.c, oneVar.a, oneVar2.a);
                        oneVar.a = i2;
                    } else {
                        p4d.b();
                        return;
                    }
                }
            }
        }
        jbeVar.zzc = oneVar;
    }

    public static void p(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = i5eVar.c;
            byte[] bArr = i5eVar.b;
            if (!(list instanceof z1e)) {
                int i3 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    i5eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = i5eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            i5eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new gl2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    i5eVar.o(i << 3);
                    int i8 = i5eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        i5eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new gl2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            fhc.d();
        }
    }

    public static void q(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof f6e)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void r(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        i3 += i5e.c(obeVar.i(i4));
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        i5eVar.k(obeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    i5eVar.j(i, obeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i5e.c(((Integer) list.get(i6)).intValue());
                }
                i5eVar.o(i5);
                while (i2 < list.size()) {
                    i5eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i5eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        obeVar.i(i4);
                        i3 += 4;
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        i5eVar.g(obeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    i5eVar.f(i, obeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                i5eVar.o(i5);
                while (i2 < list.size()) {
                    i5eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i5eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof sfe)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void u(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof r8e)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void v(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        i3 += i5e.c(obeVar.i(i4));
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        i5eVar.k(obeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    i5eVar.j(i, obeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += i5e.c(((Integer) list.get(i6)).intValue());
                }
                i5eVar.o(i5);
                while (i2 < list.size()) {
                    i5eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i5eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof sfe)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += i5e.c(((Long) list.get(i4)).longValue());
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void x(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            int i2 = 0;
            if (list instanceof obe) {
                obe obeVar = (obe) list;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < obeVar.c; i4++) {
                        obeVar.i(i4);
                        i3 += 4;
                    }
                    i5eVar.o(i3);
                    while (i2 < obeVar.c) {
                        i5eVar.g(obeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < obeVar.c) {
                    i5eVar.f(i, obeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                i5eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                i5eVar.o(i5);
                while (i2 < list.size()) {
                    i5eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    i5eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, eb9 eb9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            i5e i5eVar = (i5e) eb9Var.b;
            if (!(list instanceof sfe)) {
                int i2 = 0;
                if (z) {
                    i5eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    i5eVar.o(i3);
                    while (i2 < list.size()) {
                        i5eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    i5eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }
}
