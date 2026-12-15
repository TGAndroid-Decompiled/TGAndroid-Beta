package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class dpe implements tqe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final l7e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final tld i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public dpe(int[] iArr, Object[] objArr, int i, int i2, l7e l7eVar, int[] iArr2, int i3, int i4, tld tldVar, csd csdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = tldVar;
        this.e = l7eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof vhe) {
            return ((vhe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) fve.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) fve.g(obj, j2)).longValue();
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
            StringBuilder l = l4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, is6 is6Var) {
        o(obj, bArr, i, i2, 0, is6Var);
    }

    @Override
    public final boolean b(vhe vheVar, vhe vheVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(vheVar, vheVar2, i)) {
                            break;
                        } else {
                            kkc kkcVar = fve.c;
                            if (Double.doubleToLongBits(kkcVar.k(vheVar, j2)) != Double.doubleToLongBits(kkcVar.k(vheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(vheVar, vheVar2, i)) {
                            break;
                        } else {
                            kkc kkcVar2 = fve.c;
                            if (Float.floatToIntBits(kkcVar2.p(vheVar, j2)) != Float.floatToIntBits(kkcVar2.p(vheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(vheVar, vheVar2, i) && fve.f(vheVar, j2) == fve.f(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(vheVar, vheVar2, i) && fve.f(vheVar, j2) == fve.f(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(vheVar, vheVar2, i) && fve.f(vheVar, j2) == fve.f(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(vheVar, vheVar2, i)) {
                            break;
                        } else {
                            kkc kkcVar3 = fve.c;
                            if (kkcVar3.x(vheVar, j2) != kkcVar3.x(vheVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(vheVar, vheVar2, i) && hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(vheVar, vheVar2, i) && hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(vheVar, vheVar2, i) && hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(vheVar, vheVar2, i) && fve.f(vheVar, j2) == fve.f(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(vheVar, vheVar2, i) && fve.e(vheVar, j2) == fve.e(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(vheVar, vheVar2, i) && fve.f(vheVar, j2) == fve.f(vheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(vheVar, vheVar2, i) && hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2))) {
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
                        e = hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2));
                        break;
                    case 50:
                        e = hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2));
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
                        if (fve.e(vheVar, j3) == fve.e(vheVar2, j3) && hre.e(fve.g(vheVar, j2), fve.g(vheVar2, j2))) {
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
            } else if (vheVar.zzc.equals(vheVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int c(defpackage.vhe r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.c(vhe):int");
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
                                if (r == 50 && !((jne) fve.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    pfc.e();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).d(fve.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) fve.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        tqe v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(fve.g(obj, s & 1048575))) {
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
    public final int e(defpackage.vhe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.e(vhe):int");
    }

    @Override
    public final void f(Object obj, s89 s89Var) {
        int i;
        int i2;
        dpe dpeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = dpeVar.a;
            if (i4 < iArr.length) {
                int s = dpeVar.s(i4);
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
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).h(i7, Double.doubleToRawLongBits(fve.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).f(i7, Float.floatToRawIntBits(fve.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            byte x = fve.c.x(obj, j2);
                            vbe vbeVar = (vbe) s89Var.b;
                            vbeVar.o(i7 << 3);
                            int i10 = vbeVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    vbeVar.b[i10] = x;
                                    vbeVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new in2(i10, vbeVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((vbe) s89Var.b).l(i7, (String) object);
                                break;
                            } else {
                                ((vbe) s89Var.b).e(i7, (sae) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            s89Var.D(i7, unsafe.getObject(obj, j2), dpeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).e(i7, (sae) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            ((vbe) s89Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((vbe) s89Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((vbe) s89Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (dpeVar.l(obj, i4, i6, i5, i)) {
                            s89Var.C(i7, unsafe.getObject(obj, j2), dpeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        hre.q(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 19:
                        hre.u(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 20:
                        hre.w(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 21:
                        hre.d(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 22:
                        hre.v(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 23:
                        hre.t(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 24:
                        hre.s(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 25:
                        hre.p(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        tld tldVar = hre.a;
                        if (list != null && !list.isEmpty()) {
                            vbe vbeVar2 = (vbe) s89Var.b;
                            if (list instanceof zke) {
                                zke zkeVar = (zke) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = zkeVar.zza();
                                    if (zza instanceof String) {
                                        vbeVar2.l(i13, (String) zza);
                                    } else {
                                        vbeVar2.e(i13, (sae) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    vbeVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        tqe v = dpeVar.v(i4);
                        tld tldVar2 = hre.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                s89Var.D(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        tld tldVar3 = hre.a;
                        if (list3 != null && !list3.isEmpty()) {
                            s89Var.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((vbe) s89Var.b).e(i18, (sae) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        hre.c(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 30:
                        hre.r(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 31:
                        hre.x(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 32:
                        hre.y(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 33:
                        hre.a(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 34:
                        hre.b(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, false);
                        break;
                    case 35:
                        hre.q(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 36:
                        hre.u(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 37:
                        hre.w(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 38:
                        hre.d(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 39:
                        hre.v(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 40:
                        hre.t(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 41:
                        hre.s(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 42:
                        hre.p(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 43:
                        hre.c(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 44:
                        hre.r(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 45:
                        hre.x(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 46:
                        hre.y(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 47:
                        hre.a(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 48:
                        hre.b(iArr[i4], (List) unsafe.getObject(obj, j2), s89Var, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        tqe v2 = dpeVar.v(i4);
                        tld tldVar4 = hre.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                s89Var.C(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            dpeVar.w(i4).getClass();
                            pfc.e();
                            return;
                        }
                        break;
                    case 51:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).h(i7, Double.doubleToRawLongBits(((Double) fve.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).f(i7, Float.floatToRawIntBits(((Float) fve.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (dpeVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) fve.g(obj, j2)).booleanValue();
                            vbe vbeVar3 = (vbe) s89Var.b;
                            vbeVar3.o(i7 << 3);
                            int i22 = vbeVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                vbeVar3.b[i22] = booleanValue;
                                vbeVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new in2(i22, vbeVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (dpeVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((vbe) s89Var.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((vbe) s89Var.b).e(i7, (sae) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (dpeVar.n(i7, i4, obj)) {
                            s89Var.D(i7, unsafe.getObject(obj, j2), dpeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).e(i7, (sae) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (dpeVar.n(i7, i4, obj)) {
                            ((vbe) s89Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (dpeVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((vbe) s89Var.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (dpeVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((vbe) s89Var.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (dpeVar.n(i7, i4, obj)) {
                            s89Var.C(i7, unsafe.getObject(obj, j2), dpeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                dpeVar = this;
            } else {
                ((vhe) obj).zzc.d(s89Var);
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
            tqe v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    vhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                vhe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        qqf.c(this.a[i], obj2);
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
            tqe v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    vhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                fve.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                vhe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        qqf.c(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        fve.h(obj, j2, fve.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(vhe vheVar, vhe vheVar2, int i) {
        if (k(i, vheVar) == k(i, vheVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.k(int, java.lang.Object):boolean");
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
        if (fve.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.is6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.o(java.lang.Object, byte[], int, int, int, is6):int");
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

    public final r6e u(int i) {
        return (r6e) this.b[((i / 3) << 1) + 1];
    }

    public final tqe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        tqe tqeVar = (tqe) objArr[i2];
        if (tqeVar != null) {
            return tqeVar;
        }
        tqe a = bqe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        tqe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        vhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        tqe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        vhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final vhe zze() {
        return (vhe) ((vhe) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof vhe) {
                vhe vheVar = (vhe) obj;
                vheVar.l();
                vheVar.zza = 0;
                vheVar.j();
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
                                    v7e v7eVar = (v7e) ((tie) fve.g(obj, j2));
                                    if (!v7eVar.a) {
                                        break;
                                    } else {
                                        v7eVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((jne) object).a = false;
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
                    aue aueVar = ((vhe) obj).zzc;
                    if (aueVar.e) {
                        aueVar.e = false;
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
                                kkc kkcVar = fve.c;
                                kkcVar.v(obj3, j2, kkcVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                kkc kkcVar2 = fve.c;
                                kkcVar2.w(obj3, j2, kkcVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.c.a.putLong(obj3, j2, fve.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.c.a.putLong(obj3, j2, fve.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.c.a.putLong(obj3, j2, fve.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                kkc kkcVar3 = fve.c;
                                kkcVar3.s(obj3, j2, kkcVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.i(obj3, j2, fve.g(obj2, j2));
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
                                fve.i(obj3, j2, fve.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.c.a.putLong(obj3, j2, fve.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                fve.h(obj3, j2, fve.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                fve.c.a.putLong(obj3, j2, fve.f(obj2, j2));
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
                            tie tieVar = (tie) fve.g(obj, j2);
                            tie tieVar2 = (tie) fve.g(obj2, j2);
                            int size = tieVar.size();
                            int size2 = tieVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((v7e) tieVar).a) {
                                    tieVar = tieVar.zzd(size2 + size);
                                }
                                tieVar.addAll(tieVar2);
                            }
                            if (size > 0) {
                                tieVar2 = tieVar;
                            }
                            fve.i(obj, j2, tieVar2);
                            break;
                        case 50:
                            tld tldVar = hre.a;
                            fve.i(obj, j2, csd.a(fve.g(obj, j2), fve.g(obj2, j2)));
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
                                fve.i(obj, j2, fve.g(obj2, j2));
                                fve.h(obj, iArr[i + 2] & 1048575, i3);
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
                                fve.i(obj, j2, fve.g(obj2, j2));
                                fve.h(obj, iArr[i + 2] & 1048575, i3);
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
                    hre.o(obj, obj2);
                    return;
                }
            }
        } else {
            hi6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
