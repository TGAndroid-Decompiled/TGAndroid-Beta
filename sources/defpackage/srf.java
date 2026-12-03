package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class srf implements asf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final qof c;
    public final int[] d;
    public final int e;
    public final frf f;
    public final ksf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public srf(int[] iArr, Object[] objArr, qof qofVar, int[] iArr2, int i2, frf frfVar, ksf ksfVar, vpf vpfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = frfVar;
        this.g = ksfVar;
        this.c = qofVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof cqf) {
            return ((cqf) obj).g();
        }
        return true;
    }

    public static defpackage.srf j(defpackage.zrf r30, defpackage.frf r31, defpackage.ksf r32, defpackage.vpf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srf.j(zrf, frf, ksf, vpf):srf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) nsf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) nsf.g(obj, j)).longValue();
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
            StringBuilder l = zzb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(cqf cqfVar, cqf cqfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(cqfVar, cqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar = nsf.c;
                            if (Double.doubleToLongBits(cgcVar.k(cqfVar, j)) != Double.doubleToLongBits(cgcVar.k(cqfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(cqfVar, cqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar2 = nsf.c;
                            if (Float.floatToIntBits(cgcVar2.p(cqfVar, j)) != Float.floatToIntBits(cgcVar2.p(cqfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(cqfVar, cqfVar2, i2) && nsf.f(cqfVar, j) == nsf.f(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(cqfVar, cqfVar2, i2) && nsf.f(cqfVar, j) == nsf.f(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(cqfVar, cqfVar2, i2) && nsf.f(cqfVar, j) == nsf.f(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(cqfVar, cqfVar2, i2)) {
                            break;
                        } else {
                            cgc cgcVar3 = nsf.c;
                            if (cgcVar3.x(cqfVar, j) != cgcVar3.x(cqfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(cqfVar, cqfVar2, i2) && bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(cqfVar, cqfVar2, i2) && bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(cqfVar, cqfVar2, i2) && bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(cqfVar, cqfVar2, i2) && nsf.f(cqfVar, j) == nsf.f(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(cqfVar, cqfVar2, i2) && nsf.e(cqfVar, j) == nsf.e(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(cqfVar, cqfVar2, i2) && nsf.f(cqfVar, j) == nsf.f(cqfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(cqfVar, cqfVar2, i2) && bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j))) {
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
                        e = bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j));
                        break;
                    case 50:
                        e = bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j));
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
                        if (nsf.e(cqfVar, j2) == nsf.e(cqfVar2, j2) && bsf.e(nsf.g(cqfVar, j), nsf.g(cqfVar2, j))) {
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
                if (cqfVar.zzc.equals(cqfVar2.zzc)) {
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
                                cgc cgcVar = nsf.c;
                                cgcVar.v(obj3, j, cgcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cgc cgcVar2 = nsf.c;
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
                                nsf.c.a.putLong(obj3, j, nsf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.c.a.putLong(obj3, j, nsf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.c.a.putLong(obj3, j, nsf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cgc cgcVar3 = nsf.c;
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
                                nsf.i(obj3, j, nsf.g(obj2, j));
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
                                nsf.i(obj3, j, nsf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.c.a.putLong(obj3, j, nsf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nsf.h(obj3, j, nsf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                nsf.c.a.putLong(obj3, j, nsf.f(obj2, j));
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
                            Class cls = bsf.a;
                            Object g = nsf.g(obj, j);
                            Object g2 = nsf.g(obj2, j);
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
                                nsf.i(obj, j, nsf.g(obj2, j));
                                nsf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                nsf.i(obj, j, nsf.g(obj2, j));
                                nsf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    bsf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            pf6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.cqf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srf.d(cqf):int");
    }

    @Override
    public final int e(defpackage.cqf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srf.e(cqf):int");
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
                                    nsf.g(obj, m & 1048575).getClass();
                                    rkc.c();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(nsf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) nsf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        asf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(nsf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, gxd gxdVar) {
        int i2;
        srf srfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = srfVar.a;
            if (i4 < iArr.length) {
                int m = srfVar.m(i4);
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
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).f(i7, Double.doubleToRawLongBits(nsf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).d(i7, Float.floatToRawIntBits(nsf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            opf opfVar = (opf) gxdVar.a;
                            opfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                opfVar.j(i10);
                                break;
                            } else {
                                opfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = nsf.c.x(obj, j);
                            opf opfVar2 = (opf) gxdVar.a;
                            opfVar2.j(i7 << 3);
                            opfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((opf) gxdVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((opf) gxdVar.a).c(i7, (epf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            gxdVar.f(i7, unsafe.getObject(obj, j), srfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).c(i7, (epf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            opf opfVar3 = (opf) gxdVar.a;
                            opfVar3.j(i7 << 3);
                            opfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            opf opfVar4 = (opf) gxdVar.a;
                            opfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                opfVar4.j(i12);
                                break;
                            } else {
                                opfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            ((opf) gxdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            opf opfVar5 = (opf) gxdVar.a;
                            opfVar5.j(i7 << 3);
                            opfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((opf) gxdVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (srfVar.v(obj, i4, i6, i5, i2)) {
                            gxdVar.d(i7, unsafe.getObject(obj, j), srfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        bsf.q(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        bsf.u(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        bsf.w(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        bsf.d(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        bsf.v(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        bsf.t(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        bsf.s(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        bsf.p(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = bsf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            opf opfVar6 = (opf) gxdVar.a;
                            if (list instanceof zqf) {
                                zqf zqfVar = (zqf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = zqfVar.b(i16);
                                    if (b instanceof String) {
                                        opfVar6.h(i15, (String) b);
                                    } else {
                                        opfVar6.c(i15, (epf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    opfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        asf o = srfVar.o(i4);
                        Class cls2 = bsf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                gxdVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = bsf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            gxdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((opf) gxdVar.a).c(i20, (epf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        bsf.c(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        bsf.r(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        bsf.x(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        bsf.y(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        bsf.a(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        bsf.b(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        bsf.q(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        bsf.u(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        bsf.w(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        bsf.d(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        bsf.v(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        bsf.t(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        bsf.s(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        bsf.p(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        bsf.c(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        bsf.r(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        bsf.x(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        bsf.y(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        bsf.a(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        bsf.b(iArr[i4], (List) unsafe.getObject(obj, j), gxdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        asf o2 = srfVar.o(i4);
                        Class cls4 = bsf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                gxdVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            srfVar.b[(i4 / 3) << 1].getClass();
                            rkc.c();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).f(i7, Double.doubleToRawLongBits(((Double) nsf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).d(i7, Float.floatToRawIntBits(((Float) nsf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (srfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            opf opfVar7 = (opf) gxdVar.a;
                            opfVar7.j(i7 << 3);
                            if (k >= 0) {
                                opfVar7.j(k);
                            } else {
                                opfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (srfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) nsf.g(obj, j)).booleanValue();
                            opf opfVar8 = (opf) gxdVar.a;
                            opfVar8.j(i7 << 3);
                            opfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (srfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((opf) gxdVar.a).h(i7, (String) object2);
                            } else {
                                ((opf) gxdVar.a).c(i7, (epf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (srfVar.i(i7, i4, obj)) {
                            gxdVar.f(i7, unsafe.getObject(obj, j), srfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).c(i7, (epf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (srfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            opf opfVar9 = (opf) gxdVar.a;
                            opfVar9.j(i7 << 3);
                            opfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (srfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            opf opfVar10 = (opf) gxdVar.a;
                            opfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                opfVar10.j(k3);
                            } else {
                                opfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (srfVar.i(i7, i4, obj)) {
                            ((opf) gxdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (srfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            opf opfVar11 = (opf) gxdVar.a;
                            opfVar11.j(i7 << 3);
                            opfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (srfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((opf) gxdVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (srfVar.i(i7, i4, obj)) {
                            gxdVar.d(i7, unsafe.getObject(obj, j), srfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                srfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                srfVar.g.getClass();
                jsf jsfVar = ((cqf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (nsf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final asf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        asf asfVar = (asf) objArr[i3];
        if (asfVar != null) {
            return asfVar;
        }
        asf a = xrf.c.a((Class) objArr[i3 + 1]);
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
            asf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    cqf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                cqf zzc2 = o.zzc();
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
            asf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    cqf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                nsf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                cqf zzc2 = o.zzc();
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
        nsf.h(obj, j, nsf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(cqf cqfVar, cqf cqfVar2, int i2) {
        if (u(i2, cqfVar) == u(i2, cqfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srf.u(int, java.lang.Object):boolean");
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
    public final cqf zzc() {
        return (cqf) ((cqf) this.c).h(4, null);
    }
}
