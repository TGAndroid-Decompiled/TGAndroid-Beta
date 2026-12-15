package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class roe implements hqe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final z6e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final ild i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public roe(int[] iArr, Object[] objArr, int i, int i2, z6e z6eVar, int[] iArr2, int i3, int i4, ild ildVar, qrd qrdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = ildVar;
        this.e = z6eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof jhe) {
            return ((jhe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) tue.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) tue.g(obj, j2)).longValue();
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
            StringBuilder l = c4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, fs6 fs6Var) {
        o(obj, bArr, i, i2, 0, fs6Var);
    }

    @Override
    public final boolean b(jhe jheVar, jhe jheVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar = tue.c;
                            if (Double.doubleToLongBits(bkcVar.k(jheVar, j2)) != Double.doubleToLongBits(bkcVar.k(jheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar2 = tue.c;
                            if (Float.floatToIntBits(bkcVar2.p(jheVar, j2)) != Float.floatToIntBits(bkcVar2.p(jheVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(jheVar, jheVar2, i)) {
                            break;
                        } else {
                            bkc bkcVar3 = tue.c;
                            if (bkcVar3.x(jheVar, j2) != bkcVar3.x(jheVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(jheVar, jheVar2, i) && tue.e(jheVar, j2) == tue.e(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(jheVar, jheVar2, i) && tue.f(jheVar, j2) == tue.f(jheVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(jheVar, jheVar2, i) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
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
                        e = vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2));
                        break;
                    case 50:
                        e = vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2));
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
                        if (tue.e(jheVar, j3) == tue.e(jheVar2, j3) && vqe.e(tue.g(jheVar, j2), tue.g(jheVar2, j2))) {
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
            } else if (jheVar.zzc.equals(jheVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int c(defpackage.jhe r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.c(jhe):int");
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
                                if (r == 50 && !((xme) tue.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    gfc.e();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).d(tue.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) tue.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        hqe v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(tue.g(obj, s & 1048575))) {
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
    public final int e(defpackage.jhe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.e(jhe):int");
    }

    @Override
    public final void f(Object obj, o89 o89Var) {
        int i;
        int i2;
        roe roeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = roeVar.a;
            if (i4 < iArr.length) {
                int s = roeVar.s(i4);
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
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).h(i7, Double.doubleToRawLongBits(tue.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).f(i7, Float.floatToRawIntBits(tue.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            byte x = tue.c.x(obj, j2);
                            jbe jbeVar = (jbe) o89Var.b;
                            jbeVar.o(i7 << 3);
                            int i10 = jbeVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    jbeVar.b[i10] = x;
                                    jbeVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new in2(i10, jbeVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((jbe) o89Var.b).l(i7, (String) object);
                                break;
                            } else {
                                ((jbe) o89Var.b).e(i7, (gae) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            o89Var.D(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).e(i7, (gae) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            ((jbe) o89Var.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((jbe) o89Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((jbe) o89Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (roeVar.l(obj, i4, i6, i5, i)) {
                            o89Var.C(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        vqe.q(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 19:
                        vqe.u(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 20:
                        vqe.w(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 21:
                        vqe.d(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 22:
                        vqe.v(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 23:
                        vqe.t(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 24:
                        vqe.s(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 25:
                        vqe.p(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        ild ildVar = vqe.a;
                        if (list != null && !list.isEmpty()) {
                            jbe jbeVar2 = (jbe) o89Var.b;
                            if (list instanceof nke) {
                                nke nkeVar = (nke) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = nkeVar.zza();
                                    if (zza instanceof String) {
                                        jbeVar2.l(i13, (String) zza);
                                    } else {
                                        jbeVar2.e(i13, (gae) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    jbeVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        hqe v = roeVar.v(i4);
                        ild ildVar2 = vqe.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                o89Var.D(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        ild ildVar3 = vqe.a;
                        if (list3 != null && !list3.isEmpty()) {
                            o89Var.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((jbe) o89Var.b).e(i18, (gae) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        vqe.c(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 30:
                        vqe.r(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 31:
                        vqe.x(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 32:
                        vqe.y(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 33:
                        vqe.a(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 34:
                        vqe.b(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, false);
                        break;
                    case 35:
                        vqe.q(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 36:
                        vqe.u(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 37:
                        vqe.w(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 38:
                        vqe.d(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 39:
                        vqe.v(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 40:
                        vqe.t(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 41:
                        vqe.s(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 42:
                        vqe.p(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 43:
                        vqe.c(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 44:
                        vqe.r(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 45:
                        vqe.x(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 46:
                        vqe.y(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 47:
                        vqe.a(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 48:
                        vqe.b(iArr[i4], (List) unsafe.getObject(obj, j2), o89Var, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        hqe v2 = roeVar.v(i4);
                        ild ildVar4 = vqe.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                o89Var.C(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            roeVar.w(i4).getClass();
                            gfc.e();
                            return;
                        }
                        break;
                    case 51:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).h(i7, Double.doubleToRawLongBits(((Double) tue.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).f(i7, Float.floatToRawIntBits(((Float) tue.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (roeVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) tue.g(obj, j2)).booleanValue();
                            jbe jbeVar3 = (jbe) o89Var.b;
                            jbeVar3.o(i7 << 3);
                            int i22 = jbeVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                jbeVar3.b[i22] = booleanValue;
                                jbeVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new in2(i22, jbeVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (roeVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((jbe) o89Var.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((jbe) o89Var.b).e(i7, (gae) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (roeVar.n(i7, i4, obj)) {
                            o89Var.D(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).e(i7, (gae) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (roeVar.n(i7, i4, obj)) {
                            ((jbe) o89Var.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (roeVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((jbe) o89Var.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (roeVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((jbe) o89Var.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (roeVar.n(i7, i4, obj)) {
                            o89Var.C(i7, unsafe.getObject(obj, j2), roeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                roeVar = this;
            } else {
                ((jhe) obj).zzc.d(o89Var);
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
            hqe v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    jhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                jhe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        eqf.c(this.a[i], obj2);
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
            hqe v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    jhe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                tue.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                jhe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        eqf.c(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        tue.h(obj, j2, tue.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(jhe jheVar, jhe jheVar2, int i) {
        if (k(i, jheVar) == k(i, jheVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.k(int, java.lang.Object):boolean");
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
        if (tue.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.fs6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roe.o(java.lang.Object, byte[], int, int, int, fs6):int");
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

    public final f6e u(int i) {
        return (f6e) this.b[((i / 3) << 1) + 1];
    }

    public final hqe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        hqe hqeVar = (hqe) objArr[i2];
        if (hqeVar != null) {
            return hqeVar;
        }
        hqe a = ppe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        hqe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        jhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        hqe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        jhe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final jhe zze() {
        return (jhe) ((jhe) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof jhe) {
                jhe jheVar = (jhe) obj;
                jheVar.l();
                jheVar.zza = 0;
                jheVar.j();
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
                                    j7e j7eVar = (j7e) ((hie) tue.g(obj, j2));
                                    if (!j7eVar.a) {
                                        break;
                                    } else {
                                        j7eVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((xme) object).a = false;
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
                    ote oteVar = ((jhe) obj).zzc;
                    if (oteVar.e) {
                        oteVar.e = false;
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
                                bkc bkcVar = tue.c;
                                bkcVar.v(obj3, j2, bkcVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bkc bkcVar2 = tue.c;
                                bkcVar2.w(obj3, j2, bkcVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bkc bkcVar3 = tue.c;
                                bkcVar3.s(obj3, j2, bkcVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.i(obj3, j2, tue.g(obj2, j2));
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
                                tue.i(obj3, j2, tue.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tue.h(obj3, j2, tue.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                tue.c.a.putLong(obj3, j2, tue.f(obj2, j2));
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
                            hie hieVar = (hie) tue.g(obj, j2);
                            hie hieVar2 = (hie) tue.g(obj2, j2);
                            int size = hieVar.size();
                            int size2 = hieVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((j7e) hieVar).a) {
                                    hieVar = hieVar.zzd(size2 + size);
                                }
                                hieVar.addAll(hieVar2);
                            }
                            if (size > 0) {
                                hieVar2 = hieVar;
                            }
                            tue.i(obj, j2, hieVar2);
                            break;
                        case 50:
                            ild ildVar = vqe.a;
                            tue.i(obj, j2, qrd.a(tue.g(obj, j2), tue.g(obj2, j2)));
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
                                tue.i(obj, j2, tue.g(obj2, j2));
                                tue.h(obj, iArr[i + 2] & 1048575, i3);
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
                                tue.i(obj, j2, tue.g(obj2, j2));
                                tue.h(obj, iArr[i + 2] & 1048575, i3);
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
                    vqe.o(obj, obj2);
                    return;
                }
            }
        } else {
            ei6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
