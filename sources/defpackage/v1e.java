package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class v1e implements f5e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final gtd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final x2e k;
    public final dxd l;
    public final t8e m;
    public final h0e n;

    static {
        Unsafe unsafe;
        Logger logger = eae.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public v1e(int[] iArr, Object[] objArr, int i, int i2, int i3, gtd gtdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, x2e x2eVar, dxd dxdVar, t8e t8eVar, upd updVar, h0e h0eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = x2eVar;
        this.l = dxdVar;
        this.m = t8eVar;
        this.f = gtdVar;
        this.n = h0eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) eae.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) eae.l(j, obj)).longValue();
    }

    public static int k(f5e f5eVar, int i, byte[] bArr, int i2, int i3, xud xudVar, eld eldVar) {
        int m = m(f5eVar, bArr, i2, i3, eldVar);
        while (true) {
            xudVar.add(eldVar.c);
            if (m >= i3) {
                break;
            }
            int d = eaf.d(bArr, m, eldVar);
            if (i != eldVar.a) {
                break;
            }
            m = m(f5eVar, bArr, d, i3, eldVar);
        }
        return m;
    }

    public static int l(f5e f5eVar, byte[] bArr, int i, int i2, int i3, eld eldVar) {
        v1e v1eVar = (v1e) f5eVar;
        Object a = v1eVar.a();
        int j = v1eVar.j(a, bArr, i, i2, i3, eldVar);
        v1eVar.b(a);
        eldVar.c = a;
        return j;
    }

    public static int m(f5e f5eVar, byte[] bArr, int i, int i2, eld eldVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = eaf.c(i4, bArr, i3, eldVar);
            i4 = eldVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = f5eVar.a();
            int i6 = i5 + i4;
            f5eVar.c(a, bArr, i5, i6, eldVar);
            f5eVar.b(a);
            eldVar.c = a;
            return i6;
        }
        throw gvd.a();
    }

    public static defpackage.v1e n(defpackage.p4e r24, defpackage.x2e r25, defpackage.dxd r26, defpackage.t8e r27, defpackage.upd r28, defpackage.h0e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.n(p4e, x2e, dxd, t8e, upd, h0e):v1e");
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
                Object l = eae.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((uzd) l).a = false;
                    eae.d(v, obj, l);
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
        ((gtd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.eld r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.c(java.lang.Object, byte[], int, int, eld):void");
    }

    @Override
    public final void d(gtd gtdVar, gtd gtdVar2) {
        gtd gtdVar3;
        long k;
        Unsafe unsafe;
        int i;
        gtdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        } else {
                            hfc hfcVar = eae.d;
                            hfcVar.m(gtdVar3, j, hfcVar.A(gtdVar2, j));
                            x(gtdVar3, i2);
                            break;
                        }
                    case 1:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        } else {
                            hfc hfcVar2 = eae.d;
                            hfcVar2.n(gtdVar3, j, hfcVar2.z(j, gtdVar2));
                            x(gtdVar3, i2);
                            break;
                        }
                    case 2:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        k = eae.k(j, gtdVar2);
                        unsafe = eae.d.a;
                        unsafe.putLong(gtdVar3, j, k);
                        x(gtdVar3, i2);
                        break;
                    case 3:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        k = eae.k(j, gtdVar2);
                        unsafe = eae.d.a;
                        unsafe.putLong(gtdVar3, j, k);
                        x(gtdVar3, i2);
                        break;
                    case 4:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 5:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        k = eae.k(j, gtdVar2);
                        unsafe = eae.d.a;
                        unsafe.putLong(gtdVar3, j, k);
                        x(gtdVar3, i2);
                        break;
                    case 6:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 7:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        } else {
                            hfc hfcVar3 = eae.d;
                            hfcVar3.o(gtdVar3, j, hfcVar3.y(j, gtdVar2));
                            x(gtdVar3, i2);
                            break;
                        }
                    case 8:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.d(j, gtdVar3, eae.l(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 9:
                        gtdVar3 = gtdVar;
                        p(gtdVar3, gtdVar2, i2);
                        break;
                    case 10:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.d(j, gtdVar3, eae.l(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 11:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 12:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 13:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 14:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        k = eae.k(j, gtdVar2);
                        unsafe = eae.d.a;
                        unsafe.putLong(gtdVar3, j, k);
                        x(gtdVar3, i2);
                        break;
                    case 15:
                        gtdVar3 = gtdVar;
                        if (!r(i2, gtdVar2)) {
                            break;
                        }
                        eae.c(j, gtdVar3, eae.j(j, gtdVar2));
                        x(gtdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, gtdVar2)) {
                            k = eae.k(j, gtdVar2);
                            unsafe = eae.d.a;
                            gtdVar3 = gtdVar;
                            unsafe.putLong(gtdVar3, j, k);
                            x(gtdVar3, i2);
                            break;
                        }
                        gtdVar3 = gtdVar;
                        break;
                    case 17:
                        p(gtdVar, gtdVar2, i2);
                        gtdVar3 = gtdVar;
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
                        this.l.b(gtdVar, gtdVar2, j);
                        gtdVar3 = gtdVar;
                        break;
                    case 50:
                        Class cls = q5e.a;
                        Object l = eae.l(j, gtdVar);
                        Object l2 = eae.l(j, gtdVar2);
                        this.n.getClass();
                        eae.d(j, gtdVar, h0e.a(l, l2));
                        gtdVar3 = gtdVar;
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
                        if (q(i3, i2, gtdVar2)) {
                            eae.d(j, gtdVar, eae.l(j, gtdVar2));
                            i = iArr[i2 + 2];
                            eae.c(i & 1048575, gtdVar, i3);
                        }
                        gtdVar3 = gtdVar;
                        break;
                    case 60:
                    case 68:
                        y(gtdVar, gtdVar2, i2);
                        gtdVar3 = gtdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, gtdVar2)) {
                            eae.d(j, gtdVar, eae.l(j, gtdVar2));
                            i = iArr[i2 + 2];
                            eae.c(i & 1048575, gtdVar, i3);
                        }
                        gtdVar3 = gtdVar;
                        break;
                    default:
                        gtdVar3 = gtdVar;
                        break;
                }
                i2 += 4;
                gtdVar = gtdVar3;
            } else {
                gtd gtdVar4 = gtdVar;
                if (!this.g) {
                    q5e.a(this.m, gtdVar4, gtdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.gtd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.e(gtd):int");
    }

    @Override
    public final boolean f(defpackage.gtd r11, defpackage.gtd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.f(gtd, gtd):boolean");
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
                                    Object l = eae.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((uzd) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(eae.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) eae.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        f5e s = s(w);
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
                    if (z2 && !s(w).g(eae.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, eld eldVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(eaf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(eaf.f(i10, bArr)));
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
                e = eaf.e(bArr, i, eldVar);
                valueOf3 = Long.valueOf(eldVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = eaf.d(bArr, i, eldVar);
                valueOf3 = Integer.valueOf(eldVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(eaf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(eaf.f(i10, bArr));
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
                e = eaf.e(bArr, i, eldVar);
                if (eldVar.b == 0) {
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
                e = eaf.d(bArr, i, eldVar);
                i11 = eldVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!vae.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, ptd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, eldVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = eldVar.c;
                if (obj2 != null) {
                    valueOf3 = ptd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = eaf.d(bArr, i, eldVar);
                i11 = eldVar.a;
                if (i11 == 0) {
                    valueOf3 = pnd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = pnd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = eaf.d(bArr, i, eldVar);
                int i12 = eldVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = eaf.d(bArr, i, eldVar);
                int i13 = eldVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = eaf.e(bArr, i, eldVar);
                long j3 = eldVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, eldVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = eldVar.c;
                    if (obj2 != null) {
                        obj3 = ptd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.eld r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, eld):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.eld r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.j(java.lang.Object, byte[], int, int, int, eld):int");
    }

    public final void o(long j, Object obj, int i) {
        uzd uzdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((uzd) object).a) {
            uzd uzdVar2 = uzd.b;
            if (uzdVar2.isEmpty()) {
                uzdVar = new uzd();
            } else {
                ?? linkedHashMap = new LinkedHashMap(uzdVar2);
                linkedHashMap.a = true;
                uzdVar = linkedHashMap;
            }
            h0e.a(uzdVar, object);
            unsafe.putObject(obj, j, uzdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(gtd gtdVar, gtd gtdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, gtdVar2)) {
            Object l = eae.l(v, gtdVar);
            Object l2 = eae.l(v, gtdVar2);
            if (l != null && l2 != null) {
                l2 = ptd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            eae.d(v, gtdVar, l2);
            x(gtdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (eae.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.r(int, java.lang.Object):boolean");
    }

    public final f5e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        f5e f5eVar = (f5e) objArr[i2];
        if (f5eVar != null) {
            return f5eVar;
        }
        f5e a = d4e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final hke u(int i) {
        return (hke) this.b[((i / 4) << 1) + 1];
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

    public final void x(gtd gtdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        eae.c(j, gtdVar, eae.j(j, gtdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(gtd gtdVar, gtd gtdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, gtdVar2)) {
            Object l = eae.l(j, gtdVar);
            Object l2 = eae.l(j, gtdVar2);
            if (l != null && l2 != null) {
                eae.d(j, gtdVar, ptd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                eae.d(j, gtdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            eae.c(i2 & 1048575, gtdVar, i3);
        }
    }

    public final boolean z(gtd gtdVar, gtd gtdVar2, int i) {
        if (r(i, gtdVar) == r(i, gtdVar2)) {
            return true;
        }
        return false;
    }
}
