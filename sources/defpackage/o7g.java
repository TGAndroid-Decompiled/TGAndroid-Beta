package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class o7g implements w7g {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final m4g c;
    public final int[] d;
    public final int e;
    public final b7g f;
    public final g8g g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public o7g(int[] iArr, Object[] objArr, m4g m4gVar, int[] iArr2, int i2, b7g b7gVar, g8g g8gVar, r5g r5gVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = b7gVar;
        this.g = g8gVar;
        this.c = m4gVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof y5g) {
            return ((y5g) obj).g();
        }
        return true;
    }

    public static defpackage.o7g j(defpackage.v7g r30, defpackage.b7g r31, defpackage.g8g r32, defpackage.r5g r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7g.j(v7g, b7g, g8g, r5g):o7g");
    }

    public static int k(long j, Object obj) {
        return ((Integer) j8g.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) j8g.g(obj, j)).longValue();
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
            StringBuilder m = bxb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7g.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(y5g y5gVar, y5g y5gVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar = j8g.c;
                            if (Double.doubleToLongBits(ducVar.k(y5gVar, j)) != Double.doubleToLongBits(ducVar.k(y5gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar2 = j8g.c;
                            if (Float.floatToIntBits(ducVar2.p(y5gVar, j)) != Float.floatToIntBits(ducVar2.p(y5gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(y5gVar, y5gVar2, i2)) {
                            break;
                        } else {
                            duc ducVar3 = j8g.c;
                            if (ducVar3.x(y5gVar, j) != ducVar3.x(y5gVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(y5gVar, y5gVar2, i2) && j8g.e(y5gVar, j) == j8g.e(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(y5gVar, y5gVar2, i2) && j8g.f(y5gVar, j) == j8g.f(y5gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(y5gVar, y5gVar2, i2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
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
                        e = x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j));
                        break;
                    case 50:
                        e = x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j));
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
                        if (j8g.e(y5gVar, j2) == j8g.e(y5gVar2, j2) && x7g.e(j8g.g(y5gVar, j), j8g.g(y5gVar2, j))) {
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
                if (y5gVar.zzc.equals(y5gVar2.zzc)) {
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
                                duc ducVar = j8g.c;
                                ducVar.v(obj3, j, ducVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                duc ducVar2 = j8g.c;
                                ducVar2.w(obj3, j, ducVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                duc ducVar3 = j8g.c;
                                ducVar3.s(obj3, j, ducVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.i(obj3, j, j8g.g(obj2, j));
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
                                j8g.i(obj3, j, j8g.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                j8g.h(obj3, j, j8g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                j8g.c.a.putLong(obj3, j, j8g.f(obj2, j));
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
                            Class cls = x7g.a;
                            Object g = j8g.g(obj, j);
                            Object g2 = j8g.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                qac.n();
                                return;
                            }
                            qac.n();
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
                                j8g.i(obj, j, j8g.g(obj2, j));
                                j8g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                j8g.i(obj, j, j8g.g(obj2, j));
                                j8g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    x7g.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            to6.k("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.y5g r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7g.d(y5g):int");
    }

    @Override
    public final int e(defpackage.y5g r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7g.e(y5g):int");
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
                                    j8g.g(obj, m & 1048575).getClass();
                                    qac.n();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(j8g.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) j8g.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        w7g o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(j8g.g(obj, m & 1048575))) {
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
    public final void g(Object obj, mkd mkdVar) {
        int i2;
        o7g o7gVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = o7gVar.a;
            if (i4 < iArr.length) {
                int m = o7gVar.m(i4);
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
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).f(i7, Double.doubleToRawLongBits(j8g.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).d(i7, Float.floatToRawIntBits(j8g.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            k5g k5gVar = (k5g) mkdVar.b;
                            k5gVar.j(i7 << 3);
                            if (i10 >= 0) {
                                k5gVar.j(i10);
                                break;
                            } else {
                                k5gVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = j8g.c.x(obj, j);
                            k5g k5gVar2 = (k5g) mkdVar.b;
                            k5gVar2.j(i7 << 3);
                            k5gVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((k5g) mkdVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((k5g) mkdVar.b).c(i7, (a5g) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            mkdVar.i(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).c(i7, (a5g) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            k5g k5gVar3 = (k5g) mkdVar.b;
                            k5gVar3.j(i7 << 3);
                            k5gVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            k5g k5gVar4 = (k5g) mkdVar.b;
                            k5gVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                k5gVar4.j(i12);
                                break;
                            } else {
                                k5gVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            ((k5g) mkdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            k5g k5gVar5 = (k5g) mkdVar.b;
                            k5gVar5.j(i7 << 3);
                            k5gVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((k5g) mkdVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (o7gVar.v(obj, i4, i6, i5, i2)) {
                            mkdVar.f(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        x7g.q(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        x7g.u(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        x7g.w(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        x7g.d(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        x7g.v(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        x7g.t(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        x7g.s(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        x7g.p(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = x7g.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            k5g k5gVar6 = (k5g) mkdVar.b;
                            if (list instanceof v6g) {
                                v6g v6gVar = (v6g) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = v6gVar.b(i16);
                                    if (b instanceof String) {
                                        k5gVar6.h(i15, (String) b);
                                    } else {
                                        k5gVar6.c(i15, (a5g) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    k5gVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        w7g o = o7gVar.o(i4);
                        Class cls2 = x7g.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                mkdVar.i(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = x7g.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            mkdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((k5g) mkdVar.b).c(i20, (a5g) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        x7g.c(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        x7g.r(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        x7g.x(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        x7g.y(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        x7g.a(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        x7g.b(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        x7g.q(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        x7g.u(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        x7g.w(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        x7g.d(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        x7g.v(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        x7g.t(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        x7g.s(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        x7g.p(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        x7g.c(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        x7g.r(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        x7g.x(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        x7g.y(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        x7g.a(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        x7g.b(iArr[i4], (List) unsafe.getObject(obj, j), mkdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        w7g o2 = o7gVar.o(i4);
                        Class cls4 = x7g.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                mkdVar.f(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            o7gVar.b[(i4 / 3) << 1].getClass();
                            qac.n();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).f(i7, Double.doubleToRawLongBits(((Double) j8g.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).d(i7, Float.floatToRawIntBits(((Float) j8g.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (o7gVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            k5g k5gVar7 = (k5g) mkdVar.b;
                            k5gVar7.j(i7 << 3);
                            if (k >= 0) {
                                k5gVar7.j(k);
                            } else {
                                k5gVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (o7gVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) j8g.g(obj, j)).booleanValue();
                            k5g k5gVar8 = (k5g) mkdVar.b;
                            k5gVar8.j(i7 << 3);
                            k5gVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (o7gVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((k5g) mkdVar.b).h(i7, (String) object2);
                            } else {
                                ((k5g) mkdVar.b).c(i7, (a5g) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (o7gVar.i(i7, i4, obj)) {
                            mkdVar.i(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).c(i7, (a5g) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (o7gVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            k5g k5gVar9 = (k5g) mkdVar.b;
                            k5gVar9.j(i7 << 3);
                            k5gVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (o7gVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            k5g k5gVar10 = (k5g) mkdVar.b;
                            k5gVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                k5gVar10.j(k3);
                            } else {
                                k5gVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (o7gVar.i(i7, i4, obj)) {
                            ((k5g) mkdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (o7gVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            k5g k5gVar11 = (k5g) mkdVar.b;
                            k5gVar11.j(i7 << 3);
                            k5gVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (o7gVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((k5g) mkdVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (o7gVar.i(i7, i4, obj)) {
                            mkdVar.f(i7, unsafe.getObject(obj, j), o7gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                o7gVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                o7gVar.g.getClass();
                f8g f8gVar = ((y5g) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (j8g.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final w7g o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        w7g w7gVar = (w7g) objArr[i3];
        if (w7gVar != null) {
            return w7gVar;
        }
        w7g a = t7g.c.a((Class) objArr[i3 + 1]);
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
            w7g o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    y5g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                y5g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        pod.f(this.a[i2], obj2);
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
            w7g o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    y5g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                j8g.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                y5g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        pod.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        j8g.h(obj, j, j8g.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(y5g y5gVar, y5g y5gVar2, int i2) {
        if (u(i2, y5gVar) == u(i2, y5gVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7g.u(int, java.lang.Object):boolean");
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
    public final y5g zzc() {
        return (y5g) ((y5g) this.c).h(4, null);
    }
}
