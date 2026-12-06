package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class ntf implements vtf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final lqf c;
    public final int[] d;
    public final int e;
    public final atf f;
    public final fuf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public ntf(int[] iArr, Object[] objArr, lqf lqfVar, int[] iArr2, int i2, atf atfVar, fuf fufVar, qrf qrfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = atfVar;
        this.g = fufVar;
        this.c = lqfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof xrf) {
            return ((xrf) obj).g();
        }
        return true;
    }

    public static defpackage.ntf j(defpackage.utf r30, defpackage.atf r31, defpackage.fuf r32, defpackage.qrf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntf.j(utf, atf, fuf, qrf):ntf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) iuf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) iuf.g(obj, j)).longValue();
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
            StringBuilder l = pvb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(xrf xrfVar, xrf xrfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(xrfVar, xrfVar2, i2)) {
                            break;
                        } else {
                            yhc yhcVar = iuf.c;
                            if (Double.doubleToLongBits(yhcVar.k(xrfVar, j)) != Double.doubleToLongBits(yhcVar.k(xrfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(xrfVar, xrfVar2, i2)) {
                            break;
                        } else {
                            yhc yhcVar2 = iuf.c;
                            if (Float.floatToIntBits(yhcVar2.p(xrfVar, j)) != Float.floatToIntBits(yhcVar2.p(xrfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(xrfVar, xrfVar2, i2) && iuf.f(xrfVar, j) == iuf.f(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(xrfVar, xrfVar2, i2) && iuf.f(xrfVar, j) == iuf.f(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(xrfVar, xrfVar2, i2) && iuf.f(xrfVar, j) == iuf.f(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(xrfVar, xrfVar2, i2)) {
                            break;
                        } else {
                            yhc yhcVar3 = iuf.c;
                            if (yhcVar3.x(xrfVar, j) != yhcVar3.x(xrfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(xrfVar, xrfVar2, i2) && wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(xrfVar, xrfVar2, i2) && wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(xrfVar, xrfVar2, i2) && wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(xrfVar, xrfVar2, i2) && iuf.f(xrfVar, j) == iuf.f(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(xrfVar, xrfVar2, i2) && iuf.e(xrfVar, j) == iuf.e(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(xrfVar, xrfVar2, i2) && iuf.f(xrfVar, j) == iuf.f(xrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(xrfVar, xrfVar2, i2) && wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j))) {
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
                        e = wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j));
                        break;
                    case 50:
                        e = wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j));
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
                        if (iuf.e(xrfVar, j2) == iuf.e(xrfVar2, j2) && wtf.e(iuf.g(xrfVar, j), iuf.g(xrfVar2, j))) {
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
                if (xrfVar.zzc.equals(xrfVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, crd crdVar) {
        int i2;
        ntf ntfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ntfVar.a;
            if (i4 < iArr.length) {
                int m = ntfVar.m(i4);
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
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).f(i7, Double.doubleToRawLongBits(iuf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).d(i7, Float.floatToRawIntBits(iuf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            jrf jrfVar = (jrf) crdVar.a;
                            jrfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                jrfVar.j(i10);
                                break;
                            } else {
                                jrfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = iuf.c.x(obj, j);
                            jrf jrfVar2 = (jrf) crdVar.a;
                            jrfVar2.j(i7 << 3);
                            jrfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((jrf) crdVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((jrf) crdVar.a).c(i7, (zqf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            crdVar.f(i7, unsafe.getObject(obj, j), ntfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).c(i7, (zqf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            jrf jrfVar3 = (jrf) crdVar.a;
                            jrfVar3.j(i7 << 3);
                            jrfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            jrf jrfVar4 = (jrf) crdVar.a;
                            jrfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                jrfVar4.j(i12);
                                break;
                            } else {
                                jrfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            ((jrf) crdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            jrf jrfVar5 = (jrf) crdVar.a;
                            jrfVar5.j(i7 << 3);
                            jrfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((jrf) crdVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (ntfVar.v(obj, i4, i6, i5, i2)) {
                            crdVar.d(i7, unsafe.getObject(obj, j), ntfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        wtf.q(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        wtf.u(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        wtf.w(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        wtf.d(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        wtf.v(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        wtf.t(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        wtf.s(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        wtf.p(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = wtf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            jrf jrfVar6 = (jrf) crdVar.a;
                            if (list instanceof usf) {
                                usf usfVar = (usf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = usfVar.b(i16);
                                    if (b instanceof String) {
                                        jrfVar6.h(i15, (String) b);
                                    } else {
                                        jrfVar6.c(i15, (zqf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    jrfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        vtf o = ntfVar.o(i4);
                        Class cls2 = wtf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                crdVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = wtf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            crdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((jrf) crdVar.a).c(i20, (zqf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        wtf.c(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        wtf.r(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        wtf.x(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        wtf.y(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        wtf.a(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        wtf.b(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        wtf.q(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        wtf.u(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        wtf.w(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        wtf.d(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        wtf.v(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        wtf.t(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        wtf.s(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        wtf.p(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        wtf.c(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        wtf.r(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        wtf.x(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        wtf.y(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        wtf.a(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        wtf.b(iArr[i4], (List) unsafe.getObject(obj, j), crdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        vtf o2 = ntfVar.o(i4);
                        Class cls4 = wtf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                crdVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            ntfVar.b[(i4 / 3) << 1].getClass();
                            lec.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).f(i7, Double.doubleToRawLongBits(((Double) iuf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).d(i7, Float.floatToRawIntBits(((Float) iuf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (ntfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            jrf jrfVar7 = (jrf) crdVar.a;
                            jrfVar7.j(i7 << 3);
                            if (k >= 0) {
                                jrfVar7.j(k);
                            } else {
                                jrfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (ntfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) iuf.g(obj, j)).booleanValue();
                            jrf jrfVar8 = (jrf) crdVar.a;
                            jrfVar8.j(i7 << 3);
                            jrfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (ntfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((jrf) crdVar.a).h(i7, (String) object2);
                            } else {
                                ((jrf) crdVar.a).c(i7, (zqf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (ntfVar.i(i7, i4, obj)) {
                            crdVar.f(i7, unsafe.getObject(obj, j), ntfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).c(i7, (zqf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (ntfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            jrf jrfVar9 = (jrf) crdVar.a;
                            jrfVar9.j(i7 << 3);
                            jrfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (ntfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            jrf jrfVar10 = (jrf) crdVar.a;
                            jrfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                jrfVar10.j(k3);
                            } else {
                                jrfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (ntfVar.i(i7, i4, obj)) {
                            ((jrf) crdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (ntfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            jrf jrfVar11 = (jrf) crdVar.a;
                            jrfVar11.j(i7 << 3);
                            jrfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (ntfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((jrf) crdVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (ntfVar.i(i7, i4, obj)) {
                            crdVar.d(i7, unsafe.getObject(obj, j), ntfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                ntfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                ntfVar.g.getClass();
                euf eufVar = ((xrf) obj).zzc;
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
                                yhc yhcVar = iuf.c;
                                yhcVar.v(obj3, j, yhcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                yhc yhcVar2 = iuf.c;
                                yhcVar2.w(obj3, j, yhcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.c.a.putLong(obj3, j, iuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.c.a.putLong(obj3, j, iuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.c.a.putLong(obj3, j, iuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                yhc yhcVar3 = iuf.c;
                                yhcVar3.s(obj3, j, yhcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.i(obj3, j, iuf.g(obj2, j));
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
                                iuf.i(obj3, j, iuf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.c.a.putLong(obj3, j, iuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iuf.h(obj3, j, iuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                iuf.c.a.putLong(obj3, j, iuf.f(obj2, j));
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
                            Class cls = wtf.a;
                            Object g = iuf.g(obj, j);
                            Object g2 = iuf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                lec.d();
                                return;
                            }
                            lec.d();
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
                                iuf.i(obj, j, iuf.g(obj2, j));
                                iuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                iuf.i(obj, j, iuf.g(obj2, j));
                                iuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    wtf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            eg6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int e(defpackage.xrf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntf.e(xrf):int");
    }

    @Override
    public final int f(defpackage.xrf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntf.f(xrf):int");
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
                                    iuf.g(obj, m & 1048575).getClass();
                                    lec.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(iuf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) iuf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        vtf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(iuf.g(obj, m & 1048575))) {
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
        if (iuf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final vtf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        vtf vtfVar = (vtf) objArr[i3];
        if (vtfVar != null) {
            return vtfVar;
        }
        vtf a = stf.c.a((Class) objArr[i3 + 1]);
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
            vtf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    xrf zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                xrf zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        i8d.f(this.a[i2], obj2);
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
            vtf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    xrf zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                iuf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                xrf zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        i8d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        iuf.h(obj, j, iuf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(xrf xrfVar, xrf xrfVar2, int i2) {
        if (u(i2, xrfVar) == u(i2, xrfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntf.u(int, java.lang.Object):boolean");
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
    public final xrf zzc() {
        return (xrf) ((xrf) this.c).h(4, null);
    }
}
