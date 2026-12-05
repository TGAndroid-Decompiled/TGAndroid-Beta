package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class loe {
    public static final xid a;

    static {
        fne fneVar = fne.c;
        a = new Object();
    }

    public static void a(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        int i5 = ffeVar.i(i4);
                        i3 += a9e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        int i6 = ffeVar.i(i2);
                        a9eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    int i7 = ffeVar.i(i2);
                    a9eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += a9e.b((intValue << 1) ^ (intValue >> 31));
                }
                a9eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    a9eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    a9eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof jje)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += a9e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        a9eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    a9eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void c(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        i3 += a9e.b(ffeVar.i(i4));
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        a9eVar.o(ffeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    a9eVar.n(i, ffeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a9e.b(((Integer) list.get(i6)).intValue());
                }
                a9eVar.o(i5);
                while (i2 < list.size()) {
                    a9eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a9eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof jje)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += a9e.c(((Long) list.get(i4)).longValue());
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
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
        if (list instanceof ffe) {
            ffe ffeVar = (ffe) list;
            int i2 = 0;
            while (i < size) {
                i2 += a9e.c(ffeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a9e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (a9e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (a9e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ffe) {
            ffe ffeVar = (ffe) list;
            int i2 = 0;
            while (i < size) {
                i2 += a9e.c(ffeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a9e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jje) {
            jje jjeVar = (jje) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += a9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ffe) {
            ffe ffeVar = (ffe) list;
            int i2 = 0;
            while (i < size) {
                int i3 = ffeVar.i(i);
                i2 += a9e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += a9e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jje) {
            jje jjeVar = (jje) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += a9e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ffe) {
            ffe ffeVar = (ffe) list;
            int i2 = 0;
            while (i < size) {
                i2 += a9e.b(ffeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += a9e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jje) {
            jje jjeVar = (jje) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += a9e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        afe afeVar = (afe) obj;
        fre freVar = afeVar.zzc;
        fre freVar2 = ((afe) obj2).zzc;
        fre freVar3 = fre.f;
        if (!freVar3.equals(freVar2)) {
            if (freVar3.equals(freVar)) {
                int i = freVar.a + freVar2.a;
                int[] copyOf = Arrays.copyOf(freVar.b, i);
                System.arraycopy(freVar2.b, 0, copyOf, freVar.a, freVar2.a);
                Object[] copyOf2 = Arrays.copyOf(freVar.c, i);
                System.arraycopy(freVar2.c, 0, copyOf2, freVar.a, freVar2.a);
                freVar = new fre(i, copyOf, copyOf2, true);
            } else {
                freVar.getClass();
                if (!freVar2.equals(freVar3)) {
                    if (freVar.e) {
                        int i2 = freVar.a + freVar2.a;
                        freVar.e(i2);
                        System.arraycopy(freVar2.b, 0, freVar.b, freVar.a, freVar2.a);
                        System.arraycopy(freVar2.c, 0, freVar.c, freVar.a, freVar2.a);
                        freVar.a = i2;
                    } else {
                        b8d.b();
                        return;
                    }
                }
            }
        }
        afeVar.zzc = freVar;
    }

    public static void p(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = a9eVar.c;
            byte[] bArr = a9eVar.b;
            if (!(list instanceof r5e)) {
                int i3 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    a9eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = a9eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            a9eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new nm2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    a9eVar.o(i << 3);
                    int i8 = a9eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        a9eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new nm2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            ucc.d();
        }
    }

    public static void q(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof x9e)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void r(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        i3 += a9e.c(ffeVar.i(i4));
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        a9eVar.k(ffeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    a9eVar.j(i, ffeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a9e.c(((Integer) list.get(i6)).intValue());
                }
                a9eVar.o(i5);
                while (i2 < list.size()) {
                    a9eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        ffeVar.i(i4);
                        i3 += 4;
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        a9eVar.g(ffeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    a9eVar.f(i, ffeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                a9eVar.o(i5);
                while (i2 < list.size()) {
                    a9eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof jje)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void u(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof ice)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void v(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        i3 += a9e.c(ffeVar.i(i4));
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        a9eVar.k(ffeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    a9eVar.j(i, ffeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += a9e.c(((Integer) list.get(i6)).intValue());
                }
                a9eVar.o(i5);
                while (i2 < list.size()) {
                    a9eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a9eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof jje)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += a9e.c(((Long) list.get(i4)).longValue());
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void x(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            int i2 = 0;
            if (list instanceof ffe) {
                ffe ffeVar = (ffe) list;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < ffeVar.c; i4++) {
                        ffeVar.i(i4);
                        i3 += 4;
                    }
                    a9eVar.o(i3);
                    while (i2 < ffeVar.c) {
                        a9eVar.g(ffeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < ffeVar.c) {
                    a9eVar.f(i, ffeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                a9eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                a9eVar.o(i5);
                while (i2 < list.size()) {
                    a9eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    a9eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            a9e a9eVar = (a9e) wydVar.a;
            if (!(list instanceof jje)) {
                int i2 = 0;
                if (z) {
                    a9eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    a9eVar.o(i3);
                    while (i2 < list.size()) {
                        a9eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    a9eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }
}
