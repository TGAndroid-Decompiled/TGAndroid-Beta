package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class jre {
    public static final vld a;

    static {
        dqe dqeVar = dqe.c;
        a = new Object();
    }

    public static void a(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        int i5 = cieVar.i(i4);
                        i3 += xbe.b((i5 << 1) ^ (i5 >> 31));
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        int i6 = cieVar.i(i2);
                        xbeVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    int i7 = cieVar.i(i2);
                    xbeVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += xbe.b((intValue << 1) ^ (intValue >> 31));
                }
                xbeVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    xbeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    xbeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof hme)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += xbe.c((longValue << 1) ^ (longValue >> 63));
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        xbeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    xbeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }

    public static void c(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        i3 += xbe.b(cieVar.i(i4));
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        xbeVar.o(cieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    xbeVar.n(i, cieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += xbe.b(((Integer) list.get(i6)).intValue());
                }
                xbeVar.o(i5);
                while (i2 < list.size()) {
                    xbeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    xbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof hme)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xbe.c(((Long) list.get(i4)).longValue());
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rfc.e();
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
        if (list instanceof cie) {
            cie cieVar = (cie) list;
            int i2 = 0;
            while (i < size) {
                i2 += xbe.c(cieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += xbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cie) {
            cie cieVar = (cie) list;
            int i2 = 0;
            while (i < size) {
                i2 += xbe.c(cieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += xbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            hme hmeVar = (hme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cie) {
            cie cieVar = (cie) list;
            int i2 = 0;
            while (i < size) {
                int i3 = cieVar.i(i);
                i2 += xbe.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += xbe.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            hme hmeVar = (hme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += xbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cie) {
            cie cieVar = (cie) list;
            int i2 = 0;
            while (i < size) {
                i2 += xbe.b(cieVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += xbe.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hme) {
            hme hmeVar = (hme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        xhe xheVar = (xhe) obj;
        cue cueVar = xheVar.zzc;
        cue cueVar2 = ((xhe) obj2).zzc;
        cue cueVar3 = cue.f;
        if (!cueVar3.equals(cueVar2)) {
            if (cueVar3.equals(cueVar)) {
                int i = cueVar.a + cueVar2.a;
                int[] copyOf = Arrays.copyOf(cueVar.b, i);
                System.arraycopy(cueVar2.b, 0, copyOf, cueVar.a, cueVar2.a);
                Object[] copyOf2 = Arrays.copyOf(cueVar.c, i);
                System.arraycopy(cueVar2.c, 0, copyOf2, cueVar.a, cueVar2.a);
                cueVar = new cue(i, copyOf, copyOf2, true);
            } else {
                cueVar.getClass();
                if (!cueVar2.equals(cueVar3)) {
                    if (cueVar.e) {
                        int i2 = cueVar.a + cueVar2.a;
                        cueVar.e(i2);
                        System.arraycopy(cueVar2.b, 0, cueVar.b, cueVar.a, cueVar2.a);
                        System.arraycopy(cueVar2.c, 0, cueVar.c, cueVar.a, cueVar2.a);
                        cueVar.a = i2;
                    } else {
                        bbd.b();
                        return;
                    }
                }
            }
        }
        xheVar.zzc = cueVar;
    }

    public static void p(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = xbeVar.c;
            byte[] bArr = xbeVar.b;
            if (!(list instanceof o8e)) {
                int i3 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    xbeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = xbeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            xbeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new in2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    xbeVar.o(i << 3);
                    int i8 = xbeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        xbeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new in2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            rfc.e();
        }
    }

    public static void q(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof uce)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }

    public static void r(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        i3 += xbe.c(cieVar.i(i4));
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        xbeVar.k(cieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    xbeVar.j(i, cieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += xbe.c(((Integer) list.get(i6)).intValue());
                }
                xbeVar.o(i5);
                while (i2 < list.size()) {
                    xbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    xbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        cieVar.i(i4);
                        i3 += 4;
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        xbeVar.g(cieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    xbeVar.f(i, cieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                xbeVar.o(i5);
                while (i2 < list.size()) {
                    xbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    xbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof hme)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }

    public static void u(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof ffe)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }

    public static void v(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        i3 += xbe.c(cieVar.i(i4));
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        xbeVar.k(cieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    xbeVar.j(i, cieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += xbe.c(((Integer) list.get(i6)).intValue());
                }
                xbeVar.o(i5);
                while (i2 < list.size()) {
                    xbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    xbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof hme)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xbe.c(((Long) list.get(i4)).longValue());
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }

    public static void x(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            int i2 = 0;
            if (list instanceof cie) {
                cie cieVar = (cie) list;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < cieVar.c; i4++) {
                        cieVar.i(i4);
                        i3 += 4;
                    }
                    xbeVar.o(i3);
                    while (i2 < cieVar.c) {
                        xbeVar.g(cieVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < cieVar.c) {
                    xbeVar.f(i, cieVar.i(i2));
                    i2++;
                }
            } else if (z) {
                xbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                xbeVar.o(i5);
                while (i2 < list.size()) {
                    xbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    xbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, u89 u89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xbe xbeVar = (xbe) u89Var.b;
            if (!(list instanceof hme)) {
                int i2 = 0;
                if (z) {
                    xbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xbeVar.o(i3);
                    while (i2 < list.size()) {
                        xbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rfc.e();
        }
    }
}
