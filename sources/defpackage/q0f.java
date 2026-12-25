package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class q0f implements g2f {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zie e;
    public final int[] f;
    public final int g;
    public final int h;
    public final i6d i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public q0f(int[] iArr, Object[] objArr, int i, int i2, zie zieVar, int[] iArr2, int i3, int i4, i6d i6dVar, uud uudVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = i6dVar;
        this.e = zieVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof jte) {
            return ((jte) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) s6f.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) s6f.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder m = bxb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, mkd mkdVar) {
        int i;
        int i2;
        q0f q0fVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = q0fVar.a;
            if (i4 < iArr.length) {
                int s = q0fVar.s(i4);
                int r = r(s);
                int i7 = iArr[i4];
                Unsafe unsafe = k;
                if (r <= 17) {
                    int i8 = iArr[i4 + 2];
                    int i9 = i8 & i3;
                    if (i9 != i6) {
                        if (i9 == i3) {
                            i5 = 0;
                        } else {
                            i5 = unsafe.getInt(obj, i9);
                        }
                        i6 = i9;
                    }
                    i = 1 << (i8 >>> 20);
                } else {
                    i = 0;
                }
                long j2 = s & i3;
                switch (r) {
                    case 0:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).h(i7, Double.doubleToRawLongBits(s6f.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).f(i7, Float.floatToRawIntBits(s6f.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            byte x = s6f.c.x(obj, j2);
                            jne jneVar = (jne) mkdVar.b;
                            jneVar.o(i7 << 3);
                            int i10 = jneVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    jneVar.b[i10] = x;
                                    jneVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new lp2(i10, jneVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((jne) mkdVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((jne) mkdVar.b).e(i7, (gme) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            mkdVar.j(i7, unsafe.getObject(obj, j2), q0fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).e(i7, (gme) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            ((jne) mkdVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((jne) mkdVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((jne) mkdVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (q0fVar.l(obj, i4, i6, i5, i)) {
                            mkdVar.g(i7, unsafe.getObject(obj, j2), q0fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        u2f.q(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 19:
                        u2f.u(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 20:
                        u2f.w(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 21:
                        u2f.d(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 22:
                        u2f.v(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 23:
                        u2f.t(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 24:
                        u2f.s(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 25:
                        u2f.p(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        i6d i6dVar = u2f.a;
                        if (list != null && !list.isEmpty()) {
                            jne jneVar2 = (jne) mkdVar.b;
                            if (list instanceof nwe) {
                                nwe nweVar = (nwe) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = nweVar.zza();
                                    if (zza instanceof String) {
                                        jneVar2.l(i13, (String) zza);
                                    } else {
                                        jneVar2.e(i13, (gme) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    jneVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        g2f v = q0fVar.v(i4);
                        i6d i6dVar2 = u2f.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                mkdVar.j(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        i6d i6dVar3 = u2f.a;
                        if (list3 != null && !list3.isEmpty()) {
                            mkdVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((jne) mkdVar.b).e(i18, (gme) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        u2f.c(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 30:
                        u2f.r(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 31:
                        u2f.x(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 32:
                        u2f.y(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 33:
                        u2f.a(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 34:
                        u2f.b(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, false);
                        break;
                    case 35:
                        u2f.q(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 36:
                        u2f.u(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 37:
                        u2f.w(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 38:
                        u2f.d(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 39:
                        u2f.v(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 40:
                        u2f.t(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 41:
                        u2f.s(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 42:
                        u2f.p(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 43:
                        u2f.c(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 44:
                        u2f.r(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 45:
                        u2f.x(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 46:
                        u2f.y(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 47:
                        u2f.a(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 48:
                        u2f.b(iArr[i4], (List) unsafe.getObject(obj, j2), mkdVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        g2f v2 = q0fVar.v(i4);
                        i6d i6dVar4 = u2f.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                mkdVar.g(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            q0fVar.w(i4).getClass();
                            qac.n();
                            return;
                        }
                        break;
                    case 51:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).h(i7, Double.doubleToRawLongBits(((Double) s6f.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).f(i7, Float.floatToRawIntBits(((Float) s6f.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q0fVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) s6f.g(obj, j2)).booleanValue();
                            jne jneVar3 = (jne) mkdVar.b;
                            jneVar3.o(i7 << 3);
                            int i22 = jneVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                jneVar3.b[i22] = booleanValue;
                                jneVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new lp2(i22, jneVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (q0fVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((jne) mkdVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((jne) mkdVar.b).e(i7, (gme) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q0fVar.n(i7, i4, obj)) {
                            mkdVar.j(i7, unsafe.getObject(obj, j2), q0fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).e(i7, (gme) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q0fVar.n(i7, i4, obj)) {
                            ((jne) mkdVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q0fVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((jne) mkdVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q0fVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((jne) mkdVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q0fVar.n(i7, i4, obj)) {
                            mkdVar.g(i7, unsafe.getObject(obj, j2), q0fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                q0fVar = this;
            } else {
                ((jte) obj).zzc.d(mkdVar);
                return;
            }
        }
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, az6 az6Var) {
        o(obj, bArr, i, i2, 0, az6Var);
    }

    @Override
    public final boolean c(jte jteVar, jte jteVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(jteVar, jteVar2, i)) {
                            break;
                        } else {
                            duc ducVar = s6f.c;
                            if (Double.doubleToLongBits(ducVar.k(jteVar, j2)) != Double.doubleToLongBits(ducVar.k(jteVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(jteVar, jteVar2, i)) {
                            break;
                        } else {
                            duc ducVar2 = s6f.c;
                            if (Float.floatToIntBits(ducVar2.p(jteVar, j2)) != Float.floatToIntBits(ducVar2.p(jteVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(jteVar, jteVar2, i) && s6f.f(jteVar, j2) == s6f.f(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(jteVar, jteVar2, i) && s6f.f(jteVar, j2) == s6f.f(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(jteVar, jteVar2, i) && s6f.f(jteVar, j2) == s6f.f(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(jteVar, jteVar2, i)) {
                            break;
                        } else {
                            duc ducVar3 = s6f.c;
                            if (ducVar3.x(jteVar, j2) != ducVar3.x(jteVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(jteVar, jteVar2, i) && u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(jteVar, jteVar2, i) && u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(jteVar, jteVar2, i) && u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(jteVar, jteVar2, i) && s6f.f(jteVar, j2) == s6f.f(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(jteVar, jteVar2, i) && s6f.e(jteVar, j2) == s6f.e(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(jteVar, jteVar2, i) && s6f.f(jteVar, j2) == s6f.f(jteVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(jteVar, jteVar2, i) && u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        e = u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2));
                        break;
                    case 50:
                        e = u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j3 = iArr[i + 2] & 1048575;
                        if (s6f.e(jteVar, j3) == s6f.e(jteVar2, j3) && u2f.e(s6f.g(jteVar, j2), s6f.g(jteVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (jteVar.zzc.equals(jteVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.jte r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0f.d(jte):int");
    }

    @Override
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r != 9 && r != 17) {
                    if (r != 27) {
                        if (r != 60 && r != 68) {
                            if (r != 49) {
                                if (r == 50 && !((wye) s6f.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    qac.n();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(s6f.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) s6f.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        g2f v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.e(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(s6f.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f(defpackage.jte r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0f.f(jte):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            g2f v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    jte zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                jte zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        pod.f(this.a[i], obj2);
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!n(i2, i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            g2f v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    jte zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                s6f.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                jte zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        pod.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        s6f.h(obj, j2, s6f.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(jte jteVar, jte jteVar2, int i) {
        if (k(i, jteVar) == k(i, jteVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0f.k(int, java.lang.Object):boolean");
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return k(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean n(int i, int i2, Object obj) {
        if (s6f.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.az6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0f.o(java.lang.Object, byte[], int, int, int, az6):int");
    }

    public final int q(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final fie u(int i) {
        return (fie) this.b[((i / 3) << 1) + 1];
    }

    public final g2f v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        g2f g2fVar = (g2f) objArr[i2];
        if (g2fVar != null) {
            return g2fVar;
        }
        g2f a = o1f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        g2f v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        jte zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        g2f v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        jte zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final jte zze() {
        return (jte) ((jte) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof jte) {
                jte jteVar = (jte) obj;
                jteVar.l();
                jteVar.zza = 0;
                jteVar.j();
            }
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = 1048575 & s;
                    int r = r(s);
                    long j2 = i2;
                    Unsafe unsafe = k;
                    if (r != 9) {
                        if (r != 60 && r != 68) {
                            switch (r) {
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                case 49:
                                    jje jjeVar = (jje) ((hue) s6f.g(obj, j2));
                                    if (!jjeVar.a) {
                                        break;
                                    } else {
                                        jjeVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((wye) object).a = false;
                                        unsafe.putObject(obj, j2, object);
                                        break;
                                    }
                            }
                        } else if (n(iArr[i], i, obj)) {
                            v(i).zzf(unsafe.getObject(obj, j2));
                        }
                        i += 3;
                    }
                    if (k(i, obj)) {
                        v(i).zzf(unsafe.getObject(obj, j2));
                    }
                    i += 3;
                } else {
                    this.i.getClass();
                    n5f n5fVar = ((jte) obj).zzc;
                    if (n5fVar.e) {
                        n5fVar.e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (m(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = s & 1048575;
                    int r = r(s);
                    int i3 = iArr[i];
                    long j2 = i2;
                    switch (r) {
                        case 0:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                duc ducVar = s6f.c;
                                ducVar.v(obj3, j2, ducVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                duc ducVar2 = s6f.c;
                                ducVar2.w(obj3, j2, ducVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.c.a.putLong(obj3, j2, s6f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.c.a.putLong(obj3, j2, s6f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.c.a.putLong(obj3, j2, s6f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                duc ducVar3 = s6f.c;
                                ducVar3.s(obj3, j2, ducVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.i(obj3, j2, s6f.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            g(i, obj3, obj2);
                            continue;
                            i += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.i(obj3, j2, s6f.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.c.a.putLong(obj3, j2, s6f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                s6f.h(obj3, j2, s6f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                s6f.c.a.putLong(obj3, j2, s6f.f(obj2, j2));
                                i(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            g(i, obj, obj2);
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            hue hueVar = (hue) s6f.g(obj, j2);
                            hue hueVar2 = (hue) s6f.g(obj2, j2);
                            int size = hueVar.size();
                            int size2 = hueVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((jje) hueVar).a) {
                                    hueVar = hueVar.zzd(size2 + size);
                                }
                                hueVar.addAll(hueVar2);
                            }
                            if (size > 0) {
                                hueVar2 = hueVar;
                            }
                            s6f.i(obj, j2, hueVar2);
                            break;
                        case 50:
                            i6d i6dVar = u2f.a;
                            s6f.i(obj, j2, uud.a(s6f.g(obj, j2), s6f.g(obj2, j2)));
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (n(i3, i, obj2)) {
                                s6f.i(obj, j2, s6f.g(obj2, j2));
                                s6f.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 60:
                            h(i, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (n(i3, i, obj2)) {
                                s6f.i(obj, j2, s6f.g(obj2, j2));
                                s6f.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 68:
                            h(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    u2f.o(obj, obj2);
                    return;
                }
            }
        } else {
            to6.k("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
