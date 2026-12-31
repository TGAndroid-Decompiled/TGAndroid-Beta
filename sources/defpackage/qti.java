package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class qti implements yti {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final oqi c;
    public final int[] d;
    public final int e;
    public final dti f;
    public final iui g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 6));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public qti(int[] iArr, Object[] objArr, oqi oqiVar, int[] iArr2, int i2, dti dtiVar, iui iuiVar, tri triVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = dtiVar;
        this.g = iuiVar;
        this.c = oqiVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof asi) {
            return ((asi) obj).g();
        }
        return true;
    }

    public static defpackage.qti j(defpackage.xti r30, defpackage.dti r31, defpackage.iui r32, defpackage.tri r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qti.j(xti, dti, iui, tri):qti");
    }

    public static int k(long j, Object obj) {
        return ((Integer) lui.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) lui.g(obj, j)).longValue();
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
            StringBuilder o = loa.o("Field ", str, " for ", name, " not found. Known fields are ");
            o.append(arrays);
            throw new RuntimeException(o.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qti.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(asi asiVar, asi asiVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(asiVar, asiVar2, i2)) {
                            break;
                        } else {
                            dhf dhfVar = lui.c;
                            if (Double.doubleToLongBits(dhfVar.k(asiVar, j)) != Double.doubleToLongBits(dhfVar.k(asiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(asiVar, asiVar2, i2)) {
                            break;
                        } else {
                            dhf dhfVar2 = lui.c;
                            if (Float.floatToIntBits(dhfVar2.p(asiVar, j)) != Float.floatToIntBits(dhfVar2.p(asiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(asiVar, asiVar2, i2) && lui.f(asiVar, j) == lui.f(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(asiVar, asiVar2, i2) && lui.f(asiVar, j) == lui.f(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(asiVar, asiVar2, i2) && lui.f(asiVar, j) == lui.f(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(asiVar, asiVar2, i2)) {
                            break;
                        } else {
                            dhf dhfVar3 = lui.c;
                            if (dhfVar3.x(asiVar, j) != dhfVar3.x(asiVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(asiVar, asiVar2, i2) && zti.e(lui.g(asiVar, j), lui.g(asiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(asiVar, asiVar2, i2) && zti.e(lui.g(asiVar, j), lui.g(asiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(asiVar, asiVar2, i2) && zti.e(lui.g(asiVar, j), lui.g(asiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(asiVar, asiVar2, i2) && lui.f(asiVar, j) == lui.f(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(asiVar, asiVar2, i2) && lui.e(asiVar, j) == lui.e(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(asiVar, asiVar2, i2) && lui.f(asiVar, j) == lui.f(asiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(asiVar, asiVar2, i2) && zti.e(lui.g(asiVar, j), lui.g(asiVar2, j))) {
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
                        e = zti.e(lui.g(asiVar, j), lui.g(asiVar2, j));
                        break;
                    case 50:
                        e = zti.e(lui.g(asiVar, j), lui.g(asiVar2, j));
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
                        if (lui.e(asiVar, j2) == lui.e(asiVar2, j2) && zti.e(lui.g(asiVar, j), lui.g(asiVar2, j))) {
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
                if (asiVar.zzc.equals(asiVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, Object obj2) {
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
                                dhf dhfVar = lui.c;
                                dhfVar.v(obj3, j, dhfVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                dhf dhfVar2 = lui.c;
                                dhfVar2.w(obj3, j, dhfVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.c.a.putLong(obj3, j, lui.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.c.a.putLong(obj3, j, lui.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.c.a.putLong(obj3, j, lui.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                dhf dhfVar3 = lui.c;
                                dhfVar3.s(obj3, j, dhfVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.i(obj3, j, lui.g(obj2, j));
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
                                lui.i(obj3, j, lui.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.c.a.putLong(obj3, j, lui.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lui.h(obj3, j, lui.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                lui.c.a.putLong(obj3, j, lui.f(obj2, j));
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
                            Class cls = zti.a;
                            Object g = lui.g(obj, j);
                            Object g2 = lui.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                v8f.e();
                                return;
                            }
                            v8f.e();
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
                                lui.i(obj, j, lui.g(obj2, j));
                                lui.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                lui.i(obj, j, lui.g(obj2, j));
                                lui.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    zti.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            qf6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final void d(Object obj, w6b w6bVar) {
        int i2;
        qti qtiVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = qtiVar.a;
            if (i4 < iArr.length) {
                int m = qtiVar.m(i4);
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
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).f(i7, Double.doubleToRawLongBits(lui.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).d(i7, Float.floatToRawIntBits(lui.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            mri mriVar = (mri) w6bVar.b;
                            mriVar.j(i7 << 3);
                            if (i10 >= 0) {
                                mriVar.j(i10);
                                break;
                            } else {
                                mriVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = lui.c.x(obj, j);
                            mri mriVar2 = (mri) w6bVar.b;
                            mriVar2.j(i7 << 3);
                            mriVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((mri) w6bVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((mri) w6bVar.b).c(i7, (cri) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            w6bVar.p(i7, unsafe.getObject(obj, j), qtiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).c(i7, (cri) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            mri mriVar3 = (mri) w6bVar.b;
                            mriVar3.j(i7 << 3);
                            mriVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            mri mriVar4 = (mri) w6bVar.b;
                            mriVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                mriVar4.j(i12);
                                break;
                            } else {
                                mriVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            ((mri) w6bVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            mri mriVar5 = (mri) w6bVar.b;
                            mriVar5.j(i7 << 3);
                            mriVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((mri) w6bVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (qtiVar.v(obj, i4, i6, i5, i2)) {
                            w6bVar.k(i7, unsafe.getObject(obj, j), qtiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        zti.q(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        zti.u(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        zti.w(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        zti.d(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        zti.v(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        zti.t(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        zti.s(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        zti.p(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = zti.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            mri mriVar6 = (mri) w6bVar.b;
                            if (list instanceof xsi) {
                                xsi xsiVar = (xsi) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = xsiVar.b(i16);
                                    if (b instanceof String) {
                                        mriVar6.h(i15, (String) b);
                                    } else {
                                        mriVar6.c(i15, (cri) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    mriVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        yti o = qtiVar.o(i4);
                        Class cls2 = zti.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                w6bVar.p(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = zti.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            w6bVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((mri) w6bVar.b).c(i20, (cri) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        zti.c(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        zti.r(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        zti.x(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        zti.y(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        zti.a(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        zti.b(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        zti.q(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        zti.u(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        zti.w(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        zti.d(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        zti.v(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        zti.t(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        zti.s(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        zti.p(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        zti.c(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        zti.r(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        zti.x(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        zti.y(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        zti.a(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        zti.b(iArr[i4], (List) unsafe.getObject(obj, j), w6bVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        yti o2 = qtiVar.o(i4);
                        Class cls4 = zti.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                w6bVar.k(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            qtiVar.b[(i4 / 3) << 1].getClass();
                            v8f.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).f(i7, Double.doubleToRawLongBits(((Double) lui.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).d(i7, Float.floatToRawIntBits(((Float) lui.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (qtiVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            mri mriVar7 = (mri) w6bVar.b;
                            mriVar7.j(i7 << 3);
                            if (k >= 0) {
                                mriVar7.j(k);
                            } else {
                                mriVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (qtiVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) lui.g(obj, j)).booleanValue();
                            mri mriVar8 = (mri) w6bVar.b;
                            mriVar8.j(i7 << 3);
                            mriVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (qtiVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((mri) w6bVar.b).h(i7, (String) object2);
                            } else {
                                ((mri) w6bVar.b).c(i7, (cri) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (qtiVar.i(i7, i4, obj)) {
                            w6bVar.p(i7, unsafe.getObject(obj, j), qtiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).c(i7, (cri) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (qtiVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            mri mriVar9 = (mri) w6bVar.b;
                            mriVar9.j(i7 << 3);
                            mriVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (qtiVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            mri mriVar10 = (mri) w6bVar.b;
                            mriVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                mriVar10.j(k3);
                            } else {
                                mriVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (qtiVar.i(i7, i4, obj)) {
                            ((mri) w6bVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (qtiVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            mri mriVar11 = (mri) w6bVar.b;
                            mriVar11.j(i7 << 3);
                            mriVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (qtiVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((mri) w6bVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (qtiVar.i(i7, i4, obj)) {
                            w6bVar.k(i7, unsafe.getObject(obj, j), qtiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                qtiVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                qtiVar.g.getClass();
                hui huiVar = ((asi) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.asi r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qti.e(asi):int");
    }

    @Override
    public final int f(defpackage.asi r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qti.f(asi):int");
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
                                    lui.g(obj, m & 1048575).getClass();
                                    v8f.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(lui.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) lui.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        yti o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(lui.g(obj, m & 1048575))) {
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
        if (lui.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final yti o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        yti ytiVar = (yti) objArr[i3];
        if (ytiVar != null) {
            return ytiVar;
        }
        yti a = vti.c.a((Class) objArr[i3 + 1]);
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
            yti o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    asi zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                asi zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        scg.e(this.a[i2], obj2);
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
            yti o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    asi zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                lui.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                asi zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        scg.e(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        lui.h(obj, j, lui.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(asi asiVar, asi asiVar2, int i2) {
        if (u(i2, asiVar) == u(i2, asiVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qti.u(int, java.lang.Object):boolean");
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
    public final asi zzc() {
        return (asi) ((asi) this.c).h(4, null);
    }
}
