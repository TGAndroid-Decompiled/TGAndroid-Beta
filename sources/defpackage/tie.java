package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class tie implements cme {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final eae f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final wje k;
    public final cee l;
    public final qpe m;
    public final fhe n;

    static {
        Unsafe unsafe;
        Logger logger = bre.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public tie(int[] iArr, Object[] objArr, int i, int i2, int i3, eae eaeVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, wje wjeVar, cee ceeVar, qpe qpeVar, r6e r6eVar, fhe fheVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = wjeVar;
        this.l = ceeVar;
        this.m = qpeVar;
        this.f = eaeVar;
        this.n = fheVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) bre.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) bre.l(j, obj)).longValue();
    }

    public static int k(cme cmeVar, int i, byte[] bArr, int i2, int i3, vbe vbeVar, d2e d2eVar) {
        int m = m(cmeVar, bArr, i2, i3, d2eVar);
        while (true) {
            vbeVar.add(d2eVar.c);
            if (m >= i3) {
                break;
            }
            int d = dsf.d(bArr, m, d2eVar);
            if (i != d2eVar.a) {
                break;
            }
            m = m(cmeVar, bArr, d, i3, d2eVar);
        }
        return m;
    }

    public static int l(cme cmeVar, byte[] bArr, int i, int i2, int i3, d2e d2eVar) {
        tie tieVar = (tie) cmeVar;
        Object a = tieVar.a();
        int j = tieVar.j(a, bArr, i, i2, i3, d2eVar);
        tieVar.b(a);
        d2eVar.c = a;
        return j;
    }

    public static int m(cme cmeVar, byte[] bArr, int i, int i2, d2e d2eVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = dsf.c(i4, bArr, i3, d2eVar);
            i4 = d2eVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = cmeVar.a();
            int i6 = i5 + i4;
            cmeVar.c(a, bArr, i5, i6, d2eVar);
            cmeVar.b(a);
            d2eVar.c = a;
            return i6;
        }
        throw ece.a();
    }

    public static defpackage.tie n(defpackage.nle r24, defpackage.wje r25, defpackage.cee r26, defpackage.qpe r27, defpackage.r6e r28, defpackage.fhe r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.n(nle, wje, cee, qpe, r6e, fhe):tie");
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
                Object l = bre.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((sge) l).a = false;
                    bre.d(v, obj, l);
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
        ((eae) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.d2e r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.c(java.lang.Object, byte[], int, int, d2e):void");
    }

    @Override
    public final void d(eae eaeVar, eae eaeVar2) {
        eae eaeVar3;
        long k;
        Unsafe unsafe;
        int i;
        eaeVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        } else {
                            duc ducVar = bre.d;
                            ducVar.m(eaeVar3, j, ducVar.A(eaeVar2, j));
                            x(eaeVar3, i2);
                            break;
                        }
                    case 1:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        } else {
                            duc ducVar2 = bre.d;
                            ducVar2.n(eaeVar3, j, ducVar2.z(j, eaeVar2));
                            x(eaeVar3, i2);
                            break;
                        }
                    case 2:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        k = bre.k(j, eaeVar2);
                        unsafe = bre.d.a;
                        unsafe.putLong(eaeVar3, j, k);
                        x(eaeVar3, i2);
                        break;
                    case 3:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        k = bre.k(j, eaeVar2);
                        unsafe = bre.d.a;
                        unsafe.putLong(eaeVar3, j, k);
                        x(eaeVar3, i2);
                        break;
                    case 4:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 5:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        k = bre.k(j, eaeVar2);
                        unsafe = bre.d.a;
                        unsafe.putLong(eaeVar3, j, k);
                        x(eaeVar3, i2);
                        break;
                    case 6:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 7:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        } else {
                            duc ducVar3 = bre.d;
                            ducVar3.o(eaeVar3, j, ducVar3.y(j, eaeVar2));
                            x(eaeVar3, i2);
                            break;
                        }
                    case 8:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.d(j, eaeVar3, bre.l(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 9:
                        eaeVar3 = eaeVar;
                        p(eaeVar3, eaeVar2, i2);
                        break;
                    case 10:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.d(j, eaeVar3, bre.l(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 11:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 12:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 13:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 14:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        k = bre.k(j, eaeVar2);
                        unsafe = bre.d.a;
                        unsafe.putLong(eaeVar3, j, k);
                        x(eaeVar3, i2);
                        break;
                    case 15:
                        eaeVar3 = eaeVar;
                        if (!r(i2, eaeVar2)) {
                            break;
                        }
                        bre.c(j, eaeVar3, bre.j(j, eaeVar2));
                        x(eaeVar3, i2);
                        break;
                    case 16:
                        if (r(i2, eaeVar2)) {
                            k = bre.k(j, eaeVar2);
                            unsafe = bre.d.a;
                            eaeVar3 = eaeVar;
                            unsafe.putLong(eaeVar3, j, k);
                            x(eaeVar3, i2);
                            break;
                        }
                        eaeVar3 = eaeVar;
                        break;
                    case 17:
                        p(eaeVar, eaeVar2, i2);
                        eaeVar3 = eaeVar;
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
                        this.l.b(eaeVar, eaeVar2, j);
                        eaeVar3 = eaeVar;
                        break;
                    case 50:
                        Class cls = nme.a;
                        Object l = bre.l(j, eaeVar);
                        Object l2 = bre.l(j, eaeVar2);
                        this.n.getClass();
                        bre.d(j, eaeVar, fhe.a(l, l2));
                        eaeVar3 = eaeVar;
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
                        if (q(i3, i2, eaeVar2)) {
                            bre.d(j, eaeVar, bre.l(j, eaeVar2));
                            i = iArr[i2 + 2];
                            bre.c(i & 1048575, eaeVar, i3);
                        }
                        eaeVar3 = eaeVar;
                        break;
                    case 60:
                    case 68:
                        y(eaeVar, eaeVar2, i2);
                        eaeVar3 = eaeVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, eaeVar2)) {
                            bre.d(j, eaeVar, bre.l(j, eaeVar2));
                            i = iArr[i2 + 2];
                            bre.c(i & 1048575, eaeVar, i3);
                        }
                        eaeVar3 = eaeVar;
                        break;
                    default:
                        eaeVar3 = eaeVar;
                        break;
                }
                i2 += 4;
                eaeVar = eaeVar3;
            } else {
                eae eaeVar4 = eaeVar;
                if (!this.g) {
                    nme.a(this.m, eaeVar4, eaeVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.eae r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.e(eae):int");
    }

    @Override
    public final boolean f(defpackage.eae r11, defpackage.eae r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.f(eae, eae):boolean");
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
                                    Object l = bre.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((sge) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(bre.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) bre.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        cme s = s(w);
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
                    if (z2 && !s(w).g(bre.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, d2e d2eVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(dsf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(dsf.f(i10, bArr)));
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
                e = dsf.e(bArr, i, d2eVar);
                valueOf3 = Long.valueOf(d2eVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                valueOf3 = Integer.valueOf(d2eVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(dsf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(dsf.f(i10, bArr));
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
                e = dsf.e(bArr, i, d2eVar);
                if (d2eVar.b == 0) {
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
                e = dsf.d(bArr, i, d2eVar);
                i11 = d2eVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!sre.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, nae.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, d2eVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = d2eVar.c;
                if (obj2 != null) {
                    valueOf3 = nae.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                i11 = d2eVar.a;
                if (i11 == 0) {
                    valueOf3 = m4e.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = m4e.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = dsf.d(bArr, i, d2eVar);
                int i12 = d2eVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.d(bArr, i, d2eVar);
                int i13 = d2eVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = dsf.e(bArr, i, d2eVar);
                long j3 = d2eVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, d2eVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = d2eVar.c;
                    if (obj2 != null) {
                        obj3 = nae.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.d2e r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, d2e):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.d2e r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.j(java.lang.Object, byte[], int, int, int, d2e):int");
    }

    public final void o(long j, Object obj, int i) {
        sge sgeVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((sge) object).a) {
            sge sgeVar2 = sge.b;
            if (sgeVar2.isEmpty()) {
                sgeVar = new sge();
            } else {
                ?? linkedHashMap = new LinkedHashMap(sgeVar2);
                linkedHashMap.a = true;
                sgeVar = linkedHashMap;
            }
            fhe.a(sgeVar, object);
            unsafe.putObject(obj, j, sgeVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(eae eaeVar, eae eaeVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, eaeVar2)) {
            Object l = bre.l(v, eaeVar);
            Object l2 = bre.l(v, eaeVar2);
            if (l != null && l2 != null) {
                l2 = nae.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            bre.d(v, eaeVar, l2);
            x(eaeVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (bre.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tie.r(int, java.lang.Object):boolean");
    }

    public final cme s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        cme cmeVar = (cme) objArr[i2];
        if (cmeVar != null) {
            return cmeVar;
        }
        cme a = ble.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final d1f u(int i) {
        return (d1f) this.b[((i / 4) << 1) + 1];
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

    public final void x(eae eaeVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        bre.c(j, eaeVar, bre.j(j, eaeVar) | (1 << (i2 >>> 20)));
    }

    public final void y(eae eaeVar, eae eaeVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, eaeVar2)) {
            Object l = bre.l(j, eaeVar);
            Object l2 = bre.l(j, eaeVar2);
            if (l != null && l2 != null) {
                bre.d(j, eaeVar, nae.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                bre.d(j, eaeVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            bre.c(i2 & 1048575, eaeVar, i3);
        }
    }

    public final boolean z(eae eaeVar, eae eaeVar2, int i) {
        if (r(i, eaeVar) == r(i, eaeVar2)) {
            return true;
        }
        return false;
    }
}
