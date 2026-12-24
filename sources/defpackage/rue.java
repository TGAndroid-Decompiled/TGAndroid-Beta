package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class rue {
    public static final dpd a;

    static {
        lte lteVar = lte.c;
        a = new Object();
    }

    public static void a(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        int i5 = lleVar.i(i4);
                        i3 += ffe.b((i5 << 1) ^ (i5 >> 31));
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        int i6 = lleVar.i(i2);
                        ffeVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    int i7 = lleVar.i(i2);
                    ffeVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += ffe.b((intValue << 1) ^ (intValue >> 31));
                }
                ffeVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    ffeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    ffeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof ppe)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += ffe.c((longValue << 1) ^ (longValue >> 63));
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        ffeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    ffeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }

    public static void c(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        i3 += ffe.b(lleVar.i(i4));
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        ffeVar.o(lleVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    ffeVar.n(i, lleVar.i(i2));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += ffe.b(((Integer) list.get(i6)).intValue());
                }
                ffeVar.o(i5);
                while (i2 < list.size()) {
                    ffeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ffeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof ppe)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += ffe.c(((Long) list.get(i4)).longValue());
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xhc.e();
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
        if (list instanceof lle) {
            lle lleVar = (lle) list;
            int i2 = 0;
            while (i < size) {
                i2 += ffe.c(lleVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ffe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ffe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ffe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof lle) {
            lle lleVar = (lle) list;
            int i2 = 0;
            while (i < size) {
                i2 += ffe.c(lleVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ffe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            ppe ppeVar = (ppe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ffe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof lle) {
            lle lleVar = (lle) list;
            int i2 = 0;
            while (i < size) {
                int i3 = lleVar.i(i);
                i2 += ffe.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += ffe.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            ppe ppeVar = (ppe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += ffe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof lle) {
            lle lleVar = (lle) list;
            int i2 = 0;
            while (i < size) {
                i2 += ffe.b(lleVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ffe.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ppe) {
            ppe ppeVar = (ppe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ffe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        gle gleVar = (gle) obj;
        kxe kxeVar = gleVar.zzc;
        kxe kxeVar2 = ((gle) obj2).zzc;
        kxe kxeVar3 = kxe.f;
        if (!kxeVar3.equals(kxeVar2)) {
            if (kxeVar3.equals(kxeVar)) {
                int i = kxeVar.a + kxeVar2.a;
                int[] copyOf = Arrays.copyOf(kxeVar.b, i);
                System.arraycopy(kxeVar2.b, 0, copyOf, kxeVar.a, kxeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(kxeVar.c, i);
                System.arraycopy(kxeVar2.c, 0, copyOf2, kxeVar.a, kxeVar2.a);
                kxeVar = new kxe(i, copyOf, copyOf2, true);
            } else {
                kxeVar.getClass();
                if (!kxeVar2.equals(kxeVar3)) {
                    if (kxeVar.e) {
                        int i2 = kxeVar.a + kxeVar2.a;
                        kxeVar.e(i2);
                        System.arraycopy(kxeVar2.b, 0, kxeVar.b, kxeVar.a, kxeVar2.a);
                        System.arraycopy(kxeVar2.c, 0, kxeVar.c, kxeVar.a, kxeVar2.a);
                        kxeVar.a = i2;
                    } else {
                        hed.b();
                        return;
                    }
                }
            }
        }
        gleVar.zzc = kxeVar;
    }

    public static void p(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = ffeVar.c;
            byte[] bArr = ffeVar.b;
            if (!(list instanceof wbe)) {
                int i3 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    ffeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = ffeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            ffeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new gn2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    ffeVar.o(i << 3);
                    int i8 = ffeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        ffeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new gn2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            xhc.e();
        }
    }

    public static void q(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof dge)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }

    public static void r(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        i3 += ffe.c(lleVar.i(i4));
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        ffeVar.k(lleVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    ffeVar.j(i, lleVar.i(i2));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += ffe.c(((Integer) list.get(i6)).intValue());
                }
                ffeVar.o(i5);
                while (i2 < list.size()) {
                    ffeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ffeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        lleVar.i(i4);
                        i3 += 4;
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        ffeVar.g(lleVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    ffeVar.f(i, lleVar.i(i2));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                ffeVar.o(i5);
                while (i2 < list.size()) {
                    ffeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ffeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof ppe)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }

    public static void u(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof oie)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }

    public static void v(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        i3 += ffe.c(lleVar.i(i4));
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        ffeVar.k(lleVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    ffeVar.j(i, lleVar.i(i2));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += ffe.c(((Integer) list.get(i6)).intValue());
                }
                ffeVar.o(i5);
                while (i2 < list.size()) {
                    ffeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ffeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof ppe)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += ffe.c(((Long) list.get(i4)).longValue());
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }

    public static void x(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            int i2 = 0;
            if (list instanceof lle) {
                lle lleVar = (lle) list;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < lleVar.c; i4++) {
                        lleVar.i(i4);
                        i3 += 4;
                    }
                    ffeVar.o(i3);
                    while (i2 < lleVar.c) {
                        ffeVar.g(lleVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < lleVar.c) {
                    ffeVar.f(i, lleVar.i(i2));
                    i2++;
                }
            } else if (z) {
                ffeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                ffeVar.o(i5);
                while (i2 < list.size()) {
                    ffeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    ffeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, yfe yfeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ffe ffeVar = (ffe) yfeVar.a;
            if (!(list instanceof ppe)) {
                int i2 = 0;
                if (z) {
                    ffeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    ffeVar.o(i3);
                    while (i2 < list.size()) {
                        ffeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    ffeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            xhc.e();
        }
    }
}
