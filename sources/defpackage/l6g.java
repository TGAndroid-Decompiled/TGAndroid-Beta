package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class l6g implements t6g {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final j3g c;
    public final int[] d;
    public final int e;
    public final y5g f;
    public final d7g g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public l6g(int[] iArr, Object[] objArr, j3g j3gVar, int[] iArr2, int i2, y5g y5gVar, d7g d7gVar, o4g o4gVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = y5gVar;
        this.g = d7gVar;
        this.c = j3gVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof v4g) {
            return ((v4g) obj).g();
        }
        return true;
    }

    public static defpackage.l6g j(defpackage.s6g r30, defpackage.y5g r31, defpackage.d7g r32, defpackage.o4g r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6g.j(s6g, y5g, d7g, o4g):l6g");
    }

    public static int k(long j, Object obj) {
        return ((Integer) g7g.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) g7g.g(obj, j)).longValue();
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
            StringBuilder j = cyb.j("Field ", str, " for ", name, " not found. Known fields are ");
            j.append(arrays);
            throw new RuntimeException(j.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6g.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(v4g v4gVar, v4g v4gVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(v4gVar, v4gVar2, i2)) {
                            break;
                        } else {
                            etc etcVar = g7g.c;
                            if (Double.doubleToLongBits(etcVar.k(v4gVar, j)) != Double.doubleToLongBits(etcVar.k(v4gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(v4gVar, v4gVar2, i2)) {
                            break;
                        } else {
                            etc etcVar2 = g7g.c;
                            if (Float.floatToIntBits(etcVar2.p(v4gVar, j)) != Float.floatToIntBits(etcVar2.p(v4gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(v4gVar, v4gVar2, i2) && g7g.f(v4gVar, j) == g7g.f(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(v4gVar, v4gVar2, i2) && g7g.f(v4gVar, j) == g7g.f(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(v4gVar, v4gVar2, i2) && g7g.f(v4gVar, j) == g7g.f(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(v4gVar, v4gVar2, i2)) {
                            break;
                        } else {
                            etc etcVar3 = g7g.c;
                            if (etcVar3.x(v4gVar, j) != etcVar3.x(v4gVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(v4gVar, v4gVar2, i2) && u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(v4gVar, v4gVar2, i2) && u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(v4gVar, v4gVar2, i2) && u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(v4gVar, v4gVar2, i2) && g7g.f(v4gVar, j) == g7g.f(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(v4gVar, v4gVar2, i2) && g7g.e(v4gVar, j) == g7g.e(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(v4gVar, v4gVar2, i2) && g7g.f(v4gVar, j) == g7g.f(v4gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(v4gVar, v4gVar2, i2) && u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j))) {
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
                        e = u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j));
                        break;
                    case 50:
                        e = u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j));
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
                        if (g7g.e(v4gVar, j2) == g7g.e(v4gVar2, j2) && u6g.e(g7g.g(v4gVar, j), g7g.g(v4gVar2, j))) {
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
                if (v4gVar.zzc.equals(v4gVar2.zzc)) {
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
                                etc etcVar = g7g.c;
                                etcVar.v(obj3, j, etcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                etc etcVar2 = g7g.c;
                                etcVar2.w(obj3, j, etcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.c.a.putLong(obj3, j, g7g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.c.a.putLong(obj3, j, g7g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.c.a.putLong(obj3, j, g7g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                etc etcVar3 = g7g.c;
                                etcVar3.s(obj3, j, etcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.i(obj3, j, g7g.g(obj2, j));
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
                                g7g.i(obj3, j, g7g.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.c.a.putLong(obj3, j, g7g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                g7g.h(obj3, j, g7g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                g7g.c.a.putLong(obj3, j, g7g.f(obj2, j));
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
                            Class cls = u6g.a;
                            Object g = g7g.g(obj, j);
                            Object g2 = g7g.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                nhc.g();
                                return;
                            }
                            nhc.g();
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
                                g7g.i(obj, j, g7g.g(obj2, j));
                                g7g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                g7g.i(obj, j, g7g.g(obj2, j));
                                g7g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    u6g.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            nn6.k("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.v4g r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6g.d(v4g):int");
    }

    @Override
    public final int e(defpackage.v4g r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6g.e(v4g):int");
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
                                    g7g.g(obj, m & 1048575).getClass();
                                    nhc.g();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(g7g.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) g7g.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        t6g o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(g7g.g(obj, m & 1048575))) {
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
    public final void g(Object obj, grd grdVar) {
        int i2;
        l6g l6gVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = l6gVar.a;
            if (i4 < iArr.length) {
                int m = l6gVar.m(i4);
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
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).f(i7, Double.doubleToRawLongBits(g7g.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).d(i7, Float.floatToRawIntBits(g7g.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            h4g h4gVar = (h4g) grdVar.b;
                            h4gVar.j(i7 << 3);
                            if (i10 >= 0) {
                                h4gVar.j(i10);
                                break;
                            } else {
                                h4gVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = g7g.c.x(obj, j);
                            h4g h4gVar2 = (h4g) grdVar.b;
                            h4gVar2.j(i7 << 3);
                            h4gVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((h4g) grdVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((h4g) grdVar.b).c(i7, (x3g) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            grdVar.i(i7, unsafe.getObject(obj, j), l6gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).c(i7, (x3g) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            h4g h4gVar3 = (h4g) grdVar.b;
                            h4gVar3.j(i7 << 3);
                            h4gVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            h4g h4gVar4 = (h4g) grdVar.b;
                            h4gVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                h4gVar4.j(i12);
                                break;
                            } else {
                                h4gVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            ((h4g) grdVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            h4g h4gVar5 = (h4g) grdVar.b;
                            h4gVar5.j(i7 << 3);
                            h4gVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((h4g) grdVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (l6gVar.v(obj, i4, i6, i5, i2)) {
                            grdVar.f(i7, unsafe.getObject(obj, j), l6gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        u6g.q(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        u6g.u(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        u6g.w(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        u6g.d(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        u6g.v(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        u6g.t(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        u6g.s(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        u6g.p(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = u6g.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            h4g h4gVar6 = (h4g) grdVar.b;
                            if (list instanceof s5g) {
                                s5g s5gVar = (s5g) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = s5gVar.b(i16);
                                    if (b instanceof String) {
                                        h4gVar6.h(i15, (String) b);
                                    } else {
                                        h4gVar6.c(i15, (x3g) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    h4gVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        t6g o = l6gVar.o(i4);
                        Class cls2 = u6g.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                grdVar.i(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = u6g.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            grdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((h4g) grdVar.b).c(i20, (x3g) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        u6g.c(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        u6g.r(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        u6g.x(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        u6g.y(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        u6g.a(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        u6g.b(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        u6g.q(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        u6g.u(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        u6g.w(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        u6g.d(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        u6g.v(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        u6g.t(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        u6g.s(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        u6g.p(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        u6g.c(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        u6g.r(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        u6g.x(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        u6g.y(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        u6g.a(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        u6g.b(iArr[i4], (List) unsafe.getObject(obj, j), grdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        t6g o2 = l6gVar.o(i4);
                        Class cls4 = u6g.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                grdVar.f(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            l6gVar.b[(i4 / 3) << 1].getClass();
                            nhc.g();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).f(i7, Double.doubleToRawLongBits(((Double) g7g.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).d(i7, Float.floatToRawIntBits(((Float) g7g.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (l6gVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            h4g h4gVar7 = (h4g) grdVar.b;
                            h4gVar7.j(i7 << 3);
                            if (k >= 0) {
                                h4gVar7.j(k);
                            } else {
                                h4gVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (l6gVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) g7g.g(obj, j)).booleanValue();
                            h4g h4gVar8 = (h4g) grdVar.b;
                            h4gVar8.j(i7 << 3);
                            h4gVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (l6gVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((h4g) grdVar.b).h(i7, (String) object2);
                            } else {
                                ((h4g) grdVar.b).c(i7, (x3g) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (l6gVar.i(i7, i4, obj)) {
                            grdVar.i(i7, unsafe.getObject(obj, j), l6gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).c(i7, (x3g) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (l6gVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            h4g h4gVar9 = (h4g) grdVar.b;
                            h4gVar9.j(i7 << 3);
                            h4gVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (l6gVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            h4g h4gVar10 = (h4g) grdVar.b;
                            h4gVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                h4gVar10.j(k3);
                            } else {
                                h4gVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (l6gVar.i(i7, i4, obj)) {
                            ((h4g) grdVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (l6gVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            h4g h4gVar11 = (h4g) grdVar.b;
                            h4gVar11.j(i7 << 3);
                            h4gVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (l6gVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((h4g) grdVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (l6gVar.i(i7, i4, obj)) {
                            grdVar.f(i7, unsafe.getObject(obj, j), l6gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                l6gVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                l6gVar.g.getClass();
                c7g c7gVar = ((v4g) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (g7g.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final t6g o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        t6g t6gVar = (t6g) objArr[i3];
        if (t6gVar != null) {
            return t6gVar;
        }
        t6g a = q6g.c.a((Class) objArr[i3 + 1]);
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
            t6g o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    v4g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                v4g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        hpd.e(this.a[i2], obj2);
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
            t6g o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    v4g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                g7g.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                v4g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        hpd.e(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        g7g.h(obj, j, g7g.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(v4g v4gVar, v4g v4gVar2, int i2) {
        if (u(i2, v4gVar) == u(i2, v4gVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6g.u(int, java.lang.Object):boolean");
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
    public final v4g zzc() {
        return (v4g) ((v4g) this.c).h(4, null);
    }
}
