package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class nme implements doe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final v4e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final djd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public nme(int[] iArr, Object[] objArr, int i, int i2, v4e v4eVar, int[] iArr2, int i3, int i4, djd djdVar, mpd mpdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = djdVar;
        this.e = v4eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ffe) {
            return ((ffe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) pse.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) pse.g(obj, j2)).longValue();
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
            StringBuilder l = pvb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, fq6 fq6Var) {
        o(obj, bArr, i, i2, 0, fq6Var);
    }

    @Override
    public final boolean b(ffe ffeVar, ffe ffeVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(ffeVar, ffeVar2, i)) {
                            break;
                        } else {
                            yhc yhcVar = pse.c;
                            if (Double.doubleToLongBits(yhcVar.k(ffeVar, j2)) != Double.doubleToLongBits(yhcVar.k(ffeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(ffeVar, ffeVar2, i)) {
                            break;
                        } else {
                            yhc yhcVar2 = pse.c;
                            if (Float.floatToIntBits(yhcVar2.p(ffeVar, j2)) != Float.floatToIntBits(yhcVar2.p(ffeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(ffeVar, ffeVar2, i) && pse.f(ffeVar, j2) == pse.f(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(ffeVar, ffeVar2, i) && pse.f(ffeVar, j2) == pse.f(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(ffeVar, ffeVar2, i) && pse.f(ffeVar, j2) == pse.f(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(ffeVar, ffeVar2, i)) {
                            break;
                        } else {
                            yhc yhcVar3 = pse.c;
                            if (yhcVar3.x(ffeVar, j2) != yhcVar3.x(ffeVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(ffeVar, ffeVar2, i) && roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(ffeVar, ffeVar2, i) && roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(ffeVar, ffeVar2, i) && roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(ffeVar, ffeVar2, i) && pse.f(ffeVar, j2) == pse.f(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(ffeVar, ffeVar2, i) && pse.e(ffeVar, j2) == pse.e(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(ffeVar, ffeVar2, i) && pse.f(ffeVar, j2) == pse.f(ffeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(ffeVar, ffeVar2, i) && roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2))) {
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
                        e = roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2));
                        break;
                    case 50:
                        e = roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2));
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
                        if (pse.e(ffeVar, j3) == pse.e(ffeVar2, j3) && roe.e(pse.g(ffeVar, j2), pse.g(ffeVar2, j2))) {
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
            } else if (ffeVar.zzc.equals(ffeVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int c(defpackage.ffe r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nme.c(ffe):int");
    }

    @Override
    public final boolean d(Object obj) {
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
                                if (r == 50 && !((tke) pse.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    lec.d();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).d(pse.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) pse.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        doe v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.d(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(pse.g(obj, s & 1048575))) {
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
    public final int e(defpackage.ffe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nme.e(ffe):int");
    }

    @Override
    public final void f(Object obj, crd crdVar) {
        int i;
        int i2;
        nme nmeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = nmeVar.a;
            if (i4 < iArr.length) {
                int s = nmeVar.s(i4);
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
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).h(i7, Double.doubleToRawLongBits(pse.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).f(i7, Float.floatToRawIntBits(pse.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            byte x = pse.c.x(obj, j2);
                            f9e f9eVar = (f9e) crdVar.a;
                            f9eVar.o(i7 << 3);
                            int i10 = f9eVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    f9eVar.b[i10] = x;
                                    f9eVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new rm2(i10, f9eVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((f9e) crdVar.a).l(i7, (String) object);
                                break;
                            } else {
                                ((f9e) crdVar.a).e(i7, (c8e) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            crdVar.g(i7, unsafe.getObject(obj, j2), nmeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).e(i7, (c8e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            ((f9e) crdVar.a).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((f9e) crdVar.a).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((f9e) crdVar.a).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (nmeVar.l(obj, i4, i6, i5, i)) {
                            crdVar.e(i7, unsafe.getObject(obj, j2), nmeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        roe.q(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 19:
                        roe.u(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 20:
                        roe.w(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 21:
                        roe.d(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 22:
                        roe.v(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 23:
                        roe.t(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 24:
                        roe.s(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 25:
                        roe.p(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        djd djdVar = roe.a;
                        if (list != null && !list.isEmpty()) {
                            f9e f9eVar2 = (f9e) crdVar.a;
                            if (list instanceof jie) {
                                jie jieVar = (jie) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = jieVar.zza();
                                    if (zza instanceof String) {
                                        f9eVar2.l(i13, (String) zza);
                                    } else {
                                        f9eVar2.e(i13, (c8e) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    f9eVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        doe v = nmeVar.v(i4);
                        djd djdVar2 = roe.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                crdVar.g(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        djd djdVar3 = roe.a;
                        if (list3 != null && !list3.isEmpty()) {
                            crdVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((f9e) crdVar.a).e(i18, (c8e) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        roe.c(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 30:
                        roe.r(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 31:
                        roe.x(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 32:
                        roe.y(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 33:
                        roe.a(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 34:
                        roe.b(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, false);
                        break;
                    case 35:
                        roe.q(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 36:
                        roe.u(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 37:
                        roe.w(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 38:
                        roe.d(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 39:
                        roe.v(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 40:
                        roe.t(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 41:
                        roe.s(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 42:
                        roe.p(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 43:
                        roe.c(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 44:
                        roe.r(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 45:
                        roe.x(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 46:
                        roe.y(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 47:
                        roe.a(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 48:
                        roe.b(iArr[i4], (List) unsafe.getObject(obj, j2), crdVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        doe v2 = nmeVar.v(i4);
                        djd djdVar4 = roe.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                crdVar.e(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            nmeVar.w(i4).getClass();
                            lec.d();
                            return;
                        }
                        break;
                    case 51:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).h(i7, Double.doubleToRawLongBits(((Double) pse.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).f(i7, Float.floatToRawIntBits(((Float) pse.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (nmeVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) pse.g(obj, j2)).booleanValue();
                            f9e f9eVar3 = (f9e) crdVar.a;
                            f9eVar3.o(i7 << 3);
                            int i22 = f9eVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                f9eVar3.b[i22] = booleanValue;
                                f9eVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new rm2(i22, f9eVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (nmeVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((f9e) crdVar.a).l(i7, (String) object2);
                                break;
                            } else {
                                ((f9e) crdVar.a).e(i7, (c8e) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (nmeVar.n(i7, i4, obj)) {
                            crdVar.g(i7, unsafe.getObject(obj, j2), nmeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).e(i7, (c8e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (nmeVar.n(i7, i4, obj)) {
                            ((f9e) crdVar.a).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (nmeVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((f9e) crdVar.a).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (nmeVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((f9e) crdVar.a).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (nmeVar.n(i7, i4, obj)) {
                            crdVar.e(i7, unsafe.getObject(obj, j2), nmeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                nmeVar = this;
            } else {
                ((ffe) obj).zzc.d(crdVar);
                return;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            doe v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    ffe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                ffe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i8d.f(this.a[i], obj2);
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
            doe v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    ffe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                pse.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                ffe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i8d.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        pse.h(obj, j2, pse.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(ffe ffeVar, ffe ffeVar2, int i) {
        if (k(i, ffeVar) == k(i, ffeVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nme.k(int, java.lang.Object):boolean");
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
        if (pse.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.fq6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nme.o(java.lang.Object, byte[], int, int, int, fq6):int");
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

    public final b4e u(int i) {
        return (b4e) this.b[((i / 3) << 1) + 1];
    }

    public final doe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        doe doeVar = (doe) objArr[i2];
        if (doeVar != null) {
            return doeVar;
        }
        doe a = lne.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        doe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        ffe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        doe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        ffe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final ffe zze() {
        return (ffe) ((ffe) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof ffe) {
                ffe ffeVar = (ffe) obj;
                ffeVar.l();
                ffeVar.zza = 0;
                ffeVar.j();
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
                                    f5e f5eVar = (f5e) ((dge) pse.g(obj, j2));
                                    if (!f5eVar.a) {
                                        break;
                                    } else {
                                        f5eVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((tke) object).a = false;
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
                    kre kreVar = ((ffe) obj).zzc;
                    if (kreVar.e) {
                        kreVar.e = false;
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
                                yhc yhcVar = pse.c;
                                yhcVar.v(obj3, j2, yhcVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                yhc yhcVar2 = pse.c;
                                yhcVar2.w(obj3, j2, yhcVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.c.a.putLong(obj3, j2, pse.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.c.a.putLong(obj3, j2, pse.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.c.a.putLong(obj3, j2, pse.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                yhc yhcVar3 = pse.c;
                                yhcVar3.s(obj3, j2, yhcVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.i(obj3, j2, pse.g(obj2, j2));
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
                                pse.i(obj3, j2, pse.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.c.a.putLong(obj3, j2, pse.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                pse.h(obj3, j2, pse.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                pse.c.a.putLong(obj3, j2, pse.f(obj2, j2));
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
                            dge dgeVar = (dge) pse.g(obj, j2);
                            dge dgeVar2 = (dge) pse.g(obj2, j2);
                            int size = dgeVar.size();
                            int size2 = dgeVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((f5e) dgeVar).a) {
                                    dgeVar = dgeVar.zzd(size2 + size);
                                }
                                dgeVar.addAll(dgeVar2);
                            }
                            if (size > 0) {
                                dgeVar2 = dgeVar;
                            }
                            pse.i(obj, j2, dgeVar2);
                            break;
                        case 50:
                            djd djdVar = roe.a;
                            pse.i(obj, j2, mpd.a(pse.g(obj, j2), pse.g(obj2, j2)));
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
                                pse.i(obj, j2, pse.g(obj2, j2));
                                pse.h(obj, iArr[i + 2] & 1048575, i3);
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
                                pse.i(obj, j2, pse.g(obj2, j2));
                                pse.h(obj, iArr[i + 2] & 1048575, i3);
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
                    roe.o(obj, obj2);
                    return;
                }
            }
        } else {
            eg6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
