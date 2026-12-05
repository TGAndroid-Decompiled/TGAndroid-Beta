package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class htf implements ptf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final fqf c;
    public final int[] d;
    public final int e;
    public final usf f;
    public final ztf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public htf(int[] iArr, Object[] objArr, fqf fqfVar, int[] iArr2, int i2, usf usfVar, ztf ztfVar, krf krfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = usfVar;
        this.g = ztfVar;
        this.c = fqfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof rrf) {
            return ((rrf) obj).g();
        }
        return true;
    }

    public static defpackage.htf j(defpackage.otf r30, defpackage.usf r31, defpackage.ztf r32, defpackage.krf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htf.j(otf, usf, ztf, krf):htf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) cuf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) cuf.g(obj, j)).longValue();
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
            StringBuilder m = wub.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(rrf rrfVar, rrf rrfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(rrfVar, rrfVar2, i2)) {
                            break;
                        } else {
                            rhc rhcVar = cuf.c;
                            if (Double.doubleToLongBits(rhcVar.k(rrfVar, j)) != Double.doubleToLongBits(rhcVar.k(rrfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(rrfVar, rrfVar2, i2)) {
                            break;
                        } else {
                            rhc rhcVar2 = cuf.c;
                            if (Float.floatToIntBits(rhcVar2.p(rrfVar, j)) != Float.floatToIntBits(rhcVar2.p(rrfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(rrfVar, rrfVar2, i2) && cuf.f(rrfVar, j) == cuf.f(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(rrfVar, rrfVar2, i2) && cuf.f(rrfVar, j) == cuf.f(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(rrfVar, rrfVar2, i2) && cuf.f(rrfVar, j) == cuf.f(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(rrfVar, rrfVar2, i2)) {
                            break;
                        } else {
                            rhc rhcVar3 = cuf.c;
                            if (rhcVar3.x(rrfVar, j) != rhcVar3.x(rrfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(rrfVar, rrfVar2, i2) && qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(rrfVar, rrfVar2, i2) && qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(rrfVar, rrfVar2, i2) && qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(rrfVar, rrfVar2, i2) && cuf.f(rrfVar, j) == cuf.f(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(rrfVar, rrfVar2, i2) && cuf.e(rrfVar, j) == cuf.e(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(rrfVar, rrfVar2, i2) && cuf.f(rrfVar, j) == cuf.f(rrfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(rrfVar, rrfVar2, i2) && qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j))) {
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
                        e = qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j));
                        break;
                    case 50:
                        e = qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j));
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
                        if (cuf.e(rrfVar, j2) == cuf.e(rrfVar2, j2) && qtf.e(cuf.g(rrfVar, j), cuf.g(rrfVar2, j))) {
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
                if (rrfVar.zzc.equals(rrfVar2.zzc)) {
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
                                rhc rhcVar = cuf.c;
                                rhcVar.v(obj3, j, rhcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                rhc rhcVar2 = cuf.c;
                                rhcVar2.w(obj3, j, rhcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.c.a.putLong(obj3, j, cuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.c.a.putLong(obj3, j, cuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.c.a.putLong(obj3, j, cuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                rhc rhcVar3 = cuf.c;
                                rhcVar3.s(obj3, j, rhcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.i(obj3, j, cuf.g(obj2, j));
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
                                cuf.i(obj3, j, cuf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.c.a.putLong(obj3, j, cuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                cuf.h(obj3, j, cuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                cuf.c.a.putLong(obj3, j, cuf.f(obj2, j));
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
                            Class cls = qtf.a;
                            Object g = cuf.g(obj, j);
                            Object g2 = cuf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                ucc.d();
                                return;
                            }
                            ucc.d();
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
                                cuf.i(obj, j, cuf.g(obj2, j));
                                cuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                cuf.i(obj, j, cuf.g(obj2, j));
                                cuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    qtf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            zf6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.rrf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htf.d(rrf):int");
    }

    @Override
    public final int e(defpackage.rrf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htf.e(rrf):int");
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
                                    cuf.g(obj, m & 1048575).getClass();
                                    ucc.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(cuf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) cuf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ptf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(cuf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, wyd wydVar) {
        int i2;
        htf htfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = htfVar.a;
            if (i4 < iArr.length) {
                int m = htfVar.m(i4);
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
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).f(i7, Double.doubleToRawLongBits(cuf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).d(i7, Float.floatToRawIntBits(cuf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            drf drfVar = (drf) wydVar.a;
                            drfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                drfVar.j(i10);
                                break;
                            } else {
                                drfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = cuf.c.x(obj, j);
                            drf drfVar2 = (drf) wydVar.a;
                            drfVar2.j(i7 << 3);
                            drfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((drf) wydVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((drf) wydVar.a).c(i7, (tqf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            wydVar.f(i7, unsafe.getObject(obj, j), htfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).c(i7, (tqf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            drf drfVar3 = (drf) wydVar.a;
                            drfVar3.j(i7 << 3);
                            drfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            drf drfVar4 = (drf) wydVar.a;
                            drfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                drfVar4.j(i12);
                                break;
                            } else {
                                drfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            ((drf) wydVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            drf drfVar5 = (drf) wydVar.a;
                            drfVar5.j(i7 << 3);
                            drfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((drf) wydVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (htfVar.v(obj, i4, i6, i5, i2)) {
                            wydVar.d(i7, unsafe.getObject(obj, j), htfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        qtf.q(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        qtf.u(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        qtf.w(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        qtf.d(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        qtf.v(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        qtf.t(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        qtf.s(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        qtf.p(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = qtf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            drf drfVar6 = (drf) wydVar.a;
                            if (list instanceof osf) {
                                osf osfVar = (osf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = osfVar.b(i16);
                                    if (b instanceof String) {
                                        drfVar6.h(i15, (String) b);
                                    } else {
                                        drfVar6.c(i15, (tqf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    drfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        ptf o = htfVar.o(i4);
                        Class cls2 = qtf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                wydVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = qtf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            wydVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((drf) wydVar.a).c(i20, (tqf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        qtf.c(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        qtf.r(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        qtf.x(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        qtf.y(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        qtf.a(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        qtf.b(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        qtf.q(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        qtf.u(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        qtf.w(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        qtf.d(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        qtf.v(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        qtf.t(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        qtf.s(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        qtf.p(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        qtf.c(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        qtf.r(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        qtf.x(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        qtf.y(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        qtf.a(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        qtf.b(iArr[i4], (List) unsafe.getObject(obj, j), wydVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        ptf o2 = htfVar.o(i4);
                        Class cls4 = qtf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                wydVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            htfVar.b[(i4 / 3) << 1].getClass();
                            ucc.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).f(i7, Double.doubleToRawLongBits(((Double) cuf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).d(i7, Float.floatToRawIntBits(((Float) cuf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (htfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            drf drfVar7 = (drf) wydVar.a;
                            drfVar7.j(i7 << 3);
                            if (k >= 0) {
                                drfVar7.j(k);
                            } else {
                                drfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (htfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) cuf.g(obj, j)).booleanValue();
                            drf drfVar8 = (drf) wydVar.a;
                            drfVar8.j(i7 << 3);
                            drfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (htfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((drf) wydVar.a).h(i7, (String) object2);
                            } else {
                                ((drf) wydVar.a).c(i7, (tqf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (htfVar.i(i7, i4, obj)) {
                            wydVar.f(i7, unsafe.getObject(obj, j), htfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).c(i7, (tqf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (htfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            drf drfVar9 = (drf) wydVar.a;
                            drfVar9.j(i7 << 3);
                            drfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (htfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            drf drfVar10 = (drf) wydVar.a;
                            drfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                drfVar10.j(k3);
                            } else {
                                drfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (htfVar.i(i7, i4, obj)) {
                            ((drf) wydVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (htfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            drf drfVar11 = (drf) wydVar.a;
                            drfVar11.j(i7 << 3);
                            drfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (htfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((drf) wydVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (htfVar.i(i7, i4, obj)) {
                            wydVar.d(i7, unsafe.getObject(obj, j), htfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                htfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                htfVar.g.getClass();
                ytf ytfVar = ((rrf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (cuf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final ptf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        ptf ptfVar = (ptf) objArr[i3];
        if (ptfVar != null) {
            return ptfVar;
        }
        ptf a = mtf.c.a((Class) objArr[i3 + 1]);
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
            ptf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    rrf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                rrf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        b8d.f(this.a[i2], obj2);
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
            ptf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    rrf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                cuf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                rrf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        b8d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        cuf.h(obj, j, cuf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(rrf rrfVar, rrf rrfVar2, int i2) {
        if (u(i2, rrfVar) == u(i2, rrfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.htf.u(int, java.lang.Object):boolean");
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
    public final rrf zzc() {
        return (rrf) ((rrf) this.c).h(4, null);
    }
}
