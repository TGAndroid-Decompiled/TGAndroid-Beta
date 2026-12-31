package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
public final class b97 implements gy9 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final mx4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final lp7 j;
    public final sa6 k;
    public final sgf l;
    public final fo6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 0));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public b97(int[] iArr, Object[] objArr, int i, int i2, mx4 mx4Var, int[] iArr2, int i3, int i4, lp7 lp7Var, sa6 sa6Var, sgf sgfVar, n94 n94Var, fo6 fo6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = qp8.B(mx4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = lp7Var;
        this.k = sa6Var;
        this.l = sgfVar;
        this.e = mx4Var;
        this.m = fo6Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder p = qp8.p("Field ", str, " for ");
            p.append(cls.getName());
            p.append(" not found. Known fields are ");
            p.append(Arrays.toString(declaredFields));
            throw new RuntimeException(p.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof mx4) {
            return ((mx4) obj).g();
        }
        return true;
    }

    public static defpackage.b97 w(defpackage.v79 r32, defpackage.lp7 r33, defpackage.sa6 r34, defpackage.sgf r35, defpackage.n94 r36, defpackage.fo6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.w(v79, lp7, sa6, sgf, n94, fo6):b97");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) ehf.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) ehf.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i >= this.c && i <= this.d) {
            int[] iArr = this.a;
            int length = (iArr.length / 3) - 1;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = (length + i2) >>> 1;
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                if (i == i5) {
                    return i4;
                }
                if (i < i5) {
                    length = i3 - 1;
                } else {
                    i2 = i3 + 1;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void B(Object obj, long j, vg0 vg0Var, gy9 gy9Var, m94 m94Var) {
        int u;
        this.k.getClass();
        fv5 a = sa6.a(j, obj);
        dl2 dl2Var = (dl2) vg0Var.d;
        int i = vg0Var.a;
        if ((i & 7) == 3) {
            do {
                mx4 a2 = gy9Var.a();
                vg0Var.e(a2, gy9Var, m94Var);
                gy9Var.c(a2);
                a.add(a2);
                if (!dl2Var.c() && vg0Var.c == 0) {
                    u = dl2Var.u();
                } else {
                    return;
                }
            } while (u == i);
            vg0Var.c = u;
            return;
        }
        throw sv5.b();
    }

    public final void C(Object obj, int i, vg0 vg0Var, gy9 gy9Var, m94 m94Var) {
        int u;
        this.k.getClass();
        fv5 a = sa6.a(i & 1048575, obj);
        dl2 dl2Var = (dl2) vg0Var.d;
        int i2 = vg0Var.a;
        if ((i2 & 7) == 2) {
            do {
                mx4 a2 = gy9Var.a();
                vg0Var.f(a2, gy9Var, m94Var);
                gy9Var.c(a2);
                a.add(a2);
                if (!dl2Var.c() && vg0Var.c == 0) {
                    u = dl2Var.u();
                } else {
                    return;
                }
            } while (u == i2);
            vg0Var.c = u;
            return;
        }
        throw sv5.b();
    }

    public final void D(int i, vg0 vg0Var, Object obj) {
        dl2 dl2Var = (dl2) vg0Var.d;
        if ((536870912 & i) != 0) {
            vg0Var.B(2);
            ehf.o(i & 1048575, obj, dl2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (this.f) {
            vg0Var.B(2);
            ehf.o(i2, obj, dl2Var.s());
            return;
        }
        ehf.o(i2, obj, vg0Var.h());
    }

    public final void E(int i, vg0 vg0Var, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        sa6 sa6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            sa6Var.getClass();
            vg0Var.v(sa6.a(i2, obj), true);
            return;
        }
        sa6Var.getClass();
        vg0Var.v(sa6.a(i2, obj), false);
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ehf.m(j, obj, ehf.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        ehf.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override
    public final mx4 a() {
        this.j.getClass();
        return this.e.i();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (p(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int J = J(i);
                    long j = 1048575 & J;
                    int i2 = iArr[i];
                    switch (I(J)) {
                        case 0:
                            if (n(i, obj2)) {
                                dhf dhfVar = ehf.c;
                                obj3 = obj;
                                dhfVar.f(obj3, j, dhfVar.b(j, obj2));
                                G(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 1:
                            if (n(i, obj2)) {
                                dhf dhfVar2 = ehf.c;
                                dhfVar2.g(obj, j, dhfVar2.c(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i, obj2)) {
                                ehf.n(obj, j, ehf.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i, obj2)) {
                                ehf.n(obj, j, ehf.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i, obj2)) {
                                ehf.n(obj, j, ehf.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 6:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 7:
                            if (n(i, obj2)) {
                                dhf dhfVar3 = ehf.c;
                                dhfVar3.d(obj, j, dhfVar3.a(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i, obj2)) {
                                ehf.o(j, obj, ehf.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(i, obj, obj2);
                            break;
                        case 10:
                            if (n(i, obj2)) {
                                ehf.o(j, obj, ehf.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i, obj2)) {
                                ehf.n(obj, j, ehf.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i, obj2)) {
                                ehf.m(j, obj, ehf.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 16:
                            if (n(i, obj2)) {
                                ehf.n(obj, j, ehf.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 17:
                            s(i, obj, obj2);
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
                            this.k.getClass();
                            fv5 fv5Var = (fv5) ehf.h(j, obj);
                            fv5 fv5Var2 = (fv5) ehf.h(j, obj2);
                            int size = fv5Var.size();
                            int size2 = fv5Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((u3) fv5Var).a) {
                                    fv5Var = ((r19) fv5Var).h(size2 + size);
                                }
                                fv5Var.addAll(fv5Var2);
                            }
                            if (size > 0) {
                                fv5Var2 = fv5Var;
                            }
                            ehf.o(j, obj, fv5Var2);
                            break;
                        case 50:
                            Class cls = jy9.a;
                            Object h = ehf.h(j, obj);
                            Object h2 = ehf.h(j, obj2);
                            this.m.getClass();
                            ehf.o(j, obj, fo6.a(h, h2));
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
                            if (q(i2, i, obj2)) {
                                ehf.o(j, obj, ehf.h(j, obj2));
                                H(i2, i, obj);
                                break;
                            }
                            break;
                        case 60:
                            t(i, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (q(i2, i, obj2)) {
                                ehf.o(j, obj, ehf.h(j, obj2));
                                H(i2, i, obj);
                                break;
                            }
                            break;
                        case 68:
                            t(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    jy9.k(this.l, obj, obj2);
                    return;
                }
            }
        } else {
            qf6.i(obj, "Mutating immutable message: ");
        }
    }

    @Override
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof mx4) {
                mx4 mx4Var = (mx4) obj;
                mx4Var.k(Integer.MAX_VALUE);
                mx4Var.memoizedHashCode = 0;
                mx4Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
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
                                this.k.getClass();
                                u3 u3Var = (u3) ((fv5) ehf.h(j, obj));
                                if (u3Var.a) {
                                    u3Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((eo6) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            rgf rgfVar = ((mx4) obj).unknownFields;
            if (rgfVar.e) {
                rgfVar.e = false;
            }
        }
    }

    @Override
    public final void d(Object obj, tm6 tm6Var) {
        int i;
        int i2;
        int i3;
        b97 b97Var = this;
        tm6Var.getClass();
        fl2 fl2Var = (fl2) tm6Var.b;
        int[] iArr = b97Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = b97Var.J(i6);
            int i8 = iArr[i6];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    if (i10 == i4) {
                        i7 = 0;
                    } else {
                        i7 = unsafe.getInt(obj, i10);
                    }
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = J;
                i3 = i11;
            } else {
                i = 1;
                i2 = J;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.s(i8, Double.doubleToRawLongBits(ehf.c.b(j, obj)));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 1:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.q(i8, Float.floatToRawIntBits(ehf.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.n(i8, ehf.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            fl2Var.y(i8, (String) object);
                            break;
                        } else {
                            fl2Var.o(i8, (v61) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.x(i8, (q3) unsafe.getObject(obj, j), b97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 10:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.o(i8, (v61) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        fl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        fl2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        fl2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (b97Var.o(obj, i6, i5, i7, i3)) {
                        tm6Var.F(i8, unsafe.getObject(obj, j), b97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 18:
                    jy9.n(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 19:
                    jy9.r(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 20:
                    jy9.t(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 21:
                    jy9.z(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 22:
                    jy9.s(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 23:
                    jy9.q(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 24:
                    jy9.p(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 25:
                    jy9.m(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = jy9.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        if (list instanceof z56) {
                            z56 z56Var = (z56) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = z56Var.a();
                                if (a instanceof String) {
                                    fl2Var.y(i13, (String) a);
                                } else {
                                    fl2Var.o(i13, (v61) a);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                fl2Var.y(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    gy9 m = b97Var.m(i6);
                    Class cls2 = jy9.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            fl2Var.x(i16, (q3) list2.get(i17), m);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = jy9.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            fl2Var.o(i18, (v61) list3.get(i19));
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 29:
                    jy9.y(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 30:
                    jy9.o(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 31:
                    jy9.u(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 32:
                    jy9.v(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 33:
                    jy9.w(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 34:
                    jy9.x(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 35:
                    jy9.n(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 36:
                    jy9.r(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 37:
                    jy9.t(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 38:
                    jy9.z(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 39:
                    jy9.s(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 40:
                    jy9.q(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 41:
                    jy9.p(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 42:
                    jy9.m(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 43:
                    jy9.y(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 44:
                    jy9.o(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 45:
                    jy9.u(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 46:
                    jy9.v(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 47:
                    jy9.w(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 48:
                    jy9.x(iArr[i6], (List) unsafe.getObject(obj, j), tm6Var, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    gy9 m2 = b97Var.m(i6);
                    Class cls4 = jy9.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            tm6Var.F(i20, list4.get(i21), m2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = b97Var.b[(i6 / 3) << 1];
                        b97Var.m.getClass();
                        oh2 oh2Var = ((co6) obj2).a;
                        for (Map.Entry entry : ((eo6) object2).entrySet()) {
                            fl2Var.A(i8, 2);
                            fl2Var.C(co6.a(oh2Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            id4.b(fl2Var, (zbg) oh2Var.b, i, key);
                            id4.b(fl2Var, (bcg) oh2Var.c, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 51:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.s(i8, Double.doubleToRawLongBits(((Double) ehf.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 52:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.q(i8, Float.floatToRawIntBits(((Float) ehf.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 53:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 54:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 55:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 56:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 57:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 58:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.n(i8, ((Boolean) ehf.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 59:
                    if (b97Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            fl2Var.y(i8, (String) object3);
                        } else {
                            fl2Var.o(i8, (v61) object3);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 60:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.x(i8, (q3) unsafe.getObject(obj, j), b97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 61:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.o(i8, (v61) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 62:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.B(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 63:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 64:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 65:
                    if (b97Var.q(i8, i6, obj)) {
                        fl2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 66:
                    if (b97Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        fl2Var.B(i8, (y << 1) ^ (y >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 67:
                    if (b97Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        fl2Var.D(i8, (z << (i == 1 ? 1L : 0L)) ^ (z >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 68:
                    if (b97Var.q(i8, i6, obj)) {
                        tm6Var.F(i8, unsafe.getObject(obj, j), b97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                default:
                    i6 += 3;
                    i4 = 1048575;
            }
            b97Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        b97Var.l.getClass();
        ((mx4) obj).unknownFields.d(tm6Var);
    }

    @Override
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I != 60 && I != 68) {
                            if (I != 49) {
                                if (I == 50) {
                                    Object h = ehf.h(J & 1048575, obj);
                                    this.m.getClass();
                                    eo6 eo6Var = (eo6) h;
                                    if (eo6Var.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((bcg) ((co6) this.b[(i2 / 3) << 1]).a.c).a == ecg.r) {
                                            gy9 gy9Var = null;
                                            for (Object obj2 : eo6Var.values()) {
                                                if (gy9Var == null) {
                                                    gy9Var = q19.c.a(obj2.getClass());
                                                }
                                                if (!gy9Var.e(obj2)) {
                                                }
                                            }
                                            continue;
                                        } else {
                                            continue;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                                i6++;
                                i4 = i;
                                i5 = i3;
                            }
                        } else {
                            if (q(i8, i2, obj) && !m(i2).e(ehf.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) ehf.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        gy9 m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.e(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (o(obj, i2, i, i3, i11) && !m(i2).e(ehf.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean f(defpackage.mx4 r12, defpackage.mx4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.f(mx4, mx4):boolean");
    }

    @Override
    public final int g(defpackage.mx4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.g(mx4):int");
    }

    @Override
    public final int h(mx4 mx4Var) {
        int i;
        int g;
        int g2;
        int g3;
        int i2;
        int g4;
        int i3;
        int g5;
        int g6;
        int f;
        int g7;
        int a;
        int g8;
        int a2;
        int c;
        int g9;
        int size;
        int i4;
        int g10;
        int g11;
        int g12;
        int size2;
        int g13;
        int i5;
        int g14;
        int g15;
        int i6;
        int g16;
        int i7;
        int f2;
        b97 b97Var = this;
        mx4 mx4Var2 = mx4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = b97Var.a;
            if (i8 < iArr.length) {
                int J = b97Var.J(i8);
                int I = I(J);
                int i12 = iArr[i8];
                int i13 = iArr[i8 + 2];
                int i14 = i13 & 1048575;
                Unsafe unsafe = o;
                if (I <= 17) {
                    if (i14 != i11) {
                        if (i14 == 1048575) {
                            i9 = 0;
                        } else {
                            i9 = unsafe.getInt(mx4Var2, i14);
                        }
                        i11 = i14;
                    }
                    i = 1 << (i13 >>> 20);
                } else {
                    i = 0;
                }
                long j = J & 1048575;
                if (I >= jd4.b.a) {
                    byte b = jd4.c.a;
                }
                switch (I) {
                    case 0:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g = fl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g2 = fl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 2:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            long j2 = unsafe.getLong(mx4Var2, j);
                            g3 = fl2.g(i12);
                            i2 = fl2.i(j2);
                            i10 += i2 + g3;
                        }
                        b97Var = this;
                        break;
                    case 3:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            long j3 = unsafe.getLong(mx4Var2, j);
                            g3 = fl2.g(i12);
                            i2 = fl2.i(j3);
                            i10 += i2 + g3;
                        }
                        b97Var = this;
                        break;
                    case 4:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            int i15 = unsafe.getInt(mx4Var2, j);
                            g4 = fl2.g(i12);
                            i3 = fl2.i(i15);
                            i10 += i3 + g4;
                        }
                        b97Var = this;
                        break;
                    case 5:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g5 = fl2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 6:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g2 = fl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 7:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g6 = fl2.g(i12) + 1;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 8:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            Object object = unsafe.getObject(mx4Var2, j);
                            if (object instanceof v61) {
                                int g17 = fl2.g(i12);
                                int size3 = ((v61) object).size();
                                f = zo6.g(size3, size3, g17, i10);
                            } else {
                                f = fl2.f((String) object) + fl2.g(i12) + i10;
                            }
                            i10 = f;
                        }
                        b97Var = this;
                        break;
                    case 9:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            Object object2 = unsafe.getObject(mx4Var2, j);
                            gy9 m = b97Var.m(i8);
                            Class cls = jy9.a;
                            g7 = fl2.g(i12);
                            a = ((q3) object2).a(m);
                            i10 = zo6.g(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            int g18 = fl2.g(i12);
                            int size4 = ((v61) unsafe.getObject(mx4Var2, j)).size();
                            i10 = zo6.g(size4, size4, g18, i10);
                        }
                        b97Var = this;
                        break;
                    case 11:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            int i16 = unsafe.getInt(mx4Var2, j);
                            g4 = fl2.g(i12);
                            i3 = fl2.h(i16);
                            i10 += i3 + g4;
                        }
                        b97Var = this;
                        break;
                    case 12:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            int i17 = unsafe.getInt(mx4Var2, j);
                            g4 = fl2.g(i12);
                            i3 = fl2.i(i17);
                            i10 += i3 + g4;
                        }
                        b97Var = this;
                        break;
                    case 13:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g2 = fl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 14:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            g5 = fl2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        b97Var = this;
                        mx4Var2 = mx4Var;
                        break;
                    case 15:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            int i18 = unsafe.getInt(mx4Var2, j);
                            g4 = fl2.g(i12);
                            i3 = fl2.h((i18 << 1) ^ (i18 >> 31));
                            i10 += i3 + g4;
                        }
                        b97Var = this;
                        break;
                    case 16:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            long j4 = unsafe.getLong(mx4Var2, j);
                            g3 = fl2.g(i12);
                            i2 = fl2.i((j4 << 1) ^ (j4 >> 63));
                            i10 += i2 + g3;
                        }
                        b97Var = this;
                        break;
                    case 17:
                        if (b97Var.o(mx4Var2, i8, i11, i9, i)) {
                            gy9 m2 = b97Var.m(i8);
                            g8 = fl2.g(i12) << 1;
                            a2 = ((q3) unsafe.getObject(mx4Var2, j)).a(m2);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c = jy9.c(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 19:
                        c = jy9.b(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(mx4Var2, j);
                        Class cls2 = jy9.a;
                        if (list.size() != 0) {
                            g9 = (fl2.g(i12) * list.size()) + jy9.e(list);
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 21:
                        List list2 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls3 = jy9.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = jy9.i(list2);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 22:
                        List list3 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls4 = jy9.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = jy9.d(list3);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 23:
                        c = jy9.c(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 24:
                        c = jy9.b(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 25:
                        Class cls5 = jy9.a;
                        int size5 = ((List) unsafe.getObject(mx4Var2, j)).size();
                        if (size5 == 0) {
                            g11 = 0;
                        } else {
                            g11 = (fl2.g(i12) + 1) * size5;
                        }
                        i10 += g11;
                        break;
                    case 26:
                        List list4 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls6 = jy9.a;
                        int size6 = list4.size();
                        if (size6 != 0) {
                            g9 = fl2.g(i12) * size6;
                            if (list4 instanceof z56) {
                                z56 z56Var = (z56) list4;
                                for (int i19 = 0; i19 < size6; i19++) {
                                    Object a3 = z56Var.a();
                                    if (a3 instanceof v61) {
                                        int size7 = ((v61) a3).size();
                                        g9 = fl2.h(size7) + size7 + g9;
                                    } else {
                                        g9 = fl2.f((String) a3) + g9;
                                    }
                                }
                            } else {
                                for (int i20 = 0; i20 < size6; i20++) {
                                    Object obj = list4.get(i20);
                                    if (obj instanceof v61) {
                                        int size8 = ((v61) obj).size();
                                        g9 = fl2.h(size8) + size8 + g9;
                                    } else {
                                        g9 = fl2.f((String) obj) + g9;
                                    }
                                }
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 27:
                        List list5 = (List) unsafe.getObject(mx4Var2, j);
                        gy9 m3 = b97Var.m(i8);
                        Class cls7 = jy9.a;
                        int size9 = list5.size();
                        if (size9 == 0) {
                            g12 = 0;
                        } else {
                            g12 = fl2.g(i12) * size9;
                            for (int i21 = 0; i21 < size9; i21++) {
                                int a4 = ((q3) list5.get(i21)).a(m3);
                                g12 += fl2.h(a4) + a4;
                            }
                        }
                        i10 += g12;
                        break;
                    case 28:
                        List list6 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls8 = jy9.a;
                        int size10 = list6.size();
                        if (size10 != 0) {
                            g9 = fl2.g(i12) * size10;
                            for (int i22 = 0; i22 < list6.size(); i22++) {
                                int size11 = ((v61) list6.get(i22)).size();
                                g9 += fl2.h(size11) + size11;
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 29:
                        List list7 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls9 = jy9.a;
                        size = list7.size();
                        if (size != 0) {
                            i4 = jy9.h(list7);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 30:
                        List list8 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls10 = jy9.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = jy9.a(list8);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 31:
                        c = jy9.b(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 32:
                        c = jy9.c(i12, (List) unsafe.getObject(mx4Var2, j));
                        i10 += c;
                        break;
                    case 33:
                        List list9 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls11 = jy9.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = jy9.f(list9);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 34:
                        List list10 = (List) unsafe.getObject(mx4Var2, j);
                        Class cls12 = jy9.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = jy9.g(list10);
                            g10 = fl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 35:
                        Class cls13 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        Class cls14 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = jy9.e((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = jy9.i((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = jy9.d((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        Class cls15 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        Class cls16 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls17 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size();
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = jy9.h((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = jy9.a((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        Class cls18 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        Class cls19 = jy9.a;
                        size2 = ((List) unsafe.getObject(mx4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = jy9.f((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = jy9.g((List) unsafe.getObject(mx4Var2, j));
                        if (size2 > 0) {
                            g13 = fl2.g(i12);
                            i10 = zo6.g(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list11 = (List) unsafe.getObject(mx4Var2, j);
                        gy9 m4 = b97Var.m(i8);
                        Class cls20 = jy9.a;
                        int size12 = list11.size();
                        if (size12 == 0) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i23 = 0; i23 < size12; i23++) {
                                i5 += ((q3) list11.get(i23)).a(m4) + (fl2.g(i12) << 1);
                            }
                        }
                        i10 += i5;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(mx4Var2, j);
                        Object obj2 = b97Var.b[(i8 / 3) << 1];
                        b97Var.m.getClass();
                        eo6 eo6Var = (eo6) object3;
                        co6 co6Var = (co6) obj2;
                        if (!eo6Var.isEmpty()) {
                            g9 = 0;
                            for (Map.Entry entry : eo6Var.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                co6Var.getClass();
                                int g19 = fl2.g(i12);
                                int a5 = co6.a(co6Var.a, key, value);
                                g9 = zo6.g(a5, a5, g19, g9);
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 51:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g = fl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g14 = fl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            long z = z(j, mx4Var2);
                            g15 = fl2.g(i12);
                            i6 = fl2.i(z);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            long z2 = z(j, mx4Var2);
                            g15 = fl2.g(i12);
                            i6 = fl2.i(z2);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            int y = y(j, mx4Var2);
                            g16 = fl2.g(i12);
                            i7 = fl2.i(y);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g = fl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g14 = fl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            c = fl2.g(i12) + 1;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            Object object4 = unsafe.getObject(mx4Var2, j);
                            if (object4 instanceof v61) {
                                int g20 = fl2.g(i12);
                                int size13 = ((v61) object4).size();
                                f2 = zo6.g(size13, size13, g20, i10);
                            } else {
                                f2 = fl2.f((String) object4) + fl2.g(i12) + i10;
                            }
                            i10 = f2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            Object object5 = unsafe.getObject(mx4Var2, j);
                            gy9 m5 = b97Var.m(i8);
                            Class cls21 = jy9.a;
                            g7 = fl2.g(i12);
                            a = ((q3) object5).a(m5);
                            i10 = zo6.g(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            int g21 = fl2.g(i12);
                            int size14 = ((v61) unsafe.getObject(mx4Var2, j)).size();
                            i10 = zo6.g(size14, size14, g21, i10);
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            int y2 = y(j, mx4Var2);
                            g16 = fl2.g(i12);
                            i7 = fl2.h(y2);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            int y3 = y(j, mx4Var2);
                            g16 = fl2.g(i12);
                            i7 = fl2.i(y3);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g14 = fl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            g = fl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            int y4 = y(j, mx4Var2);
                            g16 = fl2.g(i12);
                            i7 = fl2.h((y4 << 1) ^ (y4 >> 31));
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            long z3 = z(j, mx4Var2);
                            g15 = fl2.g(i12);
                            i6 = fl2.i((z3 << 1) ^ (z3 >> 63));
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (b97Var.q(i12, i8, mx4Var2)) {
                            gy9 m6 = b97Var.m(i8);
                            g8 = fl2.g(i12) << 1;
                            a2 = ((q3) unsafe.getObject(mx4Var2, j)).a(m6);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                }
                i8 += 3;
            } else {
                b97Var.l.getClass();
                return mx4Var2.unknownFields.b() + i10;
            }
        }
    }

    @Override
    public final void i(java.lang.Object r21, defpackage.vg0 r22, defpackage.m94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.i(java.lang.Object, vg0, m94):void");
    }

    public final boolean j(mx4 mx4Var, mx4 mx4Var2, int i) {
        if (n(i, mx4Var) == n(i, mx4Var2)) {
            return true;
        }
        return false;
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (ehf.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        v8f.e();
    }

    public final gy9 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        gy9 gy9Var = (gy9) objArr[i2];
        if (gy9Var != null) {
            return gy9Var;
        }
        gy9 a = q19.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean n(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.n(int, java.lang.Object):boolean");
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q(int i, int i2, Object obj) {
        if (ehf.f(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.m94 r11, defpackage.vg0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.r(java.lang.Object, int, java.lang.Object, m94, vg0):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (!n(i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            gy9 m = m(i);
            if (!n(i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    mx4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                mx4 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!q(i2, i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            gy9 m = m(i);
            if (!q(i2, i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    mx4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                mx4 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
    }

    public final Object u(int i, Object obj) {
        gy9 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        mx4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        gy9 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        mx4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
