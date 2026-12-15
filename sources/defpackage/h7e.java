package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class h7e implements qae {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final ryd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final j8e k;
    public final p2e l;
    public final eee m;
    public final t5e n;

    static {
        Unsafe unsafe;
        Logger logger = pfe.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public h7e(int[] iArr, Object[] objArr, int i, int i2, int i3, ryd rydVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, j8e j8eVar, p2e p2eVar, eee eeeVar, fvd fvdVar, t5e t5eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = j8eVar;
        this.l = p2eVar;
        this.m = eeeVar;
        this.f = rydVar;
        this.n = t5eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) pfe.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) pfe.l(j, obj)).longValue();
    }

    public static int k(qae qaeVar, int i, byte[] bArr, int i2, int i3, i0e i0eVar, qqd qqdVar) {
        int m = m(qaeVar, bArr, i2, i3, qqdVar);
        while (true) {
            i0eVar.add(qqdVar.c);
            if (m >= i3) {
                break;
            }
            int d = ggf.d(bArr, m, qqdVar);
            if (i != qqdVar.a) {
                break;
            }
            m = m(qaeVar, bArr, d, i3, qqdVar);
        }
        return m;
    }

    public static int l(qae qaeVar, byte[] bArr, int i, int i2, int i3, qqd qqdVar) {
        h7e h7eVar = (h7e) qaeVar;
        Object a = h7eVar.a();
        int j = h7eVar.j(a, bArr, i, i2, i3, qqdVar);
        h7eVar.b(a);
        qqdVar.c = a;
        return j;
    }

    public static int m(qae qaeVar, byte[] bArr, int i, int i2, qqd qqdVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = ggf.c(i4, bArr, i3, qqdVar);
            i4 = qqdVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = qaeVar.a();
            int i6 = i5 + i4;
            qaeVar.c(a, bArr, i5, i6, qqdVar);
            qaeVar.b(a);
            qqdVar.c = a;
            return i6;
        }
        throw r0e.a();
    }

    public static defpackage.h7e n(defpackage.aae r24, defpackage.j8e r25, defpackage.p2e r26, defpackage.eee r27, defpackage.fvd r28, defpackage.t5e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.n(aae, j8e, p2e, eee, fvd, t5e):h7e");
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
                Object l = pfe.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((g5e) l).a = false;
                    pfe.d(v, obj, l);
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
        ((ryd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.qqd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.c(java.lang.Object, byte[], int, int, qqd):void");
    }

    @Override
    public final void d(ryd rydVar, ryd rydVar2) {
        ryd rydVar3;
        long k;
        Unsafe unsafe;
        int i;
        rydVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        } else {
                            mkc mkcVar = pfe.d;
                            mkcVar.m(rydVar3, j, mkcVar.A(rydVar2, j));
                            x(rydVar3, i2);
                            break;
                        }
                    case 1:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        } else {
                            mkc mkcVar2 = pfe.d;
                            mkcVar2.n(rydVar3, j, mkcVar2.z(j, rydVar2));
                            x(rydVar3, i2);
                            break;
                        }
                    case 2:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        k = pfe.k(j, rydVar2);
                        unsafe = pfe.d.a;
                        unsafe.putLong(rydVar3, j, k);
                        x(rydVar3, i2);
                        break;
                    case 3:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        k = pfe.k(j, rydVar2);
                        unsafe = pfe.d.a;
                        unsafe.putLong(rydVar3, j, k);
                        x(rydVar3, i2);
                        break;
                    case 4:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 5:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        k = pfe.k(j, rydVar2);
                        unsafe = pfe.d.a;
                        unsafe.putLong(rydVar3, j, k);
                        x(rydVar3, i2);
                        break;
                    case 6:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 7:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        } else {
                            mkc mkcVar3 = pfe.d;
                            mkcVar3.o(rydVar3, j, mkcVar3.y(j, rydVar2));
                            x(rydVar3, i2);
                            break;
                        }
                    case 8:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.d(j, rydVar3, pfe.l(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 9:
                        rydVar3 = rydVar;
                        p(rydVar3, rydVar2, i2);
                        break;
                    case 10:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.d(j, rydVar3, pfe.l(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 11:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 12:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 13:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 14:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        k = pfe.k(j, rydVar2);
                        unsafe = pfe.d.a;
                        unsafe.putLong(rydVar3, j, k);
                        x(rydVar3, i2);
                        break;
                    case 15:
                        rydVar3 = rydVar;
                        if (!r(i2, rydVar2)) {
                            break;
                        }
                        pfe.c(j, rydVar3, pfe.j(j, rydVar2));
                        x(rydVar3, i2);
                        break;
                    case 16:
                        if (r(i2, rydVar2)) {
                            k = pfe.k(j, rydVar2);
                            unsafe = pfe.d.a;
                            rydVar3 = rydVar;
                            unsafe.putLong(rydVar3, j, k);
                            x(rydVar3, i2);
                            break;
                        }
                        rydVar3 = rydVar;
                        break;
                    case 17:
                        p(rydVar, rydVar2, i2);
                        rydVar3 = rydVar;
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
                        this.l.b(rydVar, rydVar2, j);
                        rydVar3 = rydVar;
                        break;
                    case 50:
                        Class cls = bbe.a;
                        Object l = pfe.l(j, rydVar);
                        Object l2 = pfe.l(j, rydVar2);
                        this.n.getClass();
                        pfe.d(j, rydVar, t5e.a(l, l2));
                        rydVar3 = rydVar;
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
                        if (q(i3, i2, rydVar2)) {
                            pfe.d(j, rydVar, pfe.l(j, rydVar2));
                            i = iArr[i2 + 2];
                            pfe.c(i & 1048575, rydVar, i3);
                        }
                        rydVar3 = rydVar;
                        break;
                    case 60:
                    case 68:
                        y(rydVar, rydVar2, i2);
                        rydVar3 = rydVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, rydVar2)) {
                            pfe.d(j, rydVar, pfe.l(j, rydVar2));
                            i = iArr[i2 + 2];
                            pfe.c(i & 1048575, rydVar, i3);
                        }
                        rydVar3 = rydVar;
                        break;
                    default:
                        rydVar3 = rydVar;
                        break;
                }
                i2 += 4;
                rydVar = rydVar3;
            } else {
                ryd rydVar4 = rydVar;
                if (!this.g) {
                    bbe.a(this.m, rydVar4, rydVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.ryd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.e(ryd):int");
    }

    @Override
    public final boolean f(defpackage.ryd r11, defpackage.ryd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.f(ryd, ryd):boolean");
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
                                    Object l = pfe.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((g5e) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(pfe.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) pfe.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        qae s = s(w);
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
                    if (z2 && !s(w).g(pfe.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, qqd qqdVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(ggf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(ggf.f(i10, bArr)));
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
                e = ggf.e(bArr, i, qqdVar);
                valueOf3 = Long.valueOf(qqdVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = ggf.d(bArr, i, qqdVar);
                valueOf3 = Integer.valueOf(qqdVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(ggf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(ggf.f(i10, bArr));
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
                e = ggf.e(bArr, i, qqdVar);
                if (qqdVar.b == 0) {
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
                e = ggf.d(bArr, i, qqdVar);
                i11 = qqdVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!gge.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, azd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, qqdVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = qqdVar.c;
                if (obj2 != null) {
                    valueOf3 = azd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = ggf.d(bArr, i, qqdVar);
                i11 = qqdVar.a;
                if (i11 == 0) {
                    valueOf3 = atd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = atd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = ggf.d(bArr, i, qqdVar);
                int i12 = qqdVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = ggf.d(bArr, i, qqdVar);
                int i13 = qqdVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = ggf.e(bArr, i, qqdVar);
                long j3 = qqdVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, qqdVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = qqdVar.c;
                    if (obj2 != null) {
                        obj3 = azd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.qqd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, qqd):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.qqd r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.j(java.lang.Object, byte[], int, int, int, qqd):int");
    }

    public final void o(long j, Object obj, int i) {
        g5e g5eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((g5e) object).a) {
            g5e g5eVar2 = g5e.b;
            if (g5eVar2.isEmpty()) {
                g5eVar = new g5e();
            } else {
                ?? linkedHashMap = new LinkedHashMap(g5eVar2);
                linkedHashMap.a = true;
                g5eVar = linkedHashMap;
            }
            t5e.a(g5eVar, object);
            unsafe.putObject(obj, j, g5eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(ryd rydVar, ryd rydVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, rydVar2)) {
            Object l = pfe.l(v, rydVar);
            Object l2 = pfe.l(v, rydVar2);
            if (l != null && l2 != null) {
                l2 = azd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            pfe.d(v, rydVar, l2);
            x(rydVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (pfe.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7e.r(int, java.lang.Object):boolean");
    }

    public final qae s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        qae qaeVar = (qae) objArr[i2];
        if (qaeVar != null) {
            return qaeVar;
        }
        qae a = o9e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final spe u(int i) {
        return (spe) this.b[((i / 4) << 1) + 1];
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

    public final void x(ryd rydVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        pfe.c(j, rydVar, pfe.j(j, rydVar) | (1 << (i2 >>> 20)));
    }

    public final void y(ryd rydVar, ryd rydVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, rydVar2)) {
            Object l = pfe.l(j, rydVar);
            Object l2 = pfe.l(j, rydVar2);
            if (l != null && l2 != null) {
                pfe.d(j, rydVar, azd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                pfe.d(j, rydVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            pfe.c(i2 & 1048575, rydVar, i3);
        }
    }

    public final boolean z(ryd rydVar, ryd rydVar2, int i) {
        if (r(i, rydVar) == r(i, rydVar2)) {
            return true;
        }
        return false;
    }
}
