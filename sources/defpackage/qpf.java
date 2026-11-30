package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class qpf implements ypf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final omf c;
    public final int[] d;
    public final int e;
    public final dpf f;
    public final iqf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public qpf(int[] iArr, Object[] objArr, omf omfVar, int[] iArr2, int i2, dpf dpfVar, iqf iqfVar, tnf tnfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = dpfVar;
        this.g = iqfVar;
        this.c = omfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof aof) {
            return ((aof) obj).g();
        }
        return true;
    }

    public static defpackage.qpf j(defpackage.xpf r30, defpackage.dpf r31, defpackage.iqf r32, defpackage.tnf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.j(xpf, dpf, iqf, tnf):qpf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) lqf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) lqf.g(obj, j)).longValue();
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
            StringBuilder m = irb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(aof aofVar, aof aofVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(aofVar, aofVar2, i2)) {
                            break;
                        } else {
                            aec aecVar = lqf.c;
                            if (Double.doubleToLongBits(aecVar.k(aofVar, j)) != Double.doubleToLongBits(aecVar.k(aofVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(aofVar, aofVar2, i2)) {
                            break;
                        } else {
                            aec aecVar2 = lqf.c;
                            if (Float.floatToIntBits(aecVar2.p(aofVar, j)) != Float.floatToIntBits(aecVar2.p(aofVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(aofVar, aofVar2, i2) && lqf.f(aofVar, j) == lqf.f(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(aofVar, aofVar2, i2) && lqf.f(aofVar, j) == lqf.f(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(aofVar, aofVar2, i2) && lqf.f(aofVar, j) == lqf.f(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(aofVar, aofVar2, i2)) {
                            break;
                        } else {
                            aec aecVar3 = lqf.c;
                            if (aecVar3.x(aofVar, j) != aecVar3.x(aofVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(aofVar, aofVar2, i2) && zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(aofVar, aofVar2, i2) && zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(aofVar, aofVar2, i2) && zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(aofVar, aofVar2, i2) && lqf.f(aofVar, j) == lqf.f(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(aofVar, aofVar2, i2) && lqf.e(aofVar, j) == lqf.e(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(aofVar, aofVar2, i2) && lqf.f(aofVar, j) == lqf.f(aofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(aofVar, aofVar2, i2) && zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j))) {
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
                        e = zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j));
                        break;
                    case 50:
                        e = zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j));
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
                        if (lqf.e(aofVar, j2) == lqf.e(aofVar2, j2) && zpf.e(lqf.g(aofVar, j), lqf.g(aofVar2, j))) {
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
                if (aofVar.zzc.equals(aofVar2.zzc)) {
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
                                aec aecVar = lqf.c;
                                aecVar.v(obj3, j, aecVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                aec aecVar2 = lqf.c;
                                aecVar2.w(obj3, j, aecVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.c.a.putLong(obj3, j, lqf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.c.a.putLong(obj3, j, lqf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.c.a.putLong(obj3, j, lqf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                aec aecVar3 = lqf.c;
                                aecVar3.s(obj3, j, aecVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.i(obj3, j, lqf.g(obj2, j));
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
                                lqf.i(obj3, j, lqf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.c.a.putLong(obj3, j, lqf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                lqf.h(obj3, j, lqf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                lqf.c.a.putLong(obj3, j, lqf.f(obj2, j));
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
                            Class cls = zpf.a;
                            Object g = lqf.g(obj, j);
                            Object g2 = lqf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                fhc.d();
                                return;
                            }
                            fhc.d();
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
                                lqf.i(obj, j, lqf.g(obj2, j));
                                lqf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                lqf.i(obj, j, lqf.g(obj2, j));
                                lqf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    zpf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            wd6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.aof r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.d(aof):int");
    }

    @Override
    public final void e(Object obj, fge fgeVar) {
        int i2;
        qpf qpfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = qpfVar.a;
            if (i4 < iArr.length) {
                int m = qpfVar.m(i4);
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
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).f(i7, Double.doubleToRawLongBits(lqf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).d(i7, Float.floatToRawIntBits(lqf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            mnf mnfVar = (mnf) fgeVar.a;
                            mnfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                mnfVar.j(i10);
                                break;
                            } else {
                                mnfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = lqf.c.x(obj, j);
                            mnf mnfVar2 = (mnf) fgeVar.a;
                            mnfVar2.j(i7 << 3);
                            mnfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((mnf) fgeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((mnf) fgeVar.a).c(i7, (cnf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            fgeVar.f(i7, unsafe.getObject(obj, j), qpfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).c(i7, (cnf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            mnf mnfVar3 = (mnf) fgeVar.a;
                            mnfVar3.j(i7 << 3);
                            mnfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            mnf mnfVar4 = (mnf) fgeVar.a;
                            mnfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                mnfVar4.j(i12);
                                break;
                            } else {
                                mnfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            ((mnf) fgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            mnf mnfVar5 = (mnf) fgeVar.a;
                            mnfVar5.j(i7 << 3);
                            mnfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((mnf) fgeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (qpfVar.v(obj, i4, i6, i5, i2)) {
                            fgeVar.e(i7, unsafe.getObject(obj, j), qpfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        zpf.q(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        zpf.u(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        zpf.w(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        zpf.d(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        zpf.v(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        zpf.t(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        zpf.s(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        zpf.p(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = zpf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            mnf mnfVar6 = (mnf) fgeVar.a;
                            if (list instanceof xof) {
                                xof xofVar = (xof) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = xofVar.b(i16);
                                    if (b instanceof String) {
                                        mnfVar6.h(i15, (String) b);
                                    } else {
                                        mnfVar6.c(i15, (cnf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    mnfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        ypf o = qpfVar.o(i4);
                        Class cls2 = zpf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                fgeVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = zpf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            fgeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((mnf) fgeVar.a).c(i20, (cnf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        zpf.c(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        zpf.r(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        zpf.x(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        zpf.y(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        zpf.a(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        zpf.b(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        zpf.q(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        zpf.u(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        zpf.w(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        zpf.d(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        zpf.v(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        zpf.t(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        zpf.s(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        zpf.p(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        zpf.c(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        zpf.r(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        zpf.x(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        zpf.y(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        zpf.a(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        zpf.b(iArr[i4], (List) unsafe.getObject(obj, j), fgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        ypf o2 = qpfVar.o(i4);
                        Class cls4 = zpf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                fgeVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            qpfVar.b[(i4 / 3) << 1].getClass();
                            fhc.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).f(i7, Double.doubleToRawLongBits(((Double) lqf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).d(i7, Float.floatToRawIntBits(((Float) lqf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (qpfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            mnf mnfVar7 = (mnf) fgeVar.a;
                            mnfVar7.j(i7 << 3);
                            if (k >= 0) {
                                mnfVar7.j(k);
                            } else {
                                mnfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (qpfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) lqf.g(obj, j)).booleanValue();
                            mnf mnfVar8 = (mnf) fgeVar.a;
                            mnfVar8.j(i7 << 3);
                            mnfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (qpfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((mnf) fgeVar.a).h(i7, (String) object2);
                            } else {
                                ((mnf) fgeVar.a).c(i7, (cnf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (qpfVar.i(i7, i4, obj)) {
                            fgeVar.f(i7, unsafe.getObject(obj, j), qpfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).c(i7, (cnf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (qpfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            mnf mnfVar9 = (mnf) fgeVar.a;
                            mnfVar9.j(i7 << 3);
                            mnfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (qpfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            mnf mnfVar10 = (mnf) fgeVar.a;
                            mnfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                mnfVar10.j(k3);
                            } else {
                                mnfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (qpfVar.i(i7, i4, obj)) {
                            ((mnf) fgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (qpfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            mnf mnfVar11 = (mnf) fgeVar.a;
                            mnfVar11.j(i7 << 3);
                            mnfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (qpfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((mnf) fgeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (qpfVar.i(i7, i4, obj)) {
                            fgeVar.e(i7, unsafe.getObject(obj, j), qpfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                qpfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                qpfVar.g.getClass();
                hqf hqfVar = ((aof) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final int f(defpackage.aof r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.f(aof):int");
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
                                    lqf.g(obj, m & 1048575).getClass();
                                    fhc.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(lqf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) lqf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ypf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(lqf.g(obj, m & 1048575))) {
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
        if (lqf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final ypf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        ypf ypfVar = (ypf) objArr[i3];
        if (ypfVar != null) {
            return ypfVar;
        }
        ypf a = vpf.c.a((Class) objArr[i3 + 1]);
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
            ypf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    aof zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                aof zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        p4d.f(this.a[i2], obj2);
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
            ypf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    aof zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                lqf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                aof zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        p4d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        lqf.h(obj, j, lqf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(aof aofVar, aof aofVar2, int i2) {
        if (u(i2, aofVar) == u(i2, aofVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.u(int, java.lang.Object):boolean");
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
    public final aof zzc() {
        return (aof) ((aof) this.c).h(4, null);
    }
}
