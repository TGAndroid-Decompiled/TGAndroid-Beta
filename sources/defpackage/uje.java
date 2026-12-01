package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class uje implements kle {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final b2e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final kgd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public uje(int[] iArr, Object[] objArr, int i, int i2, b2e b2eVar, int[] iArr2, int i3, int i4, kgd kgdVar, smd smdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = kgdVar;
        this.e = b2eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof mce) {
            return ((mce) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) wpe.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) wpe.g(obj, j2)).longValue();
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
            StringBuilder m = psb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, uo6 uo6Var) {
        o(obj, bArr, i, i2, 0, uo6Var);
    }

    @Override
    public final boolean b(mce mceVar, mce mceVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(mceVar, mceVar2, i)) {
                            break;
                        } else {
                            hfc hfcVar = wpe.c;
                            if (Double.doubleToLongBits(hfcVar.k(mceVar, j2)) != Double.doubleToLongBits(hfcVar.k(mceVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(mceVar, mceVar2, i)) {
                            break;
                        } else {
                            hfc hfcVar2 = wpe.c;
                            if (Float.floatToIntBits(hfcVar2.p(mceVar, j2)) != Float.floatToIntBits(hfcVar2.p(mceVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(mceVar, mceVar2, i) && wpe.f(mceVar, j2) == wpe.f(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(mceVar, mceVar2, i) && wpe.f(mceVar, j2) == wpe.f(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(mceVar, mceVar2, i) && wpe.f(mceVar, j2) == wpe.f(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(mceVar, mceVar2, i)) {
                            break;
                        } else {
                            hfc hfcVar3 = wpe.c;
                            if (hfcVar3.x(mceVar, j2) != hfcVar3.x(mceVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(mceVar, mceVar2, i) && yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(mceVar, mceVar2, i) && yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(mceVar, mceVar2, i) && yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(mceVar, mceVar2, i) && wpe.f(mceVar, j2) == wpe.f(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(mceVar, mceVar2, i) && wpe.e(mceVar, j2) == wpe.e(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(mceVar, mceVar2, i) && wpe.f(mceVar, j2) == wpe.f(mceVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(mceVar, mceVar2, i) && yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2))) {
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
                        e = yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2));
                        break;
                    case 50:
                        e = yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2));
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
                        if (wpe.e(mceVar, j3) == wpe.e(mceVar2, j3) && yle.e(wpe.g(mceVar, j2), wpe.g(mceVar2, j2))) {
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
            } else if (mceVar.zzc.equals(mceVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, bc9 bc9Var) {
        int i;
        int i2;
        uje ujeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ujeVar.a;
            if (i4 < iArr.length) {
                int s = ujeVar.s(i4);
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
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).h(i7, Double.doubleToRawLongBits(wpe.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).f(i7, Float.floatToRawIntBits(wpe.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            byte x = wpe.c.x(obj, j2);
                            m6e m6eVar = (m6e) bc9Var.b;
                            m6eVar.o(i7 << 3);
                            int i10 = m6eVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    m6eVar.b[i10] = x;
                                    m6eVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new zl2(i10, m6eVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((m6e) bc9Var.b).l(i7, (String) object);
                                break;
                            } else {
                                ((m6e) bc9Var.b).e(i7, (j5e) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            bc9Var.M(i7, unsafe.getObject(obj, j2), ujeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).e(i7, (j5e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            ((m6e) bc9Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((m6e) bc9Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((m6e) bc9Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (ujeVar.l(obj, i4, i6, i5, i)) {
                            bc9Var.K(i7, unsafe.getObject(obj, j2), ujeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        yle.q(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 19:
                        yle.u(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 20:
                        yle.w(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 21:
                        yle.d(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 22:
                        yle.v(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 23:
                        yle.t(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 24:
                        yle.s(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 25:
                        yle.p(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        kgd kgdVar = yle.a;
                        if (list != null && !list.isEmpty()) {
                            m6e m6eVar2 = (m6e) bc9Var.b;
                            if (list instanceof qfe) {
                                qfe qfeVar = (qfe) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = qfeVar.zza();
                                    if (zza instanceof String) {
                                        m6eVar2.l(i13, (String) zza);
                                    } else {
                                        m6eVar2.e(i13, (j5e) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    m6eVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        kle v = ujeVar.v(i4);
                        kgd kgdVar2 = yle.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                bc9Var.M(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        kgd kgdVar3 = yle.a;
                        if (list3 != null && !list3.isEmpty()) {
                            bc9Var.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((m6e) bc9Var.b).e(i18, (j5e) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        yle.c(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 30:
                        yle.r(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 31:
                        yle.x(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 32:
                        yle.y(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 33:
                        yle.a(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 34:
                        yle.b(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, false);
                        break;
                    case 35:
                        yle.q(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 36:
                        yle.u(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 37:
                        yle.w(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 38:
                        yle.d(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 39:
                        yle.v(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 40:
                        yle.t(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 41:
                        yle.s(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 42:
                        yle.p(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 43:
                        yle.c(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 44:
                        yle.r(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 45:
                        yle.x(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 46:
                        yle.y(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 47:
                        yle.a(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 48:
                        yle.b(iArr[i4], (List) unsafe.getObject(obj, j2), bc9Var, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        kle v2 = ujeVar.v(i4);
                        kgd kgdVar4 = yle.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                bc9Var.K(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            ujeVar.w(i4).getClass();
                            nic.d();
                            return;
                        }
                        break;
                    case 51:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).h(i7, Double.doubleToRawLongBits(((Double) wpe.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).f(i7, Float.floatToRawIntBits(((Float) wpe.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (ujeVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) wpe.g(obj, j2)).booleanValue();
                            m6e m6eVar3 = (m6e) bc9Var.b;
                            m6eVar3.o(i7 << 3);
                            int i22 = m6eVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                m6eVar3.b[i22] = booleanValue;
                                m6eVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new zl2(i22, m6eVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (ujeVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((m6e) bc9Var.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((m6e) bc9Var.b).e(i7, (j5e) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (ujeVar.n(i7, i4, obj)) {
                            bc9Var.M(i7, unsafe.getObject(obj, j2), ujeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).e(i7, (j5e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (ujeVar.n(i7, i4, obj)) {
                            ((m6e) bc9Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (ujeVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((m6e) bc9Var.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (ujeVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((m6e) bc9Var.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (ujeVar.n(i7, i4, obj)) {
                            bc9Var.K(i7, unsafe.getObject(obj, j2), ujeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                ujeVar = this;
            } else {
                ((mce) obj).zzc.d(bc9Var);
                return;
            }
        }
    }

    @Override
    public final int d(defpackage.mce r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uje.d(mce):int");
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
                                if (r == 50 && !((aie) wpe.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    nic.d();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(wpe.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) wpe.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        kle v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(wpe.g(obj, s & 1048575))) {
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
    public final int f(defpackage.mce r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uje.f(mce):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            kle v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    mce zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                mce zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        u5d.f(this.a[i], obj2);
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
            kle v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    mce zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                wpe.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                mce zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        u5d.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        wpe.h(obj, j2, wpe.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(mce mceVar, mce mceVar2, int i) {
        if (k(i, mceVar) == k(i, mceVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uje.k(int, java.lang.Object):boolean");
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
        if (wpe.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.uo6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uje.o(java.lang.Object, byte[], int, int, int, uo6):int");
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

    public final h1e u(int i) {
        return (h1e) this.b[((i / 3) << 1) + 1];
    }

    public final kle v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        kle kleVar = (kle) objArr[i2];
        if (kleVar != null) {
            return kleVar;
        }
        kle a = ske.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        kle v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        mce zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        kle v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        mce zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final mce zze() {
        return (mce) ((mce) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof mce) {
                mce mceVar = (mce) obj;
                mceVar.l();
                mceVar.zza = 0;
                mceVar.j();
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
                                    l2e l2eVar = (l2e) ((kde) wpe.g(obj, j2));
                                    if (!l2eVar.a) {
                                        break;
                                    } else {
                                        l2eVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((aie) object).a = false;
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
                    roe roeVar = ((mce) obj).zzc;
                    if (roeVar.e) {
                        roeVar.e = false;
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
                                hfc hfcVar = wpe.c;
                                hfcVar.v(obj3, j2, hfcVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                hfc hfcVar2 = wpe.c;
                                hfcVar2.w(obj3, j2, hfcVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.c.a.putLong(obj3, j2, wpe.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.c.a.putLong(obj3, j2, wpe.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.c.a.putLong(obj3, j2, wpe.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                hfc hfcVar3 = wpe.c;
                                hfcVar3.s(obj3, j2, hfcVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.i(obj3, j2, wpe.g(obj2, j2));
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
                                wpe.i(obj3, j2, wpe.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.c.a.putLong(obj3, j2, wpe.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wpe.h(obj3, j2, wpe.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                wpe.c.a.putLong(obj3, j2, wpe.f(obj2, j2));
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
                            kde kdeVar = (kde) wpe.g(obj, j2);
                            kde kdeVar2 = (kde) wpe.g(obj2, j2);
                            int size = kdeVar.size();
                            int size2 = kdeVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((l2e) kdeVar).a) {
                                    kdeVar = kdeVar.zzd(size2 + size);
                                }
                                kdeVar.addAll(kdeVar2);
                            }
                            if (size > 0) {
                                kdeVar2 = kdeVar;
                            }
                            wpe.i(obj, j2, kdeVar2);
                            break;
                        case 50:
                            kgd kgdVar = yle.a;
                            wpe.i(obj, j2, smd.a(wpe.g(obj, j2), wpe.g(obj2, j2)));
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
                                wpe.i(obj, j2, wpe.g(obj2, j2));
                                wpe.h(obj, iArr[i + 2] & 1048575, i3);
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
                                wpe.i(obj, j2, wpe.g(obj2, j2));
                                wpe.h(obj, iArr[i + 2] & 1048575, i3);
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
                    yle.o(obj, obj2);
                    return;
                }
            }
        } else {
            te6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
