package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class ptg implements zwg {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final blg f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final sug k;
    public final yog l;
    public final n0h m;
    public final bsg n;

    static {
        Unsafe unsafe;
        Logger logger = y1h.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public ptg(int[] iArr, Object[] objArr, int i, int i2, int i3, blg blgVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, sug sugVar, yog yogVar, n0h n0hVar, phg phgVar, bsg bsgVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = sugVar;
        this.l = yogVar;
        this.m = n0hVar;
        this.f = blgVar;
        this.n = bsgVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) y1h.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) y1h.l(j, obj)).longValue();
    }

    public static int k(zwg zwgVar, int i, byte[] bArr, int i2, int i3, smg smgVar, bdg bdgVar) {
        int m = m(zwgVar, bArr, i2, i3, bdgVar);
        while (true) {
            smgVar.add(bdgVar.c);
            if (m >= i3) {
                break;
            }
            int d = r3i.d(bArr, m, bdgVar);
            if (i != bdgVar.a) {
                break;
            }
            m = m(zwgVar, bArr, d, i3, bdgVar);
        }
        return m;
    }

    public static int l(zwg zwgVar, byte[] bArr, int i, int i2, int i3, bdg bdgVar) {
        ptg ptgVar = (ptg) zwgVar;
        Object a = ptgVar.a();
        int j = ptgVar.j(a, bArr, i, i2, i3, bdgVar);
        ptgVar.b(a);
        bdgVar.c = a;
        return j;
    }

    public static int m(zwg zwgVar, byte[] bArr, int i, int i2, bdg bdgVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = r3i.c(i4, bArr, i3, bdgVar);
            i4 = bdgVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = zwgVar.a();
            int i6 = i5 + i4;
            zwgVar.c(a, bArr, i5, i6, bdgVar);
            zwgVar.b(a);
            bdgVar.c = a;
            return i6;
        }
        throw bng.a();
    }

    public static defpackage.ptg n(defpackage.jwg r24, defpackage.sug r25, defpackage.yog r26, defpackage.n0h r27, defpackage.phg r28, defpackage.bsg r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.n(jwg, sug, yog, n0h, phg, bsg):ptg");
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
                Object l = y1h.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((org) l).a = false;
                    y1h.d(v, obj, l);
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
        ((blg) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.bdg r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.c(java.lang.Object, byte[], int, int, bdg):void");
    }

    @Override
    public final void d(blg blgVar, blg blgVar2) {
        blg blgVar3;
        long k;
        Unsafe unsafe;
        int i;
        blgVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        } else {
                            i5f i5fVar = y1h.d;
                            i5fVar.m(blgVar3, j, i5fVar.A(blgVar2, j));
                            x(blgVar3, i2);
                            break;
                        }
                    case 1:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        } else {
                            i5f i5fVar2 = y1h.d;
                            i5fVar2.n(blgVar3, j, i5fVar2.z(j, blgVar2));
                            x(blgVar3, i2);
                            break;
                        }
                    case 2:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        k = y1h.k(j, blgVar2);
                        unsafe = y1h.d.a;
                        unsafe.putLong(blgVar3, j, k);
                        x(blgVar3, i2);
                        break;
                    case 3:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        k = y1h.k(j, blgVar2);
                        unsafe = y1h.d.a;
                        unsafe.putLong(blgVar3, j, k);
                        x(blgVar3, i2);
                        break;
                    case 4:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 5:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        k = y1h.k(j, blgVar2);
                        unsafe = y1h.d.a;
                        unsafe.putLong(blgVar3, j, k);
                        x(blgVar3, i2);
                        break;
                    case 6:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 7:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        } else {
                            i5f i5fVar3 = y1h.d;
                            i5fVar3.o(blgVar3, j, i5fVar3.y(j, blgVar2));
                            x(blgVar3, i2);
                            break;
                        }
                    case 8:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.d(j, blgVar3, y1h.l(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 9:
                        blgVar3 = blgVar;
                        p(blgVar3, blgVar2, i2);
                        break;
                    case 10:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.d(j, blgVar3, y1h.l(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 11:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 12:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 13:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 14:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        k = y1h.k(j, blgVar2);
                        unsafe = y1h.d.a;
                        unsafe.putLong(blgVar3, j, k);
                        x(blgVar3, i2);
                        break;
                    case 15:
                        blgVar3 = blgVar;
                        if (!r(i2, blgVar2)) {
                            break;
                        }
                        y1h.c(j, blgVar3, y1h.j(j, blgVar2));
                        x(blgVar3, i2);
                        break;
                    case 16:
                        if (r(i2, blgVar2)) {
                            k = y1h.k(j, blgVar2);
                            unsafe = y1h.d.a;
                            blgVar3 = blgVar;
                            unsafe.putLong(blgVar3, j, k);
                            x(blgVar3, i2);
                            break;
                        }
                        blgVar3 = blgVar;
                        break;
                    case 17:
                        p(blgVar, blgVar2, i2);
                        blgVar3 = blgVar;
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
                        this.l.b(blgVar, blgVar2, j);
                        blgVar3 = blgVar;
                        break;
                    case 50:
                        Class cls = kxg.a;
                        Object l = y1h.l(j, blgVar);
                        Object l2 = y1h.l(j, blgVar2);
                        this.n.getClass();
                        y1h.d(j, blgVar, bsg.a(l, l2));
                        blgVar3 = blgVar;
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
                        if (q(i3, i2, blgVar2)) {
                            y1h.d(j, blgVar, y1h.l(j, blgVar2));
                            i = iArr[i2 + 2];
                            y1h.c(i & 1048575, blgVar, i3);
                        }
                        blgVar3 = blgVar;
                        break;
                    case 60:
                    case 68:
                        y(blgVar, blgVar2, i2);
                        blgVar3 = blgVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, blgVar2)) {
                            y1h.d(j, blgVar, y1h.l(j, blgVar2));
                            i = iArr[i2 + 2];
                            y1h.c(i & 1048575, blgVar, i3);
                        }
                        blgVar3 = blgVar;
                        break;
                    default:
                        blgVar3 = blgVar;
                        break;
                }
                i2 += 4;
                blgVar = blgVar3;
            } else {
                blg blgVar4 = blgVar;
                if (!this.g) {
                    kxg.a(this.m, blgVar4, blgVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.blg r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.e(blg):int");
    }

    @Override
    public final boolean f(defpackage.blg r11, defpackage.blg r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.f(blg, blg):boolean");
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
                                    Object l = y1h.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((org) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(y1h.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) y1h.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        zwg s = s(w);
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
                    if (z2 && !s(w).g(y1h.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, bdg bdgVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(r3i.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(r3i.f(i10, bArr)));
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
                e = r3i.e(bArr, i, bdgVar);
                valueOf3 = Long.valueOf(bdgVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                valueOf3 = Integer.valueOf(bdgVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(r3i.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(r3i.f(i10, bArr));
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
                e = r3i.e(bArr, i, bdgVar);
                if (bdgVar.b == 0) {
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
                e = r3i.d(bArr, i, bdgVar);
                i11 = bdgVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!p2h.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, klg.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, bdgVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = bdgVar.c;
                if (obj2 != null) {
                    valueOf3 = klg.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                i11 = bdgVar.a;
                if (i11 == 0) {
                    valueOf3 = ifg.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = ifg.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = r3i.d(bArr, i, bdgVar);
                int i12 = bdgVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.d(bArr, i, bdgVar);
                int i13 = bdgVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = r3i.e(bArr, i, bdgVar);
                long j3 = bdgVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, bdgVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = bdgVar.c;
                    if (obj2 != null) {
                        obj3 = klg.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.bdg r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, bdg):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.bdg r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.j(java.lang.Object, byte[], int, int, int, bdg):int");
    }

    public final void o(long j, Object obj, int i) {
        org orgVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((org) object).a) {
            org orgVar2 = org.b;
            if (orgVar2.isEmpty()) {
                orgVar = new org();
            } else {
                ?? linkedHashMap = new LinkedHashMap(orgVar2);
                linkedHashMap.a = true;
                orgVar = linkedHashMap;
            }
            bsg.a(orgVar, object);
            unsafe.putObject(obj, j, orgVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(blg blgVar, blg blgVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, blgVar2)) {
            Object l = y1h.l(v, blgVar);
            Object l2 = y1h.l(v, blgVar2);
            if (l != null && l2 != null) {
                l2 = klg.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            y1h.d(v, blgVar, l2);
            x(blgVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (y1h.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ptg.r(int, java.lang.Object):boolean");
    }

    public final zwg s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        zwg zwgVar = (zwg) objArr[i2];
        if (zwgVar != null) {
            return zwgVar;
        }
        zwg a = xvg.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final zbh u(int i) {
        return (zbh) this.b[((i / 4) << 1) + 1];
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

    public final void x(blg blgVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        y1h.c(j, blgVar, y1h.j(j, blgVar) | (1 << (i2 >>> 20)));
    }

    public final void y(blg blgVar, blg blgVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, blgVar2)) {
            Object l = y1h.l(j, blgVar);
            Object l2 = y1h.l(j, blgVar2);
            if (l != null && l2 != null) {
                y1h.d(j, blgVar, klg.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                y1h.d(j, blgVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            y1h.c(i2 & 1048575, blgVar, i3);
        }
    }

    public final boolean z(blg blgVar, blg blgVar2, int i) {
        if (r(i, blgVar) == r(i, blgVar2)) {
            return true;
        }
        return false;
    }
}
