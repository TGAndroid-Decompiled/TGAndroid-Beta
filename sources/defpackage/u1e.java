package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class u1e implements e5e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final ftd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final w2e k;
    public final cxd l;
    public final s8e m;
    public final g0e n;

    static {
        Unsafe unsafe;
        Logger logger = dae.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public u1e(int[] iArr, Object[] objArr, int i, int i2, int i3, ftd ftdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, w2e w2eVar, cxd cxdVar, s8e s8eVar, tpd tpdVar, g0e g0eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = w2eVar;
        this.l = cxdVar;
        this.m = s8eVar;
        this.f = ftdVar;
        this.n = g0eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) dae.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) dae.l(j, obj)).longValue();
    }

    public static int k(e5e e5eVar, int i, byte[] bArr, int i2, int i3, wud wudVar, dld dldVar) {
        int m = m(e5eVar, bArr, i2, i3, dldVar);
        while (true) {
            wudVar.add(dldVar.c);
            if (m >= i3) {
                break;
            }
            int d = daf.d(bArr, m, dldVar);
            if (i != dldVar.a) {
                break;
            }
            m = m(e5eVar, bArr, d, i3, dldVar);
        }
        return m;
    }

    public static int l(e5e e5eVar, byte[] bArr, int i, int i2, int i3, dld dldVar) {
        u1e u1eVar = (u1e) e5eVar;
        Object a = u1eVar.a();
        int j = u1eVar.j(a, bArr, i, i2, i3, dldVar);
        u1eVar.b(a);
        dldVar.c = a;
        return j;
    }

    public static int m(e5e e5eVar, byte[] bArr, int i, int i2, dld dldVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = daf.c(i4, bArr, i3, dldVar);
            i4 = dldVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = e5eVar.a();
            int i6 = i5 + i4;
            e5eVar.c(a, bArr, i5, i6, dldVar);
            e5eVar.b(a);
            dldVar.c = a;
            return i6;
        }
        throw fvd.a();
    }

    public static defpackage.u1e n(defpackage.o4e r24, defpackage.w2e r25, defpackage.cxd r26, defpackage.s8e r27, defpackage.tpd r28, defpackage.g0e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.n(o4e, w2e, cxd, s8e, tpd, g0e):u1e");
    }

    @Override
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = dae.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((tzd) l).a = false;
                    dae.d(v, obj, l);
                }
            }
        }
        int[] iArr2 = this.j;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.l.a(i2, obj);
            }
        }
        this.m.getClass();
        ((ftd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.dld r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.c(java.lang.Object, byte[], int, int, dld):void");
    }

    @Override
    public final void d(ftd ftdVar, ftd ftdVar2) {
        ftd ftdVar3;
        long k;
        Unsafe unsafe;
        int i;
        ftdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        } else {
                            ffc ffcVar = dae.d;
                            ffcVar.m(ftdVar3, j, ffcVar.A(ftdVar2, j));
                            x(ftdVar3, i2);
                            break;
                        }
                    case 1:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        } else {
                            ffc ffcVar2 = dae.d;
                            ffcVar2.n(ftdVar3, j, ffcVar2.z(j, ftdVar2));
                            x(ftdVar3, i2);
                            break;
                        }
                    case 2:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        k = dae.k(j, ftdVar2);
                        unsafe = dae.d.a;
                        unsafe.putLong(ftdVar3, j, k);
                        x(ftdVar3, i2);
                        break;
                    case 3:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        k = dae.k(j, ftdVar2);
                        unsafe = dae.d.a;
                        unsafe.putLong(ftdVar3, j, k);
                        x(ftdVar3, i2);
                        break;
                    case 4:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 5:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        k = dae.k(j, ftdVar2);
                        unsafe = dae.d.a;
                        unsafe.putLong(ftdVar3, j, k);
                        x(ftdVar3, i2);
                        break;
                    case 6:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 7:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        } else {
                            ffc ffcVar3 = dae.d;
                            ffcVar3.o(ftdVar3, j, ffcVar3.y(j, ftdVar2));
                            x(ftdVar3, i2);
                            break;
                        }
                    case 8:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.d(j, ftdVar3, dae.l(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 9:
                        ftdVar3 = ftdVar;
                        p(ftdVar3, ftdVar2, i2);
                        break;
                    case 10:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.d(j, ftdVar3, dae.l(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 11:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 12:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 13:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 14:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        k = dae.k(j, ftdVar2);
                        unsafe = dae.d.a;
                        unsafe.putLong(ftdVar3, j, k);
                        x(ftdVar3, i2);
                        break;
                    case 15:
                        ftdVar3 = ftdVar;
                        if (!r(i2, ftdVar2)) {
                            break;
                        }
                        dae.c(j, ftdVar3, dae.j(j, ftdVar2));
                        x(ftdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, ftdVar2)) {
                            k = dae.k(j, ftdVar2);
                            unsafe = dae.d.a;
                            ftdVar3 = ftdVar;
                            unsafe.putLong(ftdVar3, j, k);
                            x(ftdVar3, i2);
                            break;
                        }
                        ftdVar3 = ftdVar;
                        break;
                    case 17:
                        p(ftdVar, ftdVar2, i2);
                        ftdVar3 = ftdVar;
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
                        this.l.b(ftdVar, ftdVar2, j);
                        ftdVar3 = ftdVar;
                        break;
                    case 50:
                        Class cls = p5e.a;
                        Object l = dae.l(j, ftdVar);
                        Object l2 = dae.l(j, ftdVar2);
                        this.n.getClass();
                        dae.d(j, ftdVar, g0e.a(l, l2));
                        ftdVar3 = ftdVar;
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
                        if (q(i3, i2, ftdVar2)) {
                            dae.d(j, ftdVar, dae.l(j, ftdVar2));
                            i = iArr[i2 + 2];
                            dae.c(i & 1048575, ftdVar, i3);
                        }
                        ftdVar3 = ftdVar;
                        break;
                    case 60:
                    case 68:
                        y(ftdVar, ftdVar2, i2);
                        ftdVar3 = ftdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, ftdVar2)) {
                            dae.d(j, ftdVar, dae.l(j, ftdVar2));
                            i = iArr[i2 + 2];
                            dae.c(i & 1048575, ftdVar, i3);
                        }
                        ftdVar3 = ftdVar;
                        break;
                    default:
                        ftdVar3 = ftdVar;
                        break;
                }
                i2 += 4;
                ftdVar = ftdVar3;
            } else {
                ftd ftdVar4 = ftdVar;
                if (!this.g) {
                    p5e.a(this.m, ftdVar4, ftdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.ftd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.e(ftd):int");
    }

    @Override
    public final boolean f(defpackage.ftd r11, defpackage.ftd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.f(ftd, ftd):boolean");
    }

    @Override
    public final boolean g(Object obj) {
        boolean z;
        int[] iArr;
        int i;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        int[] iArr2 = this.h;
        if (iArr2 != null && iArr2.length != 0) {
            int length = iArr2.length;
            int i2 = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr2[i3];
                int w = w(i5);
                int v = v(w);
                boolean z5 = this.g;
                if (!z5) {
                    int i6 = this.a[w + 2];
                    int i7 = i6 & 1048575;
                    i = (z4 ? 1 : 0) << (i6 >>> 20);
                    if (i7 != i2) {
                        Unsafe unsafe = o;
                        z = z4 ? 1 : 0;
                        iArr = iArr2;
                        i4 = unsafe.getInt(obj, i7);
                        i2 = i7;
                    } else {
                        z = z4 ? 1 : 0;
                        iArr = iArr2;
                    }
                } else {
                    z = z4 ? 1 : 0;
                    iArr = iArr2;
                    i = 0;
                }
                if ((268435456 & v) != 0) {
                    if (z5) {
                        z3 = r(w, obj);
                    } else if ((i4 & i) != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        return false;
                    }
                }
                int i8 = (267386880 & v) >>> 20;
                if (i8 != 9 && i8 != 17) {
                    if (i8 != 27) {
                        if (i8 != 60 && i8 != 68) {
                            if (i8 != 49) {
                                if (i8 == 50) {
                                    Object l = dae.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((tzd) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(dae.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) dae.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        e5e s = s(w);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (!s.g(list.get(i9))) {
                                return false;
                            }
                        }
                        continue;
                    }
                    i3++;
                    z4 = z;
                    iArr2 = iArr;
                } else {
                    if (z5) {
                        z2 = r(w, obj);
                    } else if ((i & i4) != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    if (z2 && !s(w).g(dae.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z4 = z;
                    iArr2 = iArr;
                }
            }
        }
        return z4;
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, dld dldVar) {
        int i9;
        Object valueOf;
        int i10;
        Object valueOf2;
        int e;
        Object valueOf3;
        int i11;
        Object str;
        long j2 = this.a[i8 + 2] & 1048575;
        Object obj2 = null;
        boolean z = true;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Double.valueOf(Double.longBitsToDouble(daf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(daf.f(i10, bArr)));
                    unsafe.putObject(obj, j, valueOf2);
                    e = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                valueOf3 = Long.valueOf(dldVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                valueOf3 = Integer.valueOf(dldVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(daf.h(i9, bArr));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Integer.valueOf(daf.f(i10, bArr));
                    unsafe.putObject(obj, j, valueOf2);
                    e = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                if (dldVar.b == 0) {
                    z = false;
                }
                valueOf3 = Boolean.valueOf(z);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                i11 = dldVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!uae.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, otd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, dldVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = dldVar.c;
                if (obj2 != null) {
                    valueOf3 = otd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                i11 = dldVar.a;
                if (i11 == 0) {
                    valueOf3 = ond.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = ond.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = daf.d(bArr, i, dldVar);
                int i12 = dldVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = daf.d(bArr, i, dldVar);
                int i13 = dldVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = daf.e(bArr, i, dldVar);
                long j3 = dldVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, dldVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = dldVar.c;
                    if (obj2 != null) {
                        obj3 = otd.a(obj2, obj3);
                    }
                    unsafe.putObject(obj, j, obj3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.dld r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, dld):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.dld r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.j(java.lang.Object, byte[], int, int, int, dld):int");
    }

    public final void o(long j, Object obj, int i) {
        tzd tzdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((tzd) object).a) {
            tzd tzdVar2 = tzd.b;
            if (tzdVar2.isEmpty()) {
                tzdVar = new tzd();
            } else {
                ?? linkedHashMap = new LinkedHashMap(tzdVar2);
                linkedHashMap.a = true;
                tzdVar = linkedHashMap;
            }
            g0e.a(tzdVar, object);
            unsafe.putObject(obj, j, tzdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(ftd ftdVar, ftd ftdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, ftdVar2)) {
            Object l = dae.l(v, ftdVar);
            Object l2 = dae.l(v, ftdVar2);
            if (l != null && l2 != null) {
                l2 = otd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            dae.d(v, ftdVar, l2);
            x(ftdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (dae.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u1e.r(int, java.lang.Object):boolean");
    }

    public final e5e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        e5e e5eVar = (e5e) objArr[i2];
        if (e5eVar != null) {
            return e5eVar;
        }
        e5e a = c4e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final gke u(int i) {
        return (gke) this.b[((i / 4) << 1) + 1];
    }

    public final int v(int i) {
        return this.a[i + 1];
    }

    public final int w(int i) {
        int i2 = this.c;
        if (i >= i2) {
            int[] iArr = this.a;
            int i3 = this.e;
            if (i < i3) {
                int i4 = (i - i2) << 2;
                if (iArr[i4] == i) {
                    return i4;
                }
                return -1;
            } else if (i <= this.d) {
                int i5 = i3 - i2;
                int length = (iArr.length / 4) - 1;
                while (i5 <= length) {
                    int i6 = (length + i5) >>> 1;
                    int i7 = i6 << 2;
                    int i8 = iArr[i7];
                    if (i == i8) {
                        return i7;
                    }
                    if (i < i8) {
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
                return -1;
            } else {
                return -1;
            }
        }
        return -1;
    }

    public final void x(ftd ftdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        dae.c(j, ftdVar, dae.j(j, ftdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(ftd ftdVar, ftd ftdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, ftdVar2)) {
            Object l = dae.l(j, ftdVar);
            Object l2 = dae.l(j, ftdVar2);
            if (l != null && l2 != null) {
                dae.d(j, ftdVar, otd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                dae.d(j, ftdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            dae.c(i2 & 1048575, ftdVar, i3);
        }
    }

    public final boolean z(ftd ftdVar, ftd ftdVar2, int i) {
        if (r(i, ftdVar) == r(i, ftdVar2)) {
            return true;
        }
        return false;
    }
}
