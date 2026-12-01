package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
public final class e97 implements vy9 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xw4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ep7 j;
    public final la6 k;
    public final tec l;
    public final nn6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public e97(int[] iArr, Object[] objArr, int i, int i2, xw4 xw4Var, int[] iArr2, int i3, int i4, ep7 ep7Var, la6 la6Var, tec tecVar, c94 c94Var, nn6 nn6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = vo8.A(xw4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ep7Var;
        this.k = la6Var;
        this.l = tecVar;
        this.e = xw4Var;
        this.m = nn6Var;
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
            StringBuilder p = vo8.p("Field ", str, " for ");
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
        if (obj instanceof xw4) {
            return ((xw4) obj).g();
        }
        return true;
    }

    public static defpackage.e97 w(defpackage.i79 r32, defpackage.ep7 r33, defpackage.la6 r34, defpackage.tec r35, defpackage.c94 r36, defpackage.nn6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.w(i79, ep7, la6, tec, c94, nn6):e97");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) dfc.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) dfc.h(j, obj)).longValue();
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

    public final void B(Object obj, long j, mf0 mf0Var, vy9 vy9Var, b94 b94Var) {
        int u;
        this.k.getClass();
        ou5 a = la6.a(j, obj);
        yl2 yl2Var = (yl2) mf0Var.d;
        int i = mf0Var.a;
        if ((i & 7) == 3) {
            do {
                xw4 a2 = vy9Var.a();
                mf0Var.e(a2, vy9Var, b94Var);
                vy9Var.c(a2);
                a.add(a2);
                if (!yl2Var.c() && mf0Var.c == 0) {
                    u = yl2Var.u();
                } else {
                    return;
                }
            } while (u == i);
            mf0Var.c = u;
            return;
        }
        throw bv5.b();
    }

    public final void C(Object obj, int i, mf0 mf0Var, vy9 vy9Var, b94 b94Var) {
        int u;
        this.k.getClass();
        ou5 a = la6.a(i & 1048575, obj);
        yl2 yl2Var = (yl2) mf0Var.d;
        int i2 = mf0Var.a;
        if ((i2 & 7) == 2) {
            do {
                xw4 a2 = vy9Var.a();
                mf0Var.f(a2, vy9Var, b94Var);
                vy9Var.c(a2);
                a.add(a2);
                if (!yl2Var.c() && mf0Var.c == 0) {
                    u = yl2Var.u();
                } else {
                    return;
                }
            } while (u == i2);
            mf0Var.c = u;
            return;
        }
        throw bv5.b();
    }

    public final void D(int i, mf0 mf0Var, Object obj) {
        yl2 yl2Var = (yl2) mf0Var.d;
        if ((536870912 & i) != 0) {
            mf0Var.B(2);
            dfc.o(i & 1048575, obj, yl2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (this.f) {
            mf0Var.B(2);
            dfc.o(i2, obj, yl2Var.s());
            return;
        }
        dfc.o(i2, obj, mf0Var.h());
    }

    public final void E(int i, mf0 mf0Var, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        la6 la6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            la6Var.getClass();
            mf0Var.v(la6.a(i2, obj), true);
            return;
        }
        la6Var.getClass();
        mf0Var.v(la6.a(i2, obj), false);
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        dfc.m(j, obj, dfc.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        dfc.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override
    public final xw4 a() {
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
                                cfc cfcVar = dfc.c;
                                obj3 = obj;
                                cfcVar.f(obj3, j, cfcVar.b(j, obj2));
                                G(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 1:
                            if (n(i, obj2)) {
                                cfc cfcVar2 = dfc.c;
                                cfcVar2.g(obj, j, cfcVar2.c(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i, obj2)) {
                                dfc.n(obj, j, dfc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i, obj2)) {
                                dfc.n(obj, j, dfc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i, obj2)) {
                                dfc.n(obj, j, dfc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 6:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 7:
                            if (n(i, obj2)) {
                                cfc cfcVar3 = dfc.c;
                                cfcVar3.d(obj, j, cfcVar3.a(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i, obj2)) {
                                dfc.o(j, obj, dfc.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(i, obj, obj2);
                            break;
                        case 10:
                            if (n(i, obj2)) {
                                dfc.o(j, obj, dfc.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i, obj2)) {
                                dfc.n(obj, j, dfc.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i, obj2)) {
                                dfc.m(j, obj, dfc.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 16:
                            if (n(i, obj2)) {
                                dfc.n(obj, j, dfc.g(j, obj2));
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
                            ou5 ou5Var = (ou5) dfc.h(j, obj);
                            ou5 ou5Var2 = (ou5) dfc.h(j, obj2);
                            int size = ou5Var.size();
                            int size2 = ou5Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((t3) ou5Var).a) {
                                    ou5Var = ((e19) ou5Var).j(size2 + size);
                                }
                                ou5Var.addAll(ou5Var2);
                            }
                            if (size > 0) {
                                ou5Var2 = ou5Var;
                            }
                            dfc.o(j, obj, ou5Var2);
                            break;
                        case 50:
                            Class cls = yy9.a;
                            Object h = dfc.h(j, obj);
                            Object h2 = dfc.h(j, obj2);
                            this.m.getClass();
                            dfc.o(j, obj, nn6.a(h, h2));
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
                                dfc.o(j, obj, dfc.h(j, obj2));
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
                                dfc.o(j, obj, dfc.h(j, obj2));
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
                    yy9.k(this.l, obj, obj2);
                    return;
                }
            }
        } else {
            te6.h(obj, "Mutating immutable message: ");
        }
    }

    @Override
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof xw4) {
                xw4 xw4Var = (xw4) obj;
                xw4Var.k(Integer.MAX_VALUE);
                xw4Var.memoizedHashCode = 0;
                xw4Var.h();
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
                                t3 t3Var = (t3) ((ou5) dfc.h(j, obj));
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
                                    ((mn6) object).a = false;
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
            sec secVar = ((xw4) obj).unknownFields;
            if (secVar.e) {
                secVar.e = false;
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
                                    Object h = dfc.h(J & 1048575, obj);
                                    this.m.getClass();
                                    mn6 mn6Var = (mn6) h;
                                    if (mn6Var.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((o8d) ((ln6) this.b[(i2 / 3) << 1]).a.c).a == r8d.r) {
                                            vy9 vy9Var = null;
                                            for (Object obj2 : mn6Var.values()) {
                                                if (vy9Var == null) {
                                                    vy9Var = d19.c.a(obj2.getClass());
                                                }
                                                if (!vy9Var.d(obj2)) {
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
                            if (q(i8, i2, obj) && !m(i2).d(dfc.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) dfc.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        vy9 m = m(i2);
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
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(dfc.h(J & 1048575, obj))) {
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
    public final boolean e(defpackage.xw4 r12, defpackage.xw4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.e(xw4, xw4):boolean");
    }

    @Override
    public final int f(defpackage.xw4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.f(xw4):int");
    }

    @Override
    public final int g(xw4 xw4Var) {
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
        e97 e97Var = this;
        xw4 xw4Var2 = xw4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = e97Var.a;
            if (i8 < iArr.length) {
                int J = e97Var.J(i8);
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
                            i9 = unsafe.getInt(xw4Var2, i14);
                        }
                        i11 = i14;
                    }
                    i = 1 << (i13 >>> 20);
                } else {
                    i = 0;
                }
                long j = J & 1048575;
                if (I >= rc4.b.a) {
                    byte b = rc4.c.a;
                }
                switch (I) {
                    case 0:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g = am2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g2 = am2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 2:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            long j2 = unsafe.getLong(xw4Var2, j);
                            g3 = am2.g(i12);
                            i2 = am2.i(j2);
                            i10 += i2 + g3;
                        }
                        e97Var = this;
                        break;
                    case 3:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            long j3 = unsafe.getLong(xw4Var2, j);
                            g3 = am2.g(i12);
                            i2 = am2.i(j3);
                            i10 += i2 + g3;
                        }
                        e97Var = this;
                        break;
                    case 4:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            int i15 = unsafe.getInt(xw4Var2, j);
                            g4 = am2.g(i12);
                            i3 = am2.i(i15);
                            i10 += i3 + g4;
                        }
                        e97Var = this;
                        break;
                    case 5:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g5 = am2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 6:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g2 = am2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 7:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g6 = am2.g(i12) + 1;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 8:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            Object object = unsafe.getObject(xw4Var2, j);
                            if (object instanceof z51) {
                                int g17 = am2.g(i12);
                                int size3 = ((z51) object).size();
                                f = rw6.f(size3, size3, g17, i10);
                            } else {
                                f = am2.f((String) object) + am2.g(i12) + i10;
                            }
                            i10 = f;
                        }
                        e97Var = this;
                        break;
                    case 9:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            Object object2 = unsafe.getObject(xw4Var2, j);
                            vy9 m = e97Var.m(i8);
                            Class cls = yy9.a;
                            g7 = am2.g(i12);
                            a = ((p3) object2).a(m);
                            i10 = rw6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            int g18 = am2.g(i12);
                            int size4 = ((z51) unsafe.getObject(xw4Var2, j)).size();
                            i10 = rw6.f(size4, size4, g18, i10);
                        }
                        e97Var = this;
                        break;
                    case 11:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            int i16 = unsafe.getInt(xw4Var2, j);
                            g4 = am2.g(i12);
                            i3 = am2.h(i16);
                            i10 += i3 + g4;
                        }
                        e97Var = this;
                        break;
                    case 12:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            int i17 = unsafe.getInt(xw4Var2, j);
                            g4 = am2.g(i12);
                            i3 = am2.i(i17);
                            i10 += i3 + g4;
                        }
                        e97Var = this;
                        break;
                    case 13:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g2 = am2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 14:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            g5 = am2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        e97Var = this;
                        xw4Var2 = xw4Var;
                        break;
                    case 15:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            int i18 = unsafe.getInt(xw4Var2, j);
                            g4 = am2.g(i12);
                            i3 = am2.h((i18 << 1) ^ (i18 >> 31));
                            i10 += i3 + g4;
                        }
                        e97Var = this;
                        break;
                    case 16:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            long j4 = unsafe.getLong(xw4Var2, j);
                            g3 = am2.g(i12);
                            i2 = am2.i((j4 << 1) ^ (j4 >> 63));
                            i10 += i2 + g3;
                        }
                        e97Var = this;
                        break;
                    case 17:
                        if (e97Var.o(xw4Var2, i8, i11, i9, i)) {
                            vy9 m2 = e97Var.m(i8);
                            g8 = am2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(xw4Var2, j)).a(m2);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c = yy9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 19:
                        c = yy9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(xw4Var2, j);
                        Class cls2 = yy9.a;
                        if (list.size() != 0) {
                            g9 = (am2.g(i12) * list.size()) + yy9.e(list);
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 21:
                        List list2 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls3 = yy9.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = yy9.i(list2);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 22:
                        List list3 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls4 = yy9.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = yy9.d(list3);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 23:
                        c = yy9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 24:
                        c = yy9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 25:
                        Class cls5 = yy9.a;
                        int size5 = ((List) unsafe.getObject(xw4Var2, j)).size();
                        if (size5 == 0) {
                            g11 = 0;
                        } else {
                            g11 = (am2.g(i12) + 1) * size5;
                        }
                        i10 += g11;
                        break;
                    case 26:
                        List list4 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls6 = yy9.a;
                        int size6 = list4.size();
                        if (size6 != 0) {
                            g9 = am2.g(i12) * size6;
                            if (list4 instanceof n56) {
                                n56 n56Var = (n56) list4;
                                for (int i19 = 0; i19 < size6; i19++) {
                                    Object a3 = n56Var.a();
                                    if (a3 instanceof z51) {
                                        int size7 = ((z51) a3).size();
                                        g9 = am2.h(size7) + size7 + g9;
                                    } else {
                                        g9 = am2.f((String) a3) + g9;
                                    }
                                }
                            } else {
                                for (int i20 = 0; i20 < size6; i20++) {
                                    Object obj = list4.get(i20);
                                    if (obj instanceof z51) {
                                        int size8 = ((z51) obj).size();
                                        g9 = am2.h(size8) + size8 + g9;
                                    } else {
                                        g9 = am2.f((String) obj) + g9;
                                    }
                                }
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 27:
                        List list5 = (List) unsafe.getObject(xw4Var2, j);
                        vy9 m3 = e97Var.m(i8);
                        Class cls7 = yy9.a;
                        int size9 = list5.size();
                        if (size9 == 0) {
                            g12 = 0;
                        } else {
                            g12 = am2.g(i12) * size9;
                            for (int i21 = 0; i21 < size9; i21++) {
                                int a4 = ((p3) list5.get(i21)).a(m3);
                                g12 += am2.h(a4) + a4;
                            }
                        }
                        i10 += g12;
                        break;
                    case 28:
                        List list6 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls8 = yy9.a;
                        int size10 = list6.size();
                        if (size10 != 0) {
                            g9 = am2.g(i12) * size10;
                            for (int i22 = 0; i22 < list6.size(); i22++) {
                                int size11 = ((z51) list6.get(i22)).size();
                                g9 += am2.h(size11) + size11;
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 29:
                        List list7 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls9 = yy9.a;
                        size = list7.size();
                        if (size != 0) {
                            i4 = yy9.h(list7);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 30:
                        List list8 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls10 = yy9.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = yy9.a(list8);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 31:
                        c = yy9.b(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 32:
                        c = yy9.c(i12, (List) unsafe.getObject(xw4Var2, j));
                        i10 += c;
                        break;
                    case 33:
                        List list9 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls11 = yy9.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = yy9.f(list9);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 34:
                        List list10 = (List) unsafe.getObject(xw4Var2, j);
                        Class cls12 = yy9.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = yy9.g(list10);
                            g10 = am2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 35:
                        Class cls13 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        Class cls14 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = yy9.e((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = yy9.i((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = yy9.d((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        Class cls15 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        Class cls16 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls17 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size();
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = yy9.h((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = yy9.a((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        Class cls18 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        Class cls19 = yy9.a;
                        size2 = ((List) unsafe.getObject(xw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = yy9.f((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = yy9.g((List) unsafe.getObject(xw4Var2, j));
                        if (size2 > 0) {
                            g13 = am2.g(i12);
                            i10 = rw6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list11 = (List) unsafe.getObject(xw4Var2, j);
                        vy9 m4 = e97Var.m(i8);
                        Class cls20 = yy9.a;
                        int size12 = list11.size();
                        if (size12 == 0) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i23 = 0; i23 < size12; i23++) {
                                i5 += ((p3) list11.get(i23)).a(m4) + (am2.g(i12) << 1);
                            }
                        }
                        i10 += i5;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(xw4Var2, j);
                        Object obj2 = e97Var.b[(i8 / 3) << 1];
                        e97Var.m.getClass();
                        mn6 mn6Var = (mn6) object3;
                        ln6 ln6Var = (ln6) obj2;
                        if (!mn6Var.isEmpty()) {
                            g9 = 0;
                            for (Map.Entry entry : mn6Var.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                ln6Var.getClass();
                                int g19 = am2.g(i12);
                                int a5 = ln6.a(ln6Var.a, key, value);
                                g9 = rw6.f(a5, a5, g19, g9);
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 51:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g = am2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g14 = am2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            long z = z(j, xw4Var2);
                            g15 = am2.g(i12);
                            i6 = am2.i(z);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            long z2 = z(j, xw4Var2);
                            g15 = am2.g(i12);
                            i6 = am2.i(z2);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            int y = y(j, xw4Var2);
                            g16 = am2.g(i12);
                            i7 = am2.i(y);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g = am2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g14 = am2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            c = am2.g(i12) + 1;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            Object object4 = unsafe.getObject(xw4Var2, j);
                            if (object4 instanceof z51) {
                                int g20 = am2.g(i12);
                                int size13 = ((z51) object4).size();
                                f2 = rw6.f(size13, size13, g20, i10);
                            } else {
                                f2 = am2.f((String) object4) + am2.g(i12) + i10;
                            }
                            i10 = f2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            Object object5 = unsafe.getObject(xw4Var2, j);
                            vy9 m5 = e97Var.m(i8);
                            Class cls21 = yy9.a;
                            g7 = am2.g(i12);
                            a = ((p3) object5).a(m5);
                            i10 = rw6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            int g21 = am2.g(i12);
                            int size14 = ((z51) unsafe.getObject(xw4Var2, j)).size();
                            i10 = rw6.f(size14, size14, g21, i10);
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            int y2 = y(j, xw4Var2);
                            g16 = am2.g(i12);
                            i7 = am2.h(y2);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            int y3 = y(j, xw4Var2);
                            g16 = am2.g(i12);
                            i7 = am2.i(y3);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g14 = am2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            g = am2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            int y4 = y(j, xw4Var2);
                            g16 = am2.g(i12);
                            i7 = am2.h((y4 << 1) ^ (y4 >> 31));
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            long z3 = z(j, xw4Var2);
                            g15 = am2.g(i12);
                            i6 = am2.i((z3 << 1) ^ (z3 >> 63));
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (e97Var.q(i12, i8, xw4Var2)) {
                            vy9 m6 = e97Var.m(i8);
                            g8 = am2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(xw4Var2, j)).a(m6);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                }
                i8 += 3;
            } else {
                e97Var.l.getClass();
                return xw4Var2.unknownFields.b() + i10;
            }
        }
    }

    @Override
    public final void h(java.lang.Object r21, defpackage.mf0 r22, defpackage.b94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.h(java.lang.Object, mf0, b94):void");
    }

    @Override
    public final void i(Object obj, l25 l25Var) {
        int i;
        int i2;
        int i3;
        e97 e97Var = this;
        l25Var.getClass();
        am2 am2Var = (am2) l25Var.a;
        int[] iArr = e97Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = e97Var.J(i6);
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
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.s(i8, Double.doubleToRawLongBits(dfc.c.b(j, obj)));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 1:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, Float.floatToRawIntBits(dfc.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.n(i8, dfc.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            am2Var.y(i8, (String) object);
                            break;
                        } else {
                            am2Var.o(i8, (z51) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.x(i8, (p3) unsafe.getObject(obj, j), e97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 10:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.o(i8, (z51) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        am2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        am2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        am2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (e97Var.o(obj, i6, i5, i7, i3)) {
                        l25Var.R(i8, unsafe.getObject(obj, j), e97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 18:
                    yy9.n(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 19:
                    yy9.r(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 20:
                    yy9.t(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 21:
                    yy9.z(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 22:
                    yy9.s(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 23:
                    yy9.q(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 24:
                    yy9.p(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 25:
                    yy9.m(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = yy9.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        if (list instanceof n56) {
                            n56 n56Var = (n56) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = n56Var.a();
                                if (a instanceof String) {
                                    am2Var.y(i13, (String) a);
                                } else {
                                    am2Var.o(i13, (z51) a);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                am2Var.y(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    vy9 m = e97Var.m(i6);
                    Class cls2 = yy9.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            am2Var.x(i16, (p3) list2.get(i17), m);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = yy9.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            am2Var.o(i18, (z51) list3.get(i19));
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 29:
                    yy9.y(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 30:
                    yy9.o(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 31:
                    yy9.u(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 32:
                    yy9.v(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 33:
                    yy9.w(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 34:
                    yy9.x(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 35:
                    yy9.n(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 36:
                    yy9.r(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 37:
                    yy9.t(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 38:
                    yy9.z(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 39:
                    yy9.s(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 40:
                    yy9.q(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 41:
                    yy9.p(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 42:
                    yy9.m(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 43:
                    yy9.y(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 44:
                    yy9.o(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 45:
                    yy9.u(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 46:
                    yy9.v(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 47:
                    yy9.w(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 48:
                    yy9.x(iArr[i6], (List) unsafe.getObject(obj, j), l25Var, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    vy9 m2 = e97Var.m(i6);
                    Class cls4 = yy9.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            l25Var.R(i20, list4.get(i21), m2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = e97Var.b[(i6 / 3) << 1];
                        e97Var.m.getClass();
                        un3 un3Var = ((ln6) obj2).a;
                        for (Map.Entry entry : ((mn6) object2).entrySet()) {
                            am2Var.A(i8, 2);
                            am2Var.C(ln6.a(un3Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            qc4.b(am2Var, (m8d) un3Var.b, i, key);
                            qc4.b(am2Var, (o8d) un3Var.c, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 51:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, Double.doubleToRawLongBits(((Double) dfc.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 52:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, Float.floatToRawIntBits(((Float) dfc.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 53:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 54:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 55:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 56:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 57:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 58:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.n(i8, ((Boolean) dfc.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 59:
                    if (e97Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            am2Var.y(i8, (String) object3);
                        } else {
                            am2Var.o(i8, (z51) object3);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 60:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.x(i8, (p3) unsafe.getObject(obj, j), e97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 61:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.o(i8, (z51) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 62:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.B(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 63:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 64:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 65:
                    if (e97Var.q(i8, i6, obj)) {
                        am2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 66:
                    if (e97Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        am2Var.B(i8, (y << 1) ^ (y >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 67:
                    if (e97Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        am2Var.D(i8, (z << (i == 1 ? 1L : 0L)) ^ (z >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 68:
                    if (e97Var.q(i8, i6, obj)) {
                        l25Var.R(i8, unsafe.getObject(obj, j), e97Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                default:
                    i6 += 3;
                    i4 = 1048575;
            }
            e97Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        e97Var.l.getClass();
        ((xw4) obj).unknownFields.d(l25Var);
    }

    public final boolean j(xw4 xw4Var, xw4 xw4Var2, int i) {
        if (n(i, xw4Var) == n(i, xw4Var2)) {
            return true;
        }
        return false;
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (dfc.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        hic.d();
    }

    public final vy9 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        vy9 vy9Var = (vy9) objArr[i2];
        if (vy9Var != null) {
            return vy9Var;
        }
        vy9 a = d19.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean n(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.n(int, java.lang.Object):boolean");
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
        if (dfc.f(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.b94 r11, defpackage.mf0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e97.r(java.lang.Object, int, java.lang.Object, b94, mf0):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (!n(i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            vy9 m = m(i);
            if (!n(i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    xw4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                xw4 a2 = m.a();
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
            vy9 m = m(i);
            if (!q(i2, i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    xw4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                xw4 a2 = m.a();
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
        vy9 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        xw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        vy9 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        xw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
