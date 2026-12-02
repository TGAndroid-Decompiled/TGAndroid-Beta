package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class trf implements bsf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final rof c;
    public final int[] d;
    public final int e;
    public final grf f;
    public final lsf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public trf(int[] iArr, Object[] objArr, rof rofVar, int[] iArr2, int i2, grf grfVar, lsf lsfVar, wpf wpfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = grfVar;
        this.g = lsfVar;
        this.c = rofVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof dqf) {
            return ((dqf) obj).g();
        }
        return true;
    }

    public static defpackage.trf j(defpackage.asf r30, defpackage.grf r31, defpackage.lsf r32, defpackage.wpf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trf.j(asf, grf, lsf, wpf):trf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) osf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) osf.g(obj, j)).longValue();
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
            StringBuilder l = utb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(dqf dqfVar, dqf dqfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(dqfVar, dqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar = osf.c;
                            if (Double.doubleToLongBits(cgcVar.k(dqfVar, j)) != Double.doubleToLongBits(cgcVar.k(dqfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(dqfVar, dqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar2 = osf.c;
                            if (Float.floatToIntBits(cgcVar2.p(dqfVar, j)) != Float.floatToIntBits(cgcVar2.p(dqfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(dqfVar, dqfVar2, i2) && osf.f(dqfVar, j) == osf.f(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(dqfVar, dqfVar2, i2) && osf.f(dqfVar, j) == osf.f(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(dqfVar, dqfVar2, i2) && osf.f(dqfVar, j) == osf.f(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(dqfVar, dqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar3 = osf.c;
                            if (cgcVar3.x(dqfVar, j) != cgcVar3.x(dqfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(dqfVar, dqfVar2, i2) && csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(dqfVar, dqfVar2, i2) && csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(dqfVar, dqfVar2, i2) && csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(dqfVar, dqfVar2, i2) && osf.f(dqfVar, j) == osf.f(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(dqfVar, dqfVar2, i2) && osf.e(dqfVar, j) == osf.e(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(dqfVar, dqfVar2, i2) && osf.f(dqfVar, j) == osf.f(dqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(dqfVar, dqfVar2, i2) && csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j))) {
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
                        e = csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j));
                        break;
                    case 50:
                        e = csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j));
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
                        if (osf.e(dqfVar, j2) == osf.e(dqfVar2, j2) && csf.e(osf.g(dqfVar, j), osf.g(dqfVar2, j))) {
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
                if (dqfVar.zzc.equals(dqfVar2.zzc)) {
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
                                cgc cgcVar = osf.c;
                                cgcVar.v(obj3, j, cgcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cgc cgcVar2 = osf.c;
                                cgcVar2.w(obj3, j, cgcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.c.a.putLong(obj3, j, osf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.c.a.putLong(obj3, j, osf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.c.a.putLong(obj3, j, osf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cgc cgcVar3 = osf.c;
                                cgcVar3.s(obj3, j, cgcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.i(obj3, j, osf.g(obj2, j));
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
                                osf.i(obj3, j, osf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.c.a.putLong(obj3, j, osf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                osf.h(obj3, j, osf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                osf.c.a.putLong(obj3, j, osf.f(obj2, j));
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
                            Class cls = csf.a;
                            Object g = osf.g(obj, j);
                            Object g2 = osf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                rkc.c();
                                return;
                            }
                            rkc.c();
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
                                osf.i(obj, j, osf.g(obj2, j));
                                osf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                osf.i(obj, j, osf.g(obj2, j));
                                osf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    csf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            of6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.dqf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trf.d(dqf):int");
    }

    @Override
    public final int e(defpackage.dqf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trf.e(dqf):int");
    }

    @Override
    public final boolean f(Object obj) {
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
                                    osf.g(obj, m & 1048575).getClass();
                                    rkc.c();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(osf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) osf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        bsf o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.f(list.get(i14))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(osf.g(obj, m & 1048575))) {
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

    @Override
    public final void g(Object obj, hxd hxdVar) {
        int i2;
        trf trfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = trfVar.a;
            if (i4 < iArr.length) {
                int m = trfVar.m(i4);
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
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).f(i7, Double.doubleToRawLongBits(osf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).d(i7, Float.floatToRawIntBits(osf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            ppf ppfVar = (ppf) hxdVar.a;
                            ppfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                ppfVar.j(i10);
                                break;
                            } else {
                                ppfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = osf.c.x(obj, j);
                            ppf ppfVar2 = (ppf) hxdVar.a;
                            ppfVar2.j(i7 << 3);
                            ppfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((ppf) hxdVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((ppf) hxdVar.a).c(i7, (fpf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            hxdVar.f(i7, unsafe.getObject(obj, j), trfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).c(i7, (fpf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            ppf ppfVar3 = (ppf) hxdVar.a;
                            ppfVar3.j(i7 << 3);
                            ppfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            ppf ppfVar4 = (ppf) hxdVar.a;
                            ppfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                ppfVar4.j(i12);
                                break;
                            } else {
                                ppfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            ((ppf) hxdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            ppf ppfVar5 = (ppf) hxdVar.a;
                            ppfVar5.j(i7 << 3);
                            ppfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((ppf) hxdVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (trfVar.v(obj, i4, i6, i5, i2)) {
                            hxdVar.d(i7, unsafe.getObject(obj, j), trfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        csf.q(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        csf.u(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        csf.w(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        csf.d(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        csf.v(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        csf.t(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        csf.s(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        csf.p(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = csf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            ppf ppfVar6 = (ppf) hxdVar.a;
                            if (list instanceof arf) {
                                arf arfVar = (arf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = arfVar.b(i16);
                                    if (b instanceof String) {
                                        ppfVar6.h(i15, (String) b);
                                    } else {
                                        ppfVar6.c(i15, (fpf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    ppfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        bsf o = trfVar.o(i4);
                        Class cls2 = csf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                hxdVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = csf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            hxdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((ppf) hxdVar.a).c(i20, (fpf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        csf.c(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        csf.r(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        csf.x(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        csf.y(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        csf.a(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        csf.b(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        csf.q(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        csf.u(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        csf.w(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        csf.d(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        csf.v(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        csf.t(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        csf.s(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        csf.p(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        csf.c(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        csf.r(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        csf.x(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        csf.y(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        csf.a(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        csf.b(iArr[i4], (List) unsafe.getObject(obj, j), hxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        bsf o2 = trfVar.o(i4);
                        Class cls4 = csf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                hxdVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            trfVar.b[(i4 / 3) << 1].getClass();
                            rkc.c();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).f(i7, Double.doubleToRawLongBits(((Double) osf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).d(i7, Float.floatToRawIntBits(((Float) osf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (trfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            ppf ppfVar7 = (ppf) hxdVar.a;
                            ppfVar7.j(i7 << 3);
                            if (k >= 0) {
                                ppfVar7.j(k);
                            } else {
                                ppfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (trfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) osf.g(obj, j)).booleanValue();
                            ppf ppfVar8 = (ppf) hxdVar.a;
                            ppfVar8.j(i7 << 3);
                            ppfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (trfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((ppf) hxdVar.a).h(i7, (String) object2);
                            } else {
                                ((ppf) hxdVar.a).c(i7, (fpf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (trfVar.i(i7, i4, obj)) {
                            hxdVar.f(i7, unsafe.getObject(obj, j), trfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).c(i7, (fpf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (trfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            ppf ppfVar9 = (ppf) hxdVar.a;
                            ppfVar9.j(i7 << 3);
                            ppfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (trfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            ppf ppfVar10 = (ppf) hxdVar.a;
                            ppfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                ppfVar10.j(k3);
                            } else {
                                ppfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (trfVar.i(i7, i4, obj)) {
                            ((ppf) hxdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (trfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            ppf ppfVar11 = (ppf) hxdVar.a;
                            ppfVar11.j(i7 << 3);
                            ppfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (trfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((ppf) hxdVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (trfVar.i(i7, i4, obj)) {
                            hxdVar.d(i7, unsafe.getObject(obj, j), trfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                trfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                trfVar.g.getClass();
                ksf ksfVar = ((dqf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (osf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final bsf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        bsf bsfVar = (bsf) objArr[i3];
        if (bsfVar != null) {
            return bsfVar;
        }
        bsf a = yrf.c.a((Class) objArr[i3 + 1]);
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
            bsf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    dqf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                dqf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        h7d.f(this.a[i2], obj2);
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
            bsf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    dqf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                osf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                dqf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        h7d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        osf.h(obj, j, osf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(dqf dqfVar, dqf dqfVar2, int i2) {
        if (u(i2, dqfVar) == u(i2, dqfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trf.u(int, java.lang.Object):boolean");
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
    public final dqf zzc() {
        return (dqf) ((dqf) this.c).h(4, null);
    }
}
