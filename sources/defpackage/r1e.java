package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class r1e implements b5e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final ctd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final t2e k;
    public final zwd l;
    public final p8e m;
    public final d0e n;

    static {
        Unsafe unsafe;
        Logger logger = aae.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public r1e(int[] iArr, Object[] objArr, int i, int i2, int i3, ctd ctdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, t2e t2eVar, zwd zwdVar, p8e p8eVar, qpd qpdVar, d0e d0eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = t2eVar;
        this.l = zwdVar;
        this.m = p8eVar;
        this.f = ctdVar;
        this.n = d0eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) aae.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) aae.l(j, obj)).longValue();
    }

    public static int k(b5e b5eVar, int i, byte[] bArr, int i2, int i3, tud tudVar, ald aldVar) {
        int m = m(b5eVar, bArr, i2, i3, aldVar);
        while (true) {
            tudVar.add(aldVar.c);
            if (m >= i3) {
                break;
            }
            int d = aaf.d(bArr, m, aldVar);
            if (i != aldVar.a) {
                break;
            }
            m = m(b5eVar, bArr, d, i3, aldVar);
        }
        return m;
    }

    public static int l(b5e b5eVar, byte[] bArr, int i, int i2, int i3, ald aldVar) {
        r1e r1eVar = (r1e) b5eVar;
        Object a = r1eVar.a();
        int j = r1eVar.j(a, bArr, i, i2, i3, aldVar);
        r1eVar.b(a);
        aldVar.c = a;
        return j;
    }

    public static int m(b5e b5eVar, byte[] bArr, int i, int i2, ald aldVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = aaf.c(i4, bArr, i3, aldVar);
            i4 = aldVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = b5eVar.a();
            int i6 = i5 + i4;
            b5eVar.c(a, bArr, i5, i6, aldVar);
            b5eVar.b(a);
            aldVar.c = a;
            return i6;
        }
        throw cvd.a();
    }

    public static defpackage.r1e n(defpackage.l4e r24, defpackage.t2e r25, defpackage.zwd r26, defpackage.p8e r27, defpackage.qpd r28, defpackage.d0e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.n(l4e, t2e, zwd, p8e, qpd, d0e):r1e");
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
                Object l = aae.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((qzd) l).a = false;
                    aae.d(v, obj, l);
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
        ((ctd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.ald r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.c(java.lang.Object, byte[], int, int, ald):void");
    }

    @Override
    public final void d(ctd ctdVar, ctd ctdVar2) {
        ctd ctdVar3;
        long k;
        Unsafe unsafe;
        int i;
        ctdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        } else {
                            cfc cfcVar = aae.d;
                            cfcVar.m(ctdVar3, j, cfcVar.A(ctdVar2, j));
                            x(ctdVar3, i2);
                            break;
                        }
                    case 1:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        } else {
                            cfc cfcVar2 = aae.d;
                            cfcVar2.n(ctdVar3, j, cfcVar2.z(j, ctdVar2));
                            x(ctdVar3, i2);
                            break;
                        }
                    case 2:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        k = aae.k(j, ctdVar2);
                        unsafe = aae.d.a;
                        unsafe.putLong(ctdVar3, j, k);
                        x(ctdVar3, i2);
                        break;
                    case 3:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        k = aae.k(j, ctdVar2);
                        unsafe = aae.d.a;
                        unsafe.putLong(ctdVar3, j, k);
                        x(ctdVar3, i2);
                        break;
                    case 4:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 5:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        k = aae.k(j, ctdVar2);
                        unsafe = aae.d.a;
                        unsafe.putLong(ctdVar3, j, k);
                        x(ctdVar3, i2);
                        break;
                    case 6:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 7:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        } else {
                            cfc cfcVar3 = aae.d;
                            cfcVar3.o(ctdVar3, j, cfcVar3.y(j, ctdVar2));
                            x(ctdVar3, i2);
                            break;
                        }
                    case 8:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.d(j, ctdVar3, aae.l(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 9:
                        ctdVar3 = ctdVar;
                        p(ctdVar3, ctdVar2, i2);
                        break;
                    case 10:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.d(j, ctdVar3, aae.l(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 11:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 12:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 13:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 14:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        k = aae.k(j, ctdVar2);
                        unsafe = aae.d.a;
                        unsafe.putLong(ctdVar3, j, k);
                        x(ctdVar3, i2);
                        break;
                    case 15:
                        ctdVar3 = ctdVar;
                        if (!r(i2, ctdVar2)) {
                            break;
                        }
                        aae.c(j, ctdVar3, aae.j(j, ctdVar2));
                        x(ctdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, ctdVar2)) {
                            k = aae.k(j, ctdVar2);
                            unsafe = aae.d.a;
                            ctdVar3 = ctdVar;
                            unsafe.putLong(ctdVar3, j, k);
                            x(ctdVar3, i2);
                            break;
                        }
                        ctdVar3 = ctdVar;
                        break;
                    case 17:
                        p(ctdVar, ctdVar2, i2);
                        ctdVar3 = ctdVar;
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
                        this.l.b(ctdVar, ctdVar2, j);
                        ctdVar3 = ctdVar;
                        break;
                    case 50:
                        Class cls = m5e.a;
                        Object l = aae.l(j, ctdVar);
                        Object l2 = aae.l(j, ctdVar2);
                        this.n.getClass();
                        aae.d(j, ctdVar, d0e.a(l, l2));
                        ctdVar3 = ctdVar;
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
                        if (q(i3, i2, ctdVar2)) {
                            aae.d(j, ctdVar, aae.l(j, ctdVar2));
                            i = iArr[i2 + 2];
                            aae.c(i & 1048575, ctdVar, i3);
                        }
                        ctdVar3 = ctdVar;
                        break;
                    case 60:
                    case 68:
                        y(ctdVar, ctdVar2, i2);
                        ctdVar3 = ctdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, ctdVar2)) {
                            aae.d(j, ctdVar, aae.l(j, ctdVar2));
                            i = iArr[i2 + 2];
                            aae.c(i & 1048575, ctdVar, i3);
                        }
                        ctdVar3 = ctdVar;
                        break;
                    default:
                        ctdVar3 = ctdVar;
                        break;
                }
                i2 += 4;
                ctdVar = ctdVar3;
            } else {
                ctd ctdVar4 = ctdVar;
                if (!this.g) {
                    m5e.a(this.m, ctdVar4, ctdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.ctd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.e(ctd):int");
    }

    @Override
    public final boolean f(defpackage.ctd r11, defpackage.ctd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.f(ctd, ctd):boolean");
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
                                    Object l = aae.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((qzd) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(aae.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) aae.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        b5e s = s(w);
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
                    if (z2 && !s(w).g(aae.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ald aldVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(aaf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(aaf.f(i10, bArr)));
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
                e = aaf.e(bArr, i, aldVar);
                valueOf3 = Long.valueOf(aldVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = aaf.d(bArr, i, aldVar);
                valueOf3 = Integer.valueOf(aldVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(aaf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(aaf.f(i10, bArr));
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
                e = aaf.e(bArr, i, aldVar);
                if (aldVar.b == 0) {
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
                e = aaf.d(bArr, i, aldVar);
                i11 = aldVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!rae.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, ltd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, aldVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = aldVar.c;
                if (obj2 != null) {
                    valueOf3 = ltd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = aaf.d(bArr, i, aldVar);
                i11 = aldVar.a;
                if (i11 == 0) {
                    valueOf3 = lnd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = lnd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = aaf.d(bArr, i, aldVar);
                int i12 = aldVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = aaf.d(bArr, i, aldVar);
                int i13 = aldVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = aaf.e(bArr, i, aldVar);
                long j3 = aldVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, aldVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = aldVar.c;
                    if (obj2 != null) {
                        obj3 = ltd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.ald r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, ald):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.ald r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.j(java.lang.Object, byte[], int, int, int, ald):int");
    }

    public final void o(long j, Object obj, int i) {
        qzd qzdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((qzd) object).a) {
            qzd qzdVar2 = qzd.b;
            if (qzdVar2.isEmpty()) {
                qzdVar = new qzd();
            } else {
                ?? linkedHashMap = new LinkedHashMap(qzdVar2);
                linkedHashMap.a = true;
                qzdVar = linkedHashMap;
            }
            d0e.a(qzdVar, object);
            unsafe.putObject(obj, j, qzdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(ctd ctdVar, ctd ctdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, ctdVar2)) {
            Object l = aae.l(v, ctdVar);
            Object l2 = aae.l(v, ctdVar2);
            if (l != null && l2 != null) {
                l2 = ltd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            aae.d(v, ctdVar, l2);
            x(ctdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (aae.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.r(int, java.lang.Object):boolean");
    }

    public final b5e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        b5e b5eVar = (b5e) objArr[i2];
        if (b5eVar != null) {
            return b5eVar;
        }
        b5e a = z3e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final dke u(int i) {
        return (dke) this.b[((i / 4) << 1) + 1];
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

    public final void x(ctd ctdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        aae.c(j, ctdVar, aae.j(j, ctdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(ctd ctdVar, ctd ctdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, ctdVar2)) {
            Object l = aae.l(j, ctdVar);
            Object l2 = aae.l(j, ctdVar2);
            if (l != null && l2 != null) {
                aae.d(j, ctdVar, ltd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                aae.d(j, ctdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            aae.c(i2 & 1048575, ctdVar, i3);
        }
    }

    public final boolean z(ctd ctdVar, ctd ctdVar2, int i) {
        if (r(i, ctdVar) == r(i, ctdVar2)) {
            return true;
        }
        return false;
    }
}
