package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class guf implements ouf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final erf c;
    public final int[] d;
    public final int e;
    public final ttf f;
    public final yuf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public guf(int[] iArr, Object[] objArr, erf erfVar, int[] iArr2, int i2, ttf ttfVar, yuf yufVar, jsf jsfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = ttfVar;
        this.g = yufVar;
        this.c = erfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof qsf) {
            return ((qsf) obj).g();
        }
        return true;
    }

    public static defpackage.guf j(defpackage.nuf r30, defpackage.ttf r31, defpackage.yuf r32, defpackage.jsf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guf.j(nuf, ttf, yuf, jsf):guf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) bvf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) bvf.g(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder l = kwb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(qsf qsfVar, qsf qsfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(qsfVar, qsfVar2, i2)) {
                            break;
                        } else {
                            sic sicVar = bvf.c;
                            if (Double.doubleToLongBits(sicVar.k(qsfVar, j)) != Double.doubleToLongBits(sicVar.k(qsfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(qsfVar, qsfVar2, i2)) {
                            break;
                        } else {
                            sic sicVar2 = bvf.c;
                            if (Float.floatToIntBits(sicVar2.p(qsfVar, j)) != Float.floatToIntBits(sicVar2.p(qsfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(qsfVar, qsfVar2, i2) && bvf.f(qsfVar, j) == bvf.f(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(qsfVar, qsfVar2, i2) && bvf.f(qsfVar, j) == bvf.f(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(qsfVar, qsfVar2, i2) && bvf.f(qsfVar, j) == bvf.f(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(qsfVar, qsfVar2, i2)) {
                            break;
                        } else {
                            sic sicVar3 = bvf.c;
                            if (sicVar3.x(qsfVar, j) != sicVar3.x(qsfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(qsfVar, qsfVar2, i2) && puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(qsfVar, qsfVar2, i2) && puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(qsfVar, qsfVar2, i2) && puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(qsfVar, qsfVar2, i2) && bvf.f(qsfVar, j) == bvf.f(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(qsfVar, qsfVar2, i2) && bvf.e(qsfVar, j) == bvf.e(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(qsfVar, qsfVar2, i2) && bvf.f(qsfVar, j) == bvf.f(qsfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(qsfVar, qsfVar2, i2) && puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j))) {
                            continue;
                            i2 += 3;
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
                        e = puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j));
                        break;
                    case 50:
                        e = puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (bvf.e(qsfVar, j2) == bvf.e(qsfVar2, j2) && puf.e(bvf.g(qsfVar, j), bvf.g(qsfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    default:
                        i2 += 3;
                }
                if (e) {
                    i2 += 3;
                }
            } else {
                this.g.getClass();
                if (qsfVar.zzc.equals(qsfVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, ehd ehdVar) {
        int i2;
        guf gufVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = gufVar.a;
            if (i4 < iArr.length) {
                int m = gufVar.m(i4);
                int l = l(m);
                int i7 = iArr[i4];
                Unsafe unsafe = i;
                if (l <= 17) {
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
                    i2 = 1 << (i8 >>> 20);
                } else {
                    i2 = 0;
                }
                long j = m & i3;
                switch (l) {
                    case 0:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).f(i7, Double.doubleToRawLongBits(bvf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).d(i7, Float.floatToRawIntBits(bvf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            csf csfVar = (csf) ehdVar.b;
                            csfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                csfVar.j(i10);
                                break;
                            } else {
                                csfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = bvf.c.x(obj, j);
                            csf csfVar2 = (csf) ehdVar.b;
                            csfVar2.j(i7 << 3);
                            csfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((csf) ehdVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((csf) ehdVar.b).c(i7, (srf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ehdVar.g(i7, unsafe.getObject(obj, j), gufVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).c(i7, (srf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            csf csfVar3 = (csf) ehdVar.b;
                            csfVar3.j(i7 << 3);
                            csfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            csf csfVar4 = (csf) ehdVar.b;
                            csfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                csfVar4.j(i12);
                                break;
                            } else {
                                csfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ((csf) ehdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            csf csfVar5 = (csf) ehdVar.b;
                            csfVar5.j(i7 << 3);
                            csfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((csf) ehdVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (gufVar.v(obj, i4, i6, i5, i2)) {
                            ehdVar.d(i7, unsafe.getObject(obj, j), gufVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        puf.q(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        puf.u(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        puf.w(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        puf.d(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        puf.v(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        puf.t(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        puf.s(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        puf.p(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = puf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            csf csfVar6 = (csf) ehdVar.b;
                            if (list instanceof ntf) {
                                ntf ntfVar = (ntf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = ntfVar.b(i16);
                                    if (b instanceof String) {
                                        csfVar6.h(i15, (String) b);
                                    } else {
                                        csfVar6.c(i15, (srf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    csfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        ouf o = gufVar.o(i4);
                        Class cls2 = puf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                ehdVar.g(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = puf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            ehdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((csf) ehdVar.b).c(i20, (srf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        puf.c(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        puf.r(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        puf.x(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        puf.y(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        puf.a(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        puf.b(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        puf.q(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        puf.u(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        puf.w(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        puf.d(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        puf.v(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        puf.t(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        puf.s(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        puf.p(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        puf.c(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        puf.r(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        puf.x(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        puf.y(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        puf.a(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        puf.b(iArr[i4], (List) unsafe.getObject(obj, j), ehdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        ouf o2 = gufVar.o(i4);
                        Class cls4 = puf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                ehdVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            gufVar.b[(i4 / 3) << 1].getClass();
                            ffc.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).f(i7, Double.doubleToRawLongBits(((Double) bvf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).d(i7, Float.floatToRawIntBits(((Float) bvf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (gufVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            csf csfVar7 = (csf) ehdVar.b;
                            csfVar7.j(i7 << 3);
                            if (k >= 0) {
                                csfVar7.j(k);
                            } else {
                                csfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (gufVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) bvf.g(obj, j)).booleanValue();
                            csf csfVar8 = (csf) ehdVar.b;
                            csfVar8.j(i7 << 3);
                            csfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (gufVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((csf) ehdVar.b).h(i7, (String) object2);
                            } else {
                                ((csf) ehdVar.b).c(i7, (srf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (gufVar.i(i7, i4, obj)) {
                            ehdVar.g(i7, unsafe.getObject(obj, j), gufVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).c(i7, (srf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (gufVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            csf csfVar9 = (csf) ehdVar.b;
                            csfVar9.j(i7 << 3);
                            csfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (gufVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            csf csfVar10 = (csf) ehdVar.b;
                            csfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                csfVar10.j(k3);
                            } else {
                                csfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (gufVar.i(i7, i4, obj)) {
                            ((csf) ehdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (gufVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            csf csfVar11 = (csf) ehdVar.b;
                            csfVar11.j(i7 << 3);
                            csfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (gufVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((csf) ehdVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (gufVar.i(i7, i4, obj)) {
                            ehdVar.d(i7, unsafe.getObject(obj, j), gufVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                gufVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                gufVar.g.getClass();
                xuf xufVar = ((qsf) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final void d(Object obj, Object obj2) {
        Object obj3;
        if (h(obj)) {
            obj2.getClass();
            int i2 = 0;
            while (true) {
                int[] iArr = this.a;
                if (i2 < iArr.length) {
                    int m = m(i2);
                    int i3 = m & 1048575;
                    int l = l(m);
                    int i4 = iArr[i2];
                    long j = i3;
                    switch (l) {
                        case 0:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                sic sicVar = bvf.c;
                                sicVar.v(obj3, j, sicVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                sic sicVar2 = bvf.c;
                                sicVar2.w(obj3, j, sicVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.c.a.putLong(obj3, j, bvf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.c.a.putLong(obj3, j, bvf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.c.a.putLong(obj3, j, bvf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                sic sicVar3 = bvf.c;
                                sicVar3.s(obj3, j, sicVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.i(obj3, j, bvf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            q(i2, obj3, obj2);
                            continue;
                            i2 += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.i(obj3, j, bvf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.c.a.putLong(obj3, j, bvf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                bvf.h(obj3, j, bvf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                bvf.c.a.putLong(obj3, j, bvf.f(obj2, j));
                                s(i2, obj3);
                                continue;
                                i2 += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            q(i2, obj, obj2);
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
                            this.f.b(j, obj, obj2);
                            break;
                        case 50:
                            Class cls = puf.a;
                            Object g = bvf.g(obj, j);
                            Object g2 = bvf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                ffc.d();
                                return;
                            }
                            ffc.d();
                            return;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (i(i4, i2, obj2)) {
                                bvf.i(obj, j, bvf.g(obj2, j));
                                bvf.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 60:
                            r(i2, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (i(i4, i2, obj2)) {
                                bvf.i(obj, j, bvf.g(obj2, j));
                                bvf.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 68:
                            r(i2, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                } else {
                    puf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            jh6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int e(defpackage.qsf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guf.e(qsf):int");
    }

    @Override
    public final int f(defpackage.qsf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guf.f(qsf):int");
    }

    @Override
    public final boolean g(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.e) {
            int i8 = this.d[i6];
            int[] iArr = this.a;
            int i9 = iArr[i8];
            int m = m(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = i.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m) == 0 || v(obj, i3, i2, i4, i12)) {
                int l = l(m);
                if (l != 9 && l != 17) {
                    if (l != 27) {
                        if (l != 60 && l != 68) {
                            if (l != 49) {
                                if (l == 50) {
                                    bvf.g(obj, m & 1048575).getClass();
                                    ffc.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(bvf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) bvf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ouf o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.g(list.get(i14))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(bvf.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (bvf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final ouf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        ouf oufVar = (ouf) objArr[i3];
        if (oufVar != null) {
            return oufVar;
        }
        ouf a = luf.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (!u(i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            ouf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    qsf zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                qsf zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        c9d.f(this.a[i2], obj2);
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (!i(i3, i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            ouf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    qsf zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                bvf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                qsf zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        c9d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        bvf.h(obj, j, bvf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(qsf qsfVar, qsf qsfVar2, int i2) {
        if (u(i2, qsfVar) == u(i2, qsfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guf.u(int, java.lang.Object):boolean");
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return u(i2, obj);
        }
        if ((i4 & i5) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final qsf zzc() {
        return (qsf) ((qsf) this.c).h(4, null);
    }
}
