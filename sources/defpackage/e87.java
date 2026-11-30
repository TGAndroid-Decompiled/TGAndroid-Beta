package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
public final class e87 implements wx9 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final bw4 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final fo7 j;
    public final n96 k;
    public final rdc l;
    public final qm6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public e87(int[] iArr, Object[] objArr, int i, int i2, bw4 bw4Var, int[] iArr2, int i3, int i4, fo7 fo7Var, n96 n96Var, rdc rdcVar, h84 h84Var, qm6 qm6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = tn8.A(bw4Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = fo7Var;
        this.k = n96Var;
        this.l = rdcVar;
        this.e = bw4Var;
        this.m = qm6Var;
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
            StringBuilder p = tn8.p("Field ", str, " for ");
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
        if (obj instanceof bw4) {
            return ((bw4) obj).g();
        }
        return true;
    }

    public static defpackage.e87 w(defpackage.j69 r32, defpackage.fo7 r33, defpackage.n96 r34, defpackage.rdc r35, defpackage.h84 r36, defpackage.qm6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.w(j69, fo7, n96, rdc, h84, qm6):e87");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) bec.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) bec.h(j, obj)).longValue();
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

    public final void B(Object obj, long j, cf0 cf0Var, wx9 wx9Var, g84 g84Var) {
        int u;
        this.k.getClass();
        rt5 a = n96.a(j, obj);
        fl2 fl2Var = (fl2) cf0Var.d;
        int i = cf0Var.a;
        if ((i & 7) == 3) {
            do {
                bw4 a2 = wx9Var.a();
                cf0Var.e(a2, wx9Var, g84Var);
                wx9Var.c(a2);
                a.add(a2);
                if (!fl2Var.c() && cf0Var.c == 0) {
                    u = fl2Var.u();
                } else {
                    return;
                }
            } while (u == i);
            cf0Var.c = u;
            return;
        }
        throw eu5.b();
    }

    public final void C(Object obj, int i, cf0 cf0Var, wx9 wx9Var, g84 g84Var) {
        int u;
        this.k.getClass();
        rt5 a = n96.a(i & 1048575, obj);
        fl2 fl2Var = (fl2) cf0Var.d;
        int i2 = cf0Var.a;
        if ((i2 & 7) == 2) {
            do {
                bw4 a2 = wx9Var.a();
                cf0Var.f(a2, wx9Var, g84Var);
                wx9Var.c(a2);
                a.add(a2);
                if (!fl2Var.c() && cf0Var.c == 0) {
                    u = fl2Var.u();
                } else {
                    return;
                }
            } while (u == i2);
            cf0Var.c = u;
            return;
        }
        throw eu5.b();
    }

    public final void D(int i, cf0 cf0Var, Object obj) {
        fl2 fl2Var = (fl2) cf0Var.d;
        if ((536870912 & i) != 0) {
            cf0Var.B(2);
            bec.o(i & 1048575, obj, fl2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (this.f) {
            cf0Var.B(2);
            bec.o(i2, obj, fl2Var.s());
            return;
        }
        bec.o(i2, obj, cf0Var.h());
    }

    public final void E(int i, cf0 cf0Var, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        n96 n96Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            n96Var.getClass();
            cf0Var.v(n96.a(i2, obj), true);
            return;
        }
        n96Var.getClass();
        cf0Var.v(n96.a(i2, obj), false);
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        bec.m(j, obj, bec.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        bec.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override
    public final bw4 a() {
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
                                aec aecVar = bec.c;
                                obj3 = obj;
                                aecVar.f(obj3, j, aecVar.b(j, obj2));
                                G(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 1:
                            if (n(i, obj2)) {
                                aec aecVar2 = bec.c;
                                aecVar2.g(obj, j, aecVar2.c(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i, obj2)) {
                                bec.n(obj, j, bec.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i, obj2)) {
                                bec.n(obj, j, bec.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i, obj2)) {
                                bec.n(obj, j, bec.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 6:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 7:
                            if (n(i, obj2)) {
                                aec aecVar3 = bec.c;
                                aecVar3.d(obj, j, aecVar3.a(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i, obj2)) {
                                bec.o(j, obj, bec.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(i, obj, obj2);
                            break;
                        case 10:
                            if (n(i, obj2)) {
                                bec.o(j, obj, bec.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i, obj2)) {
                                bec.n(obj, j, bec.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i, obj2)) {
                                bec.m(j, obj, bec.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 16:
                            if (n(i, obj2)) {
                                bec.n(obj, j, bec.g(j, obj2));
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
                            rt5 rt5Var = (rt5) bec.h(j, obj);
                            rt5 rt5Var2 = (rt5) bec.h(j, obj2);
                            int size = rt5Var.size();
                            int size2 = rt5Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((t3) rt5Var).a) {
                                    rt5Var = ((e09) rt5Var).j(size2 + size);
                                }
                                rt5Var.addAll(rt5Var2);
                            }
                            if (size > 0) {
                                rt5Var2 = rt5Var;
                            }
                            bec.o(j, obj, rt5Var2);
                            break;
                        case 50:
                            Class cls = zx9.a;
                            Object h = bec.h(j, obj);
                            Object h2 = bec.h(j, obj2);
                            this.m.getClass();
                            bec.o(j, obj, qm6.a(h, h2));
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
                                bec.o(j, obj, bec.h(j, obj2));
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
                                bec.o(j, obj, bec.h(j, obj2));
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
                    zx9.k(this.l, obj, obj2);
                    return;
                }
            }
        } else {
            wd6.h(obj, "Mutating immutable message: ");
        }
    }

    @Override
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof bw4) {
                bw4 bw4Var = (bw4) obj;
                bw4Var.k(Integer.MAX_VALUE);
                bw4Var.memoizedHashCode = 0;
                bw4Var.h();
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
                                t3 t3Var = (t3) ((rt5) bec.h(j, obj));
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
                                    ((pm6) object).a = false;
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
            qdc qdcVar = ((bw4) obj).unknownFields;
            if (qdcVar.e) {
                qdcVar.e = false;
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
                                    Object h = bec.h(J & 1048575, obj);
                                    this.m.getClass();
                                    pm6 pm6Var = (pm6) h;
                                    if (pm6Var.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((n7d) ((om6) this.b[(i2 / 3) << 1]).a.c).a == q7d.r) {
                                            wx9 wx9Var = null;
                                            for (Object obj2 : pm6Var.values()) {
                                                if (wx9Var == null) {
                                                    wx9Var = d09.c.a(obj2.getClass());
                                                }
                                                if (!wx9Var.d(obj2)) {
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
                            if (q(i8, i2, obj) && !m(i2).d(bec.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) bec.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        wx9 m = m(i2);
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
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(bec.h(J & 1048575, obj))) {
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
    public final boolean e(defpackage.bw4 r12, defpackage.bw4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.e(bw4, bw4):boolean");
    }

    @Override
    public final int f(defpackage.bw4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.f(bw4):int");
    }

    @Override
    public final void g(Object obj, pdd pddVar) {
        int i;
        int i2;
        int i3;
        e87 e87Var = this;
        pddVar.getClass();
        hl2 hl2Var = (hl2) pddVar.b;
        int[] iArr = e87Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = e87Var.J(i6);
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
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.s(i8, Double.doubleToRawLongBits(bec.c.b(j, obj)));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 1:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.q(i8, Float.floatToRawIntBits(bec.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.n(i8, bec.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            hl2Var.y(i8, (String) object);
                            break;
                        } else {
                            hl2Var.o(i8, (o51) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.x(i8, (p3) unsafe.getObject(obj, j), e87Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 10:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.o(i8, (o51) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        hl2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        hl2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        hl2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (e87Var.o(obj, i6, i5, i7, i3)) {
                        pddVar.s1(i8, unsafe.getObject(obj, j), e87Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 18:
                    zx9.n(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 19:
                    zx9.r(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 20:
                    zx9.t(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 21:
                    zx9.z(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 22:
                    zx9.s(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 23:
                    zx9.q(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 24:
                    zx9.p(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 25:
                    zx9.m(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = zx9.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        if (list instanceof q46) {
                            q46 q46Var = (q46) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = q46Var.a();
                                if (a instanceof String) {
                                    hl2Var.y(i13, (String) a);
                                } else {
                                    hl2Var.o(i13, (o51) a);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                hl2Var.y(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    wx9 m = e87Var.m(i6);
                    Class cls2 = zx9.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            hl2Var.x(i16, (p3) list2.get(i17), m);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = zx9.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            hl2Var.o(i18, (o51) list3.get(i19));
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 29:
                    zx9.y(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 30:
                    zx9.o(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 31:
                    zx9.u(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 32:
                    zx9.v(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 33:
                    zx9.w(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 34:
                    zx9.x(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 35:
                    zx9.n(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 36:
                    zx9.r(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 37:
                    zx9.t(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 38:
                    zx9.z(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 39:
                    zx9.s(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 40:
                    zx9.q(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 41:
                    zx9.p(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 42:
                    zx9.m(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 43:
                    zx9.y(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 44:
                    zx9.o(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 45:
                    zx9.u(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 46:
                    zx9.v(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 47:
                    zx9.w(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 48:
                    zx9.x(iArr[i6], (List) unsafe.getObject(obj, j), pddVar, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    wx9 m2 = e87Var.m(i6);
                    Class cls4 = zx9.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            pddVar.s1(i20, list4.get(i21), m2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = e87Var.b[(i6 / 3) << 1];
                        e87Var.m.getClass();
                        cn3 cn3Var = ((om6) obj2).a;
                        for (Map.Entry entry : ((pm6) object2).entrySet()) {
                            hl2Var.A(i8, 2);
                            hl2Var.C(om6.a(cn3Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            vb4.b(hl2Var, (l7d) cn3Var.b, i, key);
                            vb4.b(hl2Var, (n7d) cn3Var.c, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 51:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.s(i8, Double.doubleToRawLongBits(((Double) bec.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 52:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.q(i8, Float.floatToRawIntBits(((Float) bec.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 53:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 54:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 55:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 56:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 57:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 58:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.n(i8, ((Boolean) bec.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 59:
                    if (e87Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            hl2Var.y(i8, (String) object3);
                        } else {
                            hl2Var.o(i8, (o51) object3);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 60:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.x(i8, (p3) unsafe.getObject(obj, j), e87Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 61:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.o(i8, (o51) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 62:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.B(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 63:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 64:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 65:
                    if (e87Var.q(i8, i6, obj)) {
                        hl2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 66:
                    if (e87Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        hl2Var.B(i8, (y << 1) ^ (y >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 67:
                    if (e87Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        hl2Var.D(i8, (z << (i == 1 ? 1L : 0L)) ^ (z >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 68:
                    if (e87Var.q(i8, i6, obj)) {
                        pddVar.s1(i8, unsafe.getObject(obj, j), e87Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                default:
                    i6 += 3;
                    i4 = 1048575;
            }
            e87Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        e87Var.l.getClass();
        ((bw4) obj).unknownFields.d(pddVar);
    }

    @Override
    public final int h(bw4 bw4Var) {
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
        e87 e87Var = this;
        bw4 bw4Var2 = bw4Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = e87Var.a;
            if (i8 < iArr.length) {
                int J = e87Var.J(i8);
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
                            i9 = unsafe.getInt(bw4Var2, i14);
                        }
                        i11 = i14;
                    }
                    i = 1 << (i13 >>> 20);
                } else {
                    i = 0;
                }
                long j = J & 1048575;
                if (I >= wb4.b.a) {
                    byte b = wb4.c.a;
                }
                switch (I) {
                    case 0:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g = hl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g2 = hl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 2:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            long j2 = unsafe.getLong(bw4Var2, j);
                            g3 = hl2.g(i12);
                            i2 = hl2.i(j2);
                            i10 += i2 + g3;
                        }
                        e87Var = this;
                        break;
                    case 3:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            long j3 = unsafe.getLong(bw4Var2, j);
                            g3 = hl2.g(i12);
                            i2 = hl2.i(j3);
                            i10 += i2 + g3;
                        }
                        e87Var = this;
                        break;
                    case 4:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            int i15 = unsafe.getInt(bw4Var2, j);
                            g4 = hl2.g(i12);
                            i3 = hl2.i(i15);
                            i10 += i3 + g4;
                        }
                        e87Var = this;
                        break;
                    case 5:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g5 = hl2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 6:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g2 = hl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 7:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g6 = hl2.g(i12) + 1;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 8:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            Object object = unsafe.getObject(bw4Var2, j);
                            if (object instanceof o51) {
                                int g17 = hl2.g(i12);
                                int size3 = ((o51) object).size();
                                f = uv6.f(size3, size3, g17, i10);
                            } else {
                                f = hl2.f((String) object) + hl2.g(i12) + i10;
                            }
                            i10 = f;
                        }
                        e87Var = this;
                        break;
                    case 9:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            Object object2 = unsafe.getObject(bw4Var2, j);
                            wx9 m = e87Var.m(i8);
                            Class cls = zx9.a;
                            g7 = hl2.g(i12);
                            a = ((p3) object2).a(m);
                            i10 = uv6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            int g18 = hl2.g(i12);
                            int size4 = ((o51) unsafe.getObject(bw4Var2, j)).size();
                            i10 = uv6.f(size4, size4, g18, i10);
                        }
                        e87Var = this;
                        break;
                    case 11:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            int i16 = unsafe.getInt(bw4Var2, j);
                            g4 = hl2.g(i12);
                            i3 = hl2.h(i16);
                            i10 += i3 + g4;
                        }
                        e87Var = this;
                        break;
                    case 12:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            int i17 = unsafe.getInt(bw4Var2, j);
                            g4 = hl2.g(i12);
                            i3 = hl2.i(i17);
                            i10 += i3 + g4;
                        }
                        e87Var = this;
                        break;
                    case 13:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g2 = hl2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 14:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            g5 = hl2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        e87Var = this;
                        bw4Var2 = bw4Var;
                        break;
                    case 15:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            int i18 = unsafe.getInt(bw4Var2, j);
                            g4 = hl2.g(i12);
                            i3 = hl2.h((i18 << 1) ^ (i18 >> 31));
                            i10 += i3 + g4;
                        }
                        e87Var = this;
                        break;
                    case 16:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            long j4 = unsafe.getLong(bw4Var2, j);
                            g3 = hl2.g(i12);
                            i2 = hl2.i((j4 << 1) ^ (j4 >> 63));
                            i10 += i2 + g3;
                        }
                        e87Var = this;
                        break;
                    case 17:
                        if (e87Var.o(bw4Var2, i8, i11, i9, i)) {
                            wx9 m2 = e87Var.m(i8);
                            g8 = hl2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(bw4Var2, j)).a(m2);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c = zx9.c(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 19:
                        c = zx9.b(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(bw4Var2, j);
                        Class cls2 = zx9.a;
                        if (list.size() != 0) {
                            g9 = (hl2.g(i12) * list.size()) + zx9.e(list);
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 21:
                        List list2 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls3 = zx9.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = zx9.i(list2);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 22:
                        List list3 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls4 = zx9.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = zx9.d(list3);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 23:
                        c = zx9.c(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 24:
                        c = zx9.b(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 25:
                        Class cls5 = zx9.a;
                        int size5 = ((List) unsafe.getObject(bw4Var2, j)).size();
                        if (size5 == 0) {
                            g11 = 0;
                        } else {
                            g11 = (hl2.g(i12) + 1) * size5;
                        }
                        i10 += g11;
                        break;
                    case 26:
                        List list4 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls6 = zx9.a;
                        int size6 = list4.size();
                        if (size6 != 0) {
                            g9 = hl2.g(i12) * size6;
                            if (list4 instanceof q46) {
                                q46 q46Var = (q46) list4;
                                for (int i19 = 0; i19 < size6; i19++) {
                                    Object a3 = q46Var.a();
                                    if (a3 instanceof o51) {
                                        int size7 = ((o51) a3).size();
                                        g9 = hl2.h(size7) + size7 + g9;
                                    } else {
                                        g9 = hl2.f((String) a3) + g9;
                                    }
                                }
                            } else {
                                for (int i20 = 0; i20 < size6; i20++) {
                                    Object obj = list4.get(i20);
                                    if (obj instanceof o51) {
                                        int size8 = ((o51) obj).size();
                                        g9 = hl2.h(size8) + size8 + g9;
                                    } else {
                                        g9 = hl2.f((String) obj) + g9;
                                    }
                                }
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 27:
                        List list5 = (List) unsafe.getObject(bw4Var2, j);
                        wx9 m3 = e87Var.m(i8);
                        Class cls7 = zx9.a;
                        int size9 = list5.size();
                        if (size9 == 0) {
                            g12 = 0;
                        } else {
                            g12 = hl2.g(i12) * size9;
                            for (int i21 = 0; i21 < size9; i21++) {
                                int a4 = ((p3) list5.get(i21)).a(m3);
                                g12 += hl2.h(a4) + a4;
                            }
                        }
                        i10 += g12;
                        break;
                    case 28:
                        List list6 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls8 = zx9.a;
                        int size10 = list6.size();
                        if (size10 != 0) {
                            g9 = hl2.g(i12) * size10;
                            for (int i22 = 0; i22 < list6.size(); i22++) {
                                int size11 = ((o51) list6.get(i22)).size();
                                g9 += hl2.h(size11) + size11;
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 29:
                        List list7 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls9 = zx9.a;
                        size = list7.size();
                        if (size != 0) {
                            i4 = zx9.h(list7);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 30:
                        List list8 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls10 = zx9.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = zx9.a(list8);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 31:
                        c = zx9.b(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 32:
                        c = zx9.c(i12, (List) unsafe.getObject(bw4Var2, j));
                        i10 += c;
                        break;
                    case 33:
                        List list9 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls11 = zx9.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = zx9.f(list9);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 34:
                        List list10 = (List) unsafe.getObject(bw4Var2, j);
                        Class cls12 = zx9.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = zx9.g(list10);
                            g10 = hl2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 35:
                        Class cls13 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        Class cls14 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = zx9.e((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = zx9.i((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = zx9.d((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        Class cls15 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        Class cls16 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls17 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size();
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = zx9.h((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = zx9.a((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        Class cls18 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        Class cls19 = zx9.a;
                        size2 = ((List) unsafe.getObject(bw4Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = zx9.f((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = zx9.g((List) unsafe.getObject(bw4Var2, j));
                        if (size2 > 0) {
                            g13 = hl2.g(i12);
                            i10 = uv6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list11 = (List) unsafe.getObject(bw4Var2, j);
                        wx9 m4 = e87Var.m(i8);
                        Class cls20 = zx9.a;
                        int size12 = list11.size();
                        if (size12 == 0) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i23 = 0; i23 < size12; i23++) {
                                i5 += ((p3) list11.get(i23)).a(m4) + (hl2.g(i12) << 1);
                            }
                        }
                        i10 += i5;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(bw4Var2, j);
                        Object obj2 = e87Var.b[(i8 / 3) << 1];
                        e87Var.m.getClass();
                        pm6 pm6Var = (pm6) object3;
                        om6 om6Var = (om6) obj2;
                        if (!pm6Var.isEmpty()) {
                            g9 = 0;
                            for (Map.Entry entry : pm6Var.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                om6Var.getClass();
                                int g19 = hl2.g(i12);
                                int a5 = om6.a(om6Var.a, key, value);
                                g9 = uv6.f(a5, a5, g19, g9);
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 51:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g = hl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g14 = hl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            long z = z(j, bw4Var2);
                            g15 = hl2.g(i12);
                            i6 = hl2.i(z);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            long z2 = z(j, bw4Var2);
                            g15 = hl2.g(i12);
                            i6 = hl2.i(z2);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            int y = y(j, bw4Var2);
                            g16 = hl2.g(i12);
                            i7 = hl2.i(y);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g = hl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g14 = hl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            c = hl2.g(i12) + 1;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            Object object4 = unsafe.getObject(bw4Var2, j);
                            if (object4 instanceof o51) {
                                int g20 = hl2.g(i12);
                                int size13 = ((o51) object4).size();
                                f2 = uv6.f(size13, size13, g20, i10);
                            } else {
                                f2 = hl2.f((String) object4) + hl2.g(i12) + i10;
                            }
                            i10 = f2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            Object object5 = unsafe.getObject(bw4Var2, j);
                            wx9 m5 = e87Var.m(i8);
                            Class cls21 = zx9.a;
                            g7 = hl2.g(i12);
                            a = ((p3) object5).a(m5);
                            i10 = uv6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            int g21 = hl2.g(i12);
                            int size14 = ((o51) unsafe.getObject(bw4Var2, j)).size();
                            i10 = uv6.f(size14, size14, g21, i10);
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            int y2 = y(j, bw4Var2);
                            g16 = hl2.g(i12);
                            i7 = hl2.h(y2);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            int y3 = y(j, bw4Var2);
                            g16 = hl2.g(i12);
                            i7 = hl2.i(y3);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g14 = hl2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            g = hl2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            int y4 = y(j, bw4Var2);
                            g16 = hl2.g(i12);
                            i7 = hl2.h((y4 << 1) ^ (y4 >> 31));
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            long z3 = z(j, bw4Var2);
                            g15 = hl2.g(i12);
                            i6 = hl2.i((z3 << 1) ^ (z3 >> 63));
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (e87Var.q(i12, i8, bw4Var2)) {
                            wx9 m6 = e87Var.m(i8);
                            g8 = hl2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(bw4Var2, j)).a(m6);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                }
                i8 += 3;
            } else {
                e87Var.l.getClass();
                return bw4Var2.unknownFields.b() + i10;
            }
        }
    }

    @Override
    public final void i(java.lang.Object r21, defpackage.cf0 r22, defpackage.g84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.i(java.lang.Object, cf0, g84):void");
    }

    public final boolean j(bw4 bw4Var, bw4 bw4Var2, int i) {
        if (n(i, bw4Var) == n(i, bw4Var2)) {
            return true;
        }
        return false;
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (bec.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        fhc.d();
    }

    public final wx9 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        wx9 wx9Var = (wx9) objArr[i2];
        if (wx9Var != null) {
            return wx9Var;
        }
        wx9 a = d09.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean n(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.n(int, java.lang.Object):boolean");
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
        if (bec.f(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.g84 r11, defpackage.cf0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.r(java.lang.Object, int, java.lang.Object, g84, cf0):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (!n(i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            wx9 m = m(i);
            if (!n(i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    bw4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                bw4 a2 = m.a();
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
            wx9 m = m(i);
            if (!q(i2, i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    bw4 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                bw4 a2 = m.a();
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
        wx9 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        bw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        wx9 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        bw4 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
