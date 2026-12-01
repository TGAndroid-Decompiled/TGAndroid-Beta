package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class pqf implements xqf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final nnf c;
    public final int[] d;
    public final int e;
    public final cqf f;
    public final hrf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public pqf(int[] iArr, Object[] objArr, nnf nnfVar, int[] iArr2, int i2, cqf cqfVar, hrf hrfVar, sof sofVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = cqfVar;
        this.g = hrfVar;
        this.c = nnfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zof) {
            return ((zof) obj).g();
        }
        return true;
    }

    public static defpackage.pqf j(defpackage.wqf r30, defpackage.cqf r31, defpackage.hrf r32, defpackage.sof r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.j(wqf, cqf, hrf, sof):pqf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) krf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) krf.g(obj, j)).longValue();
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
            StringBuilder m = ksb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(zof zofVar, zof zofVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(zofVar, zofVar2, i2)) {
                            break;
                        } else {
                            cfc cfcVar = krf.c;
                            if (Double.doubleToLongBits(cfcVar.k(zofVar, j)) != Double.doubleToLongBits(cfcVar.k(zofVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(zofVar, zofVar2, i2)) {
                            break;
                        } else {
                            cfc cfcVar2 = krf.c;
                            if (Float.floatToIntBits(cfcVar2.p(zofVar, j)) != Float.floatToIntBits(cfcVar2.p(zofVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(zofVar, zofVar2, i2) && krf.f(zofVar, j) == krf.f(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(zofVar, zofVar2, i2) && krf.f(zofVar, j) == krf.f(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(zofVar, zofVar2, i2) && krf.f(zofVar, j) == krf.f(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(zofVar, zofVar2, i2)) {
                            break;
                        } else {
                            cfc cfcVar3 = krf.c;
                            if (cfcVar3.x(zofVar, j) != cfcVar3.x(zofVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(zofVar, zofVar2, i2) && yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(zofVar, zofVar2, i2) && yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(zofVar, zofVar2, i2) && yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(zofVar, zofVar2, i2) && krf.f(zofVar, j) == krf.f(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(zofVar, zofVar2, i2) && krf.e(zofVar, j) == krf.e(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(zofVar, zofVar2, i2) && krf.f(zofVar, j) == krf.f(zofVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(zofVar, zofVar2, i2) && yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j))) {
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
                        e = yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j));
                        break;
                    case 50:
                        e = yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j));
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
                        if (krf.e(zofVar, j2) == krf.e(zofVar2, j2) && yqf.e(krf.g(zofVar, j), krf.g(zofVar2, j))) {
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
                if (zofVar.zzc.equals(zofVar2.zzc)) {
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
                                cfc cfcVar = krf.c;
                                cfcVar.v(obj3, j, cfcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cfc cfcVar2 = krf.c;
                                cfcVar2.w(obj3, j, cfcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.c.a.putLong(obj3, j, krf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.c.a.putLong(obj3, j, krf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.c.a.putLong(obj3, j, krf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cfc cfcVar3 = krf.c;
                                cfcVar3.s(obj3, j, cfcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.i(obj3, j, krf.g(obj2, j));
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
                                krf.i(obj3, j, krf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.c.a.putLong(obj3, j, krf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                krf.h(obj3, j, krf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                krf.c.a.putLong(obj3, j, krf.f(obj2, j));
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
                            Class cls = yqf.a;
                            Object g = krf.g(obj, j);
                            Object g2 = krf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                hic.d();
                                return;
                            }
                            hic.d();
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
                                krf.i(obj, j, krf.g(obj2, j));
                                krf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                krf.i(obj, j, krf.g(obj2, j));
                                krf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    yqf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            te6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.zof r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.d(zof):int");
    }

    @Override
    public final int e(defpackage.zof r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.e(zof):int");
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
                                    krf.g(obj, m & 1048575).getClass();
                                    hic.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(krf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) krf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        xqf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(krf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, gge ggeVar) {
        int i2;
        pqf pqfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = pqfVar.a;
            if (i4 < iArr.length) {
                int m = pqfVar.m(i4);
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
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).f(i7, Double.doubleToRawLongBits(krf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).d(i7, Float.floatToRawIntBits(krf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            lof lofVar = (lof) ggeVar.a;
                            lofVar.j(i7 << 3);
                            if (i10 >= 0) {
                                lofVar.j(i10);
                                break;
                            } else {
                                lofVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = krf.c.x(obj, j);
                            lof lofVar2 = (lof) ggeVar.a;
                            lofVar2.j(i7 << 3);
                            lofVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((lof) ggeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((lof) ggeVar.a).c(i7, (bof) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ggeVar.f(i7, unsafe.getObject(obj, j), pqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).c(i7, (bof) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            lof lofVar3 = (lof) ggeVar.a;
                            lofVar3.j(i7 << 3);
                            lofVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            lof lofVar4 = (lof) ggeVar.a;
                            lofVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                lofVar4.j(i12);
                                break;
                            } else {
                                lofVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ((lof) ggeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            lof lofVar5 = (lof) ggeVar.a;
                            lofVar5.j(i7 << 3);
                            lofVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((lof) ggeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (pqfVar.v(obj, i4, i6, i5, i2)) {
                            ggeVar.e(i7, unsafe.getObject(obj, j), pqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        yqf.q(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        yqf.u(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        yqf.w(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        yqf.d(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        yqf.v(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        yqf.t(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        yqf.s(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        yqf.p(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = yqf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            lof lofVar6 = (lof) ggeVar.a;
                            if (list instanceof wpf) {
                                wpf wpfVar = (wpf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = wpfVar.b(i16);
                                    if (b instanceof String) {
                                        lofVar6.h(i15, (String) b);
                                    } else {
                                        lofVar6.c(i15, (bof) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    lofVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        xqf o = pqfVar.o(i4);
                        Class cls2 = yqf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                ggeVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = yqf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            ggeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((lof) ggeVar.a).c(i20, (bof) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        yqf.c(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        yqf.r(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        yqf.x(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        yqf.y(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        yqf.a(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        yqf.b(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        yqf.q(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        yqf.u(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        yqf.w(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        yqf.d(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        yqf.v(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        yqf.t(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        yqf.s(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        yqf.p(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        yqf.c(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        yqf.r(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        yqf.x(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        yqf.y(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        yqf.a(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        yqf.b(iArr[i4], (List) unsafe.getObject(obj, j), ggeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        xqf o2 = pqfVar.o(i4);
                        Class cls4 = yqf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                ggeVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            pqfVar.b[(i4 / 3) << 1].getClass();
                            hic.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).f(i7, Double.doubleToRawLongBits(((Double) krf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).d(i7, Float.floatToRawIntBits(((Float) krf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (pqfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            lof lofVar7 = (lof) ggeVar.a;
                            lofVar7.j(i7 << 3);
                            if (k >= 0) {
                                lofVar7.j(k);
                            } else {
                                lofVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (pqfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) krf.g(obj, j)).booleanValue();
                            lof lofVar8 = (lof) ggeVar.a;
                            lofVar8.j(i7 << 3);
                            lofVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (pqfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((lof) ggeVar.a).h(i7, (String) object2);
                            } else {
                                ((lof) ggeVar.a).c(i7, (bof) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (pqfVar.i(i7, i4, obj)) {
                            ggeVar.f(i7, unsafe.getObject(obj, j), pqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).c(i7, (bof) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (pqfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            lof lofVar9 = (lof) ggeVar.a;
                            lofVar9.j(i7 << 3);
                            lofVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (pqfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            lof lofVar10 = (lof) ggeVar.a;
                            lofVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                lofVar10.j(k3);
                            } else {
                                lofVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (pqfVar.i(i7, i4, obj)) {
                            ((lof) ggeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (pqfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            lof lofVar11 = (lof) ggeVar.a;
                            lofVar11.j(i7 << 3);
                            lofVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (pqfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((lof) ggeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (pqfVar.i(i7, i4, obj)) {
                            ggeVar.e(i7, unsafe.getObject(obj, j), pqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                pqfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                pqfVar.g.getClass();
                grf grfVar = ((zof) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (krf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final xqf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        xqf xqfVar = (xqf) objArr[i3];
        if (xqfVar != null) {
            return xqfVar;
        }
        xqf a = uqf.c.a((Class) objArr[i3 + 1]);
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
            xqf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    zof zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                zof zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        p5d.f(this.a[i2], obj2);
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
            xqf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    zof zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                krf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                zof zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        p5d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        krf.h(obj, j, krf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(zof zofVar, zof zofVar2, int i2) {
        if (u(i2, zofVar) == u(i2, zofVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.u(int, java.lang.Object):boolean");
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
    public final zof zzc() {
        return (zof) ((zof) this.c).h(4, null);
    }
}
