package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
public final class gc7 implements c3a {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zy4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final fs7 j;
    public final xd6 k;
    public final zjc l;
    public final ar6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public gc7(int[] iArr, Object[] objArr, int i, int i2, zy4 zy4Var, int[] iArr2, int i3, int i4, fs7 fs7Var, xd6 xd6Var, zjc zjcVar, ua4 ua4Var, ar6 ar6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = ct8.B(zy4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = fs7Var;
        this.k = xd6Var;
        this.l = zjcVar;
        this.e = zy4Var;
        this.m = ar6Var;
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
            StringBuilder p = ct8.p("Field ", str, " for ");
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
        if (obj instanceof zy4) {
            return ((zy4) obj).g();
        }
        return true;
    }

    public static defpackage.gc7 w(defpackage.xb9 r32, defpackage.fs7 r33, defpackage.xd6 r34, defpackage.zjc r35, defpackage.ua4 r36, defpackage.ar6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.w(xb9, fs7, xd6, zjc, ua4, ar6):gc7");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) jkc.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) jkc.h(j, obj)).longValue();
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

    public final void B(Object obj, long j, lg0 lg0Var, c3a c3aVar, ta4 ta4Var) {
        int u;
        this.k.getClass();
        xx5 a = xd6.a(j, obj);
        hn2 hn2Var = (hn2) lg0Var.d;
        int i = lg0Var.a;
        if ((i & 7) == 3) {
            do {
                zy4 a2 = c3aVar.a();
                lg0Var.e(a2, c3aVar, ta4Var);
                c3aVar.c(a2);
                a.add(a2);
                if (!hn2Var.c() && lg0Var.c == 0) {
                    u = hn2Var.u();
                } else {
                    return;
                }
            } while (u == i);
            lg0Var.c = u;
            return;
        }
        throw ly5.b();
    }

    public final void C(Object obj, int i, lg0 lg0Var, c3a c3aVar, ta4 ta4Var) {
        int u;
        this.k.getClass();
        xx5 a = xd6.a(i & 1048575, obj);
        hn2 hn2Var = (hn2) lg0Var.d;
        int i2 = lg0Var.a;
        if ((i2 & 7) == 2) {
            do {
                zy4 a2 = c3aVar.a();
                lg0Var.f(a2, c3aVar, ta4Var);
                c3aVar.c(a2);
                a.add(a2);
                if (!hn2Var.c() && lg0Var.c == 0) {
                    u = hn2Var.u();
                } else {
                    return;
                }
            } while (u == i2);
            lg0Var.c = u;
            return;
        }
        throw ly5.b();
    }

    public final void D(int i, lg0 lg0Var, Object obj) {
        hn2 hn2Var = (hn2) lg0Var.d;
        if ((536870912 & i) != 0) {
            lg0Var.B(2);
            jkc.o(i & 1048575, obj, hn2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (this.f) {
            lg0Var.B(2);
            jkc.o(i2, obj, hn2Var.s());
            return;
        }
        jkc.o(i2, obj, lg0Var.h());
    }

    public final void E(int i, lg0 lg0Var, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        xd6 xd6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            xd6Var.getClass();
            lg0Var.v(xd6.a(i2, obj), true);
            return;
        }
        xd6Var.getClass();
        lg0Var.v(xd6.a(i2, obj), false);
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        jkc.m(j, obj, jkc.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        jkc.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override
    public final zy4 a() {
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
                                ikc ikcVar = jkc.c;
                                obj3 = obj;
                                ikcVar.f(obj3, j, ikcVar.b(j, obj2));
                                G(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 1:
                            if (n(i, obj2)) {
                                ikc ikcVar2 = jkc.c;
                                ikcVar2.g(obj, j, ikcVar2.c(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i, obj2)) {
                                jkc.n(obj, j, jkc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i, obj2)) {
                                jkc.n(obj, j, jkc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i, obj2)) {
                                jkc.n(obj, j, jkc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 6:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 7:
                            if (n(i, obj2)) {
                                ikc ikcVar3 = jkc.c;
                                ikcVar3.d(obj, j, ikcVar3.a(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i, obj2)) {
                                jkc.o(j, obj, jkc.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(i, obj, obj2);
                            break;
                        case 10:
                            if (n(i, obj2)) {
                                jkc.o(j, obj, jkc.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i, obj2)) {
                                jkc.n(obj, j, jkc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i, obj2)) {
                                jkc.m(j, obj, jkc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 16:
                            if (n(i, obj2)) {
                                jkc.n(obj, j, jkc.g(j, obj2));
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
                            xx5 xx5Var = (xx5) jkc.h(j, obj);
                            xx5 xx5Var2 = (xx5) jkc.h(j, obj2);
                            int size = xx5Var.size();
                            int size2 = xx5Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((t3) xx5Var).a) {
                                    xx5Var = ((u59) xx5Var).j(size2 + size);
                                }
                                xx5Var.addAll(xx5Var2);
                            }
                            if (size > 0) {
                                xx5Var2 = xx5Var;
                            }
                            jkc.o(j, obj, xx5Var2);
                            break;
                        case 50:
                            Class cls = f3a.a;
                            Object h = jkc.h(j, obj);
                            Object h2 = jkc.h(j, obj2);
                            this.m.getClass();
                            jkc.o(j, obj, ar6.a(h, h2));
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
                                jkc.o(j, obj, jkc.h(j, obj2));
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
                                jkc.o(j, obj, jkc.h(j, obj2));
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
                    f3a.k(this.l, obj, obj2);
                    return;
                }
            }
        } else {
            gi6.i(obj, "Mutating immutable message: ");
        }
    }

    @Override
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof zy4) {
                zy4 zy4Var = (zy4) obj;
                zy4Var.k(Integer.MAX_VALUE);
                zy4Var.memoizedHashCode = 0;
                zy4Var.h();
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
                                t3 t3Var = (t3) ((xx5) jkc.h(j, obj));
                                if (t3Var.a) {
                                    t3Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((zq6) object).a = false;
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
            yjc yjcVar = ((zy4) obj).unknownFields;
            if (yjcVar.e) {
                yjcVar.e = false;
            }
        }
    }

    @Override
    public final boolean d(Object obj) {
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
                                    Object h = jkc.h(J & 1048575, obj);
                                    this.m.getClass();
                                    zq6 zq6Var = (zq6) h;
                                    if (zq6Var.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((ydd) ((yq6) this.b[(i2 / 3) << 1]).a.c).a == bed.r) {
                                            c3a c3aVar = null;
                                            for (Object obj2 : zq6Var.values()) {
                                                if (c3aVar == null) {
                                                    c3aVar = t59.c.a(obj2.getClass());
                                                }
                                                if (!c3aVar.d(obj2)) {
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
                            if (q(i8, i2, obj) && !m(i2).d(jkc.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) jkc.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        c3a m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.d(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(jkc.h(J & 1048575, obj))) {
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
    public final boolean e(defpackage.zy4 r12, defpackage.zy4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.e(zy4, zy4):boolean");
    }

    @Override
    public final int f(defpackage.zy4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.f(zy4):int");
    }

    @Override
    public final int g(zy4 zy4Var) {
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
        gc7 gc7Var = this;
        zy4 zy4Var2 = zy4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = gc7Var.a;
            if (i8 < iArr.length) {
                int J = gc7Var.J(i8);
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
                            i9 = unsafe.getInt(zy4Var2, i14);
                        }
                        i11 = i14;
                    }
                    i = 1 << (i13 >>> 20);
                } else {
                    i = 0;
                }
                long j = J & 1048575;
                if (I >= te4.b.a) {
                    byte b = te4.c.a;
                }
                switch (I) {
                    case 0:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g = jn2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g2 = jn2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 2:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            long j2 = unsafe.getLong(zy4Var2, j);
                            g3 = jn2.g(i12);
                            i2 = jn2.i(j2);
                            i10 += i2 + g3;
                        }
                        gc7Var = this;
                        break;
                    case 3:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            long j3 = unsafe.getLong(zy4Var2, j);
                            g3 = jn2.g(i12);
                            i2 = jn2.i(j3);
                            i10 += i2 + g3;
                        }
                        gc7Var = this;
                        break;
                    case 4:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            int i15 = unsafe.getInt(zy4Var2, j);
                            g4 = jn2.g(i12);
                            i3 = jn2.i(i15);
                            i10 += i3 + g4;
                        }
                        gc7Var = this;
                        break;
                    case 5:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g5 = jn2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 6:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g2 = jn2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 7:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g6 = jn2.g(i12) + 1;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 8:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            Object object = unsafe.getObject(zy4Var2, j);
                            if (object instanceof z61) {
                                int g17 = jn2.g(i12);
                                int size3 = ((z61) object).size();
                                f = d37.f(size3, size3, g17, i10);
                            } else {
                                f = jn2.f((String) object) + jn2.g(i12) + i10;
                            }
                            i10 = f;
                        }
                        gc7Var = this;
                        break;
                    case 9:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            Object object2 = unsafe.getObject(zy4Var2, j);
                            c3a m = gc7Var.m(i8);
                            Class cls = f3a.a;
                            g7 = jn2.g(i12);
                            a = ((p3) object2).a(m);
                            i10 = d37.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            int g18 = jn2.g(i12);
                            int size4 = ((z61) unsafe.getObject(zy4Var2, j)).size();
                            i10 = d37.f(size4, size4, g18, i10);
                        }
                        gc7Var = this;
                        break;
                    case 11:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            int i16 = unsafe.getInt(zy4Var2, j);
                            g4 = jn2.g(i12);
                            i3 = jn2.h(i16);
                            i10 += i3 + g4;
                        }
                        gc7Var = this;
                        break;
                    case 12:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            int i17 = unsafe.getInt(zy4Var2, j);
                            g4 = jn2.g(i12);
                            i3 = jn2.i(i17);
                            i10 += i3 + g4;
                        }
                        gc7Var = this;
                        break;
                    case 13:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g2 = jn2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 14:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            g5 = jn2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        gc7Var = this;
                        zy4Var2 = zy4Var;
                        break;
                    case 15:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            int i18 = unsafe.getInt(zy4Var2, j);
                            g4 = jn2.g(i12);
                            i3 = jn2.h((i18 << 1) ^ (i18 >> 31));
                            i10 += i3 + g4;
                        }
                        gc7Var = this;
                        break;
                    case 16:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            long j4 = unsafe.getLong(zy4Var2, j);
                            g3 = jn2.g(i12);
                            i2 = jn2.i((j4 << 1) ^ (j4 >> 63));
                            i10 += i2 + g3;
                        }
                        gc7Var = this;
                        break;
                    case 17:
                        if (gc7Var.o(zy4Var2, i8, i11, i9, i)) {
                            c3a m2 = gc7Var.m(i8);
                            g8 = jn2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(zy4Var2, j)).a(m2);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c = f3a.c(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 19:
                        c = f3a.b(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(zy4Var2, j);
                        Class cls2 = f3a.a;
                        if (list.size() != 0) {
                            g9 = (jn2.g(i12) * list.size()) + f3a.e(list);
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 21:
                        List list2 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls3 = f3a.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = f3a.i(list2);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 22:
                        List list3 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls4 = f3a.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = f3a.d(list3);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 23:
                        c = f3a.c(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 24:
                        c = f3a.b(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 25:
                        Class cls5 = f3a.a;
                        int size5 = ((List) unsafe.getObject(zy4Var2, j)).size();
                        if (size5 == 0) {
                            g11 = 0;
                        } else {
                            g11 = (jn2.g(i12) + 1) * size5;
                        }
                        i10 += g11;
                        break;
                    case 26:
                        List list4 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls6 = f3a.a;
                        int size6 = list4.size();
                        if (size6 != 0) {
                            g9 = jn2.g(i12) * size6;
                            if (list4 instanceof a96) {
                                a96 a96Var = (a96) list4;
                                for (int i19 = 0; i19 < size6; i19++) {
                                    Object a3 = a96Var.a();
                                    if (a3 instanceof z61) {
                                        int size7 = ((z61) a3).size();
                                        g9 = jn2.h(size7) + size7 + g9;
                                    } else {
                                        g9 = jn2.f((String) a3) + g9;
                                    }
                                }
                            } else {
                                for (int i20 = 0; i20 < size6; i20++) {
                                    Object obj = list4.get(i20);
                                    if (obj instanceof z61) {
                                        int size8 = ((z61) obj).size();
                                        g9 = jn2.h(size8) + size8 + g9;
                                    } else {
                                        g9 = jn2.f((String) obj) + g9;
                                    }
                                }
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 27:
                        List list5 = (List) unsafe.getObject(zy4Var2, j);
                        c3a m3 = gc7Var.m(i8);
                        Class cls7 = f3a.a;
                        int size9 = list5.size();
                        if (size9 == 0) {
                            g12 = 0;
                        } else {
                            g12 = jn2.g(i12) * size9;
                            for (int i21 = 0; i21 < size9; i21++) {
                                int a4 = ((p3) list5.get(i21)).a(m3);
                                g12 += jn2.h(a4) + a4;
                            }
                        }
                        i10 += g12;
                        break;
                    case 28:
                        List list6 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls8 = f3a.a;
                        int size10 = list6.size();
                        if (size10 != 0) {
                            g9 = jn2.g(i12) * size10;
                            for (int i22 = 0; i22 < list6.size(); i22++) {
                                int size11 = ((z61) list6.get(i22)).size();
                                g9 += jn2.h(size11) + size11;
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 29:
                        List list7 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls9 = f3a.a;
                        size = list7.size();
                        if (size != 0) {
                            i4 = f3a.h(list7);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 30:
                        List list8 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls10 = f3a.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = f3a.a(list8);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 31:
                        c = f3a.b(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 32:
                        c = f3a.c(i12, (List) unsafe.getObject(zy4Var2, j));
                        i10 += c;
                        break;
                    case 33:
                        List list9 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls11 = f3a.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = f3a.f(list9);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 34:
                        List list10 = (List) unsafe.getObject(zy4Var2, j);
                        Class cls12 = f3a.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = f3a.g(list10);
                            g10 = jn2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 35:
                        Class cls13 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        Class cls14 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = f3a.e((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = f3a.i((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = f3a.d((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        Class cls15 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        Class cls16 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls17 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size();
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = f3a.h((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = f3a.a((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        Class cls18 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        Class cls19 = f3a.a;
                        size2 = ((List) unsafe.getObject(zy4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = f3a.f((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = f3a.g((List) unsafe.getObject(zy4Var2, j));
                        if (size2 > 0) {
                            g13 = jn2.g(i12);
                            i10 = d37.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list11 = (List) unsafe.getObject(zy4Var2, j);
                        c3a m4 = gc7Var.m(i8);
                        Class cls20 = f3a.a;
                        int size12 = list11.size();
                        if (size12 == 0) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i23 = 0; i23 < size12; i23++) {
                                i5 += ((p3) list11.get(i23)).a(m4) + (jn2.g(i12) << 1);
                            }
                        }
                        i10 += i5;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(zy4Var2, j);
                        Object obj2 = gc7Var.b[(i8 / 3) << 1];
                        gc7Var.m.getClass();
                        zq6 zq6Var = (zq6) object3;
                        yq6 yq6Var = (yq6) obj2;
                        if (!zq6Var.isEmpty()) {
                            g9 = 0;
                            for (Map.Entry entry : zq6Var.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                yq6Var.getClass();
                                int g19 = jn2.g(i12);
                                int a5 = yq6.a(yq6Var.a, key, value);
                                g9 = d37.f(a5, a5, g19, g9);
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 51:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g = jn2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g14 = jn2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            long z = z(j, zy4Var2);
                            g15 = jn2.g(i12);
                            i6 = jn2.i(z);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            long z2 = z(j, zy4Var2);
                            g15 = jn2.g(i12);
                            i6 = jn2.i(z2);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            int y = y(j, zy4Var2);
                            g16 = jn2.g(i12);
                            i7 = jn2.i(y);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g = jn2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g14 = jn2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            c = jn2.g(i12) + 1;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            Object object4 = unsafe.getObject(zy4Var2, j);
                            if (object4 instanceof z61) {
                                int g20 = jn2.g(i12);
                                int size13 = ((z61) object4).size();
                                f2 = d37.f(size13, size13, g20, i10);
                            } else {
                                f2 = jn2.f((String) object4) + jn2.g(i12) + i10;
                            }
                            i10 = f2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            Object object5 = unsafe.getObject(zy4Var2, j);
                            c3a m5 = gc7Var.m(i8);
                            Class cls21 = f3a.a;
                            g7 = jn2.g(i12);
                            a = ((p3) object5).a(m5);
                            i10 = d37.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            int g21 = jn2.g(i12);
                            int size14 = ((z61) unsafe.getObject(zy4Var2, j)).size();
                            i10 = d37.f(size14, size14, g21, i10);
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            int y2 = y(j, zy4Var2);
                            g16 = jn2.g(i12);
                            i7 = jn2.h(y2);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            int y3 = y(j, zy4Var2);
                            g16 = jn2.g(i12);
                            i7 = jn2.i(y3);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g14 = jn2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            g = jn2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            int y4 = y(j, zy4Var2);
                            g16 = jn2.g(i12);
                            i7 = jn2.h((y4 << 1) ^ (y4 >> 31));
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            long z3 = z(j, zy4Var2);
                            g15 = jn2.g(i12);
                            i6 = jn2.i((z3 << 1) ^ (z3 >> 63));
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (gc7Var.q(i12, i8, zy4Var2)) {
                            c3a m6 = gc7Var.m(i8);
                            g8 = jn2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(zy4Var2, j)).a(m6);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                }
                i8 += 3;
            } else {
                gc7Var.l.getClass();
                return zy4Var2.unknownFields.b() + i10;
            }
        }
    }

    @Override
    public final void h(java.lang.Object r21, defpackage.lg0 r22, defpackage.ta4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.h(java.lang.Object, lg0, ta4):void");
    }

    @Override
    public final void i(Object obj, xi9 xi9Var) {
        int i;
        int i2;
        int i3;
        gc7 gc7Var = this;
        xi9Var.getClass();
        jn2 jn2Var = (jn2) xi9Var.a;
        int[] iArr = gc7Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = gc7Var.J(i6);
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
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.s(i8, Double.doubleToRawLongBits(jkc.c.b(j, obj)));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 1:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.q(i8, Float.floatToRawIntBits(jkc.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.n(i8, jkc.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            jn2Var.y(i8, (String) object);
                            break;
                        } else {
                            jn2Var.o(i8, (z61) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.x(i8, (p3) unsafe.getObject(obj, j), gc7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 10:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.o(i8, (z61) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        jn2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        jn2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        jn2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (gc7Var.o(obj, i6, i5, i7, i3)) {
                        xi9Var.U(i8, unsafe.getObject(obj, j), gc7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 18:
                    f3a.n(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 19:
                    f3a.r(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 20:
                    f3a.t(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 21:
                    f3a.z(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 22:
                    f3a.s(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 23:
                    f3a.q(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 24:
                    f3a.p(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 25:
                    f3a.m(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = f3a.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        if (list instanceof a96) {
                            a96 a96Var = (a96) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = a96Var.a();
                                if (a instanceof String) {
                                    jn2Var.y(i13, (String) a);
                                } else {
                                    jn2Var.o(i13, (z61) a);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                jn2Var.y(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    c3a m = gc7Var.m(i6);
                    Class cls2 = f3a.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            jn2Var.x(i16, (p3) list2.get(i17), m);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = f3a.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            jn2Var.o(i18, (z61) list3.get(i19));
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 29:
                    f3a.y(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 30:
                    f3a.o(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 31:
                    f3a.u(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 32:
                    f3a.v(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 33:
                    f3a.w(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 34:
                    f3a.x(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 35:
                    f3a.n(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 36:
                    f3a.r(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 37:
                    f3a.t(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 38:
                    f3a.z(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 39:
                    f3a.s(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 40:
                    f3a.q(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 41:
                    f3a.p(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 42:
                    f3a.m(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 43:
                    f3a.y(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 44:
                    f3a.o(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 45:
                    f3a.u(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 46:
                    f3a.v(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 47:
                    f3a.w(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 48:
                    f3a.x(iArr[i6], (List) unsafe.getObject(obj, j), xi9Var, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    c3a m2 = gc7Var.m(i6);
                    Class cls4 = f3a.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            xi9Var.U(i20, list4.get(i21), m2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = gc7Var.b[(i6 / 3) << 1];
                        gc7Var.m.getClass();
                        lp3 lp3Var = ((yq6) obj2).a;
                        for (Map.Entry entry : ((zq6) object2).entrySet()) {
                            jn2Var.A(i8, 2);
                            jn2Var.C(yq6.a(lp3Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            se4.b(jn2Var, (wdd) lp3Var.b, i, key);
                            se4.b(jn2Var, (ydd) lp3Var.c, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 51:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.s(i8, Double.doubleToRawLongBits(((Double) jkc.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 52:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.q(i8, Float.floatToRawIntBits(((Float) jkc.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 53:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 54:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 55:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 56:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 57:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 58:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.n(i8, ((Boolean) jkc.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 59:
                    if (gc7Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            jn2Var.y(i8, (String) object3);
                        } else {
                            jn2Var.o(i8, (z61) object3);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 60:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.x(i8, (p3) unsafe.getObject(obj, j), gc7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 61:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.o(i8, (z61) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 62:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.B(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 63:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 64:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 65:
                    if (gc7Var.q(i8, i6, obj)) {
                        jn2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 66:
                    if (gc7Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        jn2Var.B(i8, (y << 1) ^ (y >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 67:
                    if (gc7Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        jn2Var.D(i8, (z << (i == 1 ? 1L : 0L)) ^ (z >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 68:
                    if (gc7Var.q(i8, i6, obj)) {
                        xi9Var.U(i8, unsafe.getObject(obj, j), gc7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                default:
                    i6 += 3;
                    i4 = 1048575;
            }
            gc7Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        gc7Var.l.getClass();
        ((zy4) obj).unknownFields.d(xi9Var);
    }

    public final boolean j(zy4 zy4Var, zy4 zy4Var2, int i) {
        if (n(i, zy4Var) == n(i, zy4Var2)) {
            return true;
        }
        return false;
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (jkc.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        nfc.e();
    }

    public final c3a m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        c3a c3aVar = (c3a) objArr[i2];
        if (c3aVar != null) {
            return c3aVar;
        }
        c3a a = t59.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean n(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.n(int, java.lang.Object):boolean");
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
        if (jkc.f(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.ta4 r11, defpackage.lg0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.r(java.lang.Object, int, java.lang.Object, ta4, lg0):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (!n(i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            c3a m = m(i);
            if (!n(i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    zy4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                zy4 a2 = m.a();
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
            c3a m = m(i);
            if (!q(i2, i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    zy4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                zy4 a2 = m.a();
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
        c3a m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        zy4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        c3a m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        zy4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
