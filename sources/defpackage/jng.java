package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class jng {
    public static final zqe a;

    static {
        dmg dmgVar = dmg.c;
        a = new Object();
    }

    public static void a(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        int g = degVar.g(i4);
                        i3 += y7g.b((g << 1) ^ (g >> 31));
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        int g2 = degVar.g(i2);
                        y7gVar.o((g2 << 1) ^ (g2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    int g3 = degVar.g(i2);
                    y7gVar.n(i, (g3 << 1) ^ (g3 >> 31));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    i5 += y7g.b((intValue << 1) ^ (intValue >> 31));
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    y7gVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    y7gVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof hig)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += y7g.c((longValue << 1) ^ (longValue >> 63));
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        y7gVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    y7gVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void c(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        i3 += y7g.b(degVar.g(i4));
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        y7gVar.o(degVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    y7gVar.n(i, degVar.g(i2));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y7g.b(((Integer) list.get(i6)).intValue());
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    y7gVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y7gVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof hig)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += y7g.c(((Long) list.get(i4)).longValue());
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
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
        if (list instanceof deg) {
            deg degVar = (deg) list;
            int i2 = 0;
            while (i < size) {
                i2 += y7g.c(degVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y7g.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (y7g.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (y7g.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof deg) {
            deg degVar = (deg) list;
            int i2 = 0;
            while (i < size) {
                i2 += y7g.c(degVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y7g.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hig) {
            hig higVar = (hig) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += y7g.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof deg) {
            deg degVar = (deg) list;
            int i2 = 0;
            while (i < size) {
                int g = degVar.g(i);
                i2 += y7g.b((g << 1) ^ (g >> 31));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i3 += y7g.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hig) {
            hig higVar = (hig) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += y7g.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof deg) {
            deg degVar = (deg) list;
            int i2 = 0;
            while (i < size) {
                i2 += y7g.b(degVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += y7g.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hig) {
            hig higVar = (hig) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += y7g.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        ydg ydgVar = (ydg) obj;
        cqg cqgVar = ydgVar.zzc;
        cqg cqgVar2 = ((ydg) obj2).zzc;
        cqg cqgVar3 = cqg.f;
        if (!cqgVar3.equals(cqgVar2)) {
            if (cqgVar3.equals(cqgVar)) {
                int i = cqgVar.a + cqgVar2.a;
                int[] copyOf = Arrays.copyOf(cqgVar.b, i);
                System.arraycopy(cqgVar2.b, 0, copyOf, cqgVar.a, cqgVar2.a);
                Object[] copyOf2 = Arrays.copyOf(cqgVar.c, i);
                System.arraycopy(cqgVar2.c, 0, copyOf2, cqgVar.a, cqgVar2.a);
                cqgVar = new cqg(i, copyOf, copyOf2, true);
            } else {
                cqgVar.getClass();
                if (!cqgVar2.equals(cqgVar3)) {
                    if (cqgVar.e) {
                        int i2 = cqgVar.a + cqgVar2.a;
                        cqgVar.e(i2);
                        System.arraycopy(cqgVar2.b, 0, cqgVar.b, cqgVar.a, cqgVar2.a);
                        System.arraycopy(cqgVar2.c, 0, cqgVar.c, cqgVar.a, cqgVar2.a);
                        cqgVar.a = i2;
                    } else {
                        yaf.a();
                        return;
                    }
                }
            }
        }
        ydgVar.zzc = cqgVar;
    }

    public static void p(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = y7gVar.c;
            byte[] bArr = y7gVar.b;
            if (!(list instanceof q4g)) {
                int i3 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    y7gVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = y7gVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            y7gVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new fp2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    y7gVar.o(i << 3);
                    int i8 = y7gVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        y7gVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new fp2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            zwd.f();
        }
    }

    public static void q(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof v8g)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void r(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        i3 += y7g.c(degVar.g(i4));
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        y7gVar.k(degVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    y7gVar.j(i, degVar.g(i2));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y7g.c(((Integer) list.get(i6)).intValue());
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    y7gVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y7gVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        degVar.g(i4);
                        i3 += 4;
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        y7gVar.g(degVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    y7gVar.f(i, degVar.g(i2));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    y7gVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y7gVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof hig)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void u(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof gbg)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void v(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        i3 += y7g.c(degVar.g(i4));
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        y7gVar.k(degVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    y7gVar.j(i, degVar.g(i2));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += y7g.c(((Integer) list.get(i6)).intValue());
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    y7gVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y7gVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof hig)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += y7g.c(((Long) list.get(i4)).longValue());
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }

    public static void x(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            int i2 = 0;
            if (list instanceof deg) {
                deg degVar = (deg) list;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < degVar.c; i4++) {
                        degVar.g(i4);
                        i3 += 4;
                    }
                    y7gVar.o(i3);
                    while (i2 < degVar.c) {
                        y7gVar.g(degVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < degVar.c) {
                    y7gVar.f(i, degVar.g(i2));
                    i2++;
                }
            } else if (z) {
                y7gVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                y7gVar.o(i5);
                while (i2 < list.size()) {
                    y7gVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    y7gVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, g9a g9aVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            y7g y7gVar = (y7g) g9aVar.b;
            if (!(list instanceof hig)) {
                int i2 = 0;
                if (z) {
                    y7gVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    y7gVar.o(i3);
                    while (i2 < list.size()) {
                        y7gVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    y7gVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zwd.f();
        }
    }
}
