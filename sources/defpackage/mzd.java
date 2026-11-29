package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class mzd implements v2e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final vqd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final o0e k;
    public final tud l;
    public final j6e m;
    public final yxd n;

    static {
        Unsafe unsafe;
        Logger logger = v7e.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public mzd(int[] iArr, Object[] objArr, int i, int i2, int i3, vqd vqdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, o0e o0eVar, tud tudVar, j6e j6eVar, jnd jndVar, yxd yxdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = o0eVar;
        this.l = tudVar;
        this.m = j6eVar;
        this.f = vqdVar;
        this.n = yxdVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) v7e.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) v7e.l(j, obj)).longValue();
    }

    public static int k(v2e v2eVar, int i, byte[] bArr, int i2, int i3, msd msdVar, uid uidVar) {
        int m = m(v2eVar, bArr, i2, i3, uidVar);
        while (true) {
            msdVar.add(uidVar.c);
            if (m >= i3) {
                break;
            }
            int d = s7f.d(bArr, m, uidVar);
            if (i != uidVar.a) {
                break;
            }
            m = m(v2eVar, bArr, d, i3, uidVar);
        }
        return m;
    }

    public static int l(v2e v2eVar, byte[] bArr, int i, int i2, int i3, uid uidVar) {
        mzd mzdVar = (mzd) v2eVar;
        Object a = mzdVar.a();
        int j = mzdVar.j(a, bArr, i, i2, i3, uidVar);
        mzdVar.b(a);
        uidVar.c = a;
        return j;
    }

    public static int m(v2e v2eVar, byte[] bArr, int i, int i2, uid uidVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = s7f.c(i4, bArr, i3, uidVar);
            i4 = uidVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = v2eVar.a();
            int i6 = i5 + i4;
            v2eVar.c(a, bArr, i5, i6, uidVar);
            v2eVar.b(a);
            uidVar.c = a;
            return i6;
        }
        throw vsd.a();
    }

    public static defpackage.mzd n(defpackage.f2e r24, defpackage.o0e r25, defpackage.tud r26, defpackage.j6e r27, defpackage.jnd r28, defpackage.yxd r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.n(f2e, o0e, tud, j6e, jnd, yxd):mzd");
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
                Object l = v7e.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((lxd) l).a = false;
                    v7e.d(v, obj, l);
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
        ((vqd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.uid r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.c(java.lang.Object, byte[], int, int, uid):void");
    }

    @Override
    public final void d(vqd vqdVar, vqd vqdVar2) {
        vqd vqdVar3;
        long k;
        Unsafe unsafe;
        int i;
        vqdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        } else {
                            edc edcVar = v7e.d;
                            edcVar.m(vqdVar3, j, edcVar.A(vqdVar2, j));
                            x(vqdVar3, i2);
                            break;
                        }
                    case 1:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        } else {
                            edc edcVar2 = v7e.d;
                            edcVar2.n(vqdVar3, j, edcVar2.z(j, vqdVar2));
                            x(vqdVar3, i2);
                            break;
                        }
                    case 2:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        k = v7e.k(j, vqdVar2);
                        unsafe = v7e.d.a;
                        unsafe.putLong(vqdVar3, j, k);
                        x(vqdVar3, i2);
                        break;
                    case 3:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        k = v7e.k(j, vqdVar2);
                        unsafe = v7e.d.a;
                        unsafe.putLong(vqdVar3, j, k);
                        x(vqdVar3, i2);
                        break;
                    case 4:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 5:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        k = v7e.k(j, vqdVar2);
                        unsafe = v7e.d.a;
                        unsafe.putLong(vqdVar3, j, k);
                        x(vqdVar3, i2);
                        break;
                    case 6:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 7:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        } else {
                            edc edcVar3 = v7e.d;
                            edcVar3.o(vqdVar3, j, edcVar3.y(j, vqdVar2));
                            x(vqdVar3, i2);
                            break;
                        }
                    case 8:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.d(j, vqdVar3, v7e.l(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 9:
                        vqdVar3 = vqdVar;
                        p(vqdVar3, vqdVar2, i2);
                        break;
                    case 10:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.d(j, vqdVar3, v7e.l(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 11:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 12:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 13:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 14:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        k = v7e.k(j, vqdVar2);
                        unsafe = v7e.d.a;
                        unsafe.putLong(vqdVar3, j, k);
                        x(vqdVar3, i2);
                        break;
                    case 15:
                        vqdVar3 = vqdVar;
                        if (!r(i2, vqdVar2)) {
                            break;
                        }
                        v7e.c(j, vqdVar3, v7e.j(j, vqdVar2));
                        x(vqdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, vqdVar2)) {
                            k = v7e.k(j, vqdVar2);
                            unsafe = v7e.d.a;
                            vqdVar3 = vqdVar;
                            unsafe.putLong(vqdVar3, j, k);
                            x(vqdVar3, i2);
                            break;
                        }
                        vqdVar3 = vqdVar;
                        break;
                    case 17:
                        p(vqdVar, vqdVar2, i2);
                        vqdVar3 = vqdVar;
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
                        this.l.b(vqdVar, vqdVar2, j);
                        vqdVar3 = vqdVar;
                        break;
                    case 50:
                        Class cls = g3e.a;
                        Object l = v7e.l(j, vqdVar);
                        Object l2 = v7e.l(j, vqdVar2);
                        this.n.getClass();
                        v7e.d(j, vqdVar, yxd.a(l, l2));
                        vqdVar3 = vqdVar;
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
                        if (q(i3, i2, vqdVar2)) {
                            v7e.d(j, vqdVar, v7e.l(j, vqdVar2));
                            i = iArr[i2 + 2];
                            v7e.c(i & 1048575, vqdVar, i3);
                        }
                        vqdVar3 = vqdVar;
                        break;
                    case 60:
                    case 68:
                        y(vqdVar, vqdVar2, i2);
                        vqdVar3 = vqdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, vqdVar2)) {
                            v7e.d(j, vqdVar, v7e.l(j, vqdVar2));
                            i = iArr[i2 + 2];
                            v7e.c(i & 1048575, vqdVar, i3);
                        }
                        vqdVar3 = vqdVar;
                        break;
                    default:
                        vqdVar3 = vqdVar;
                        break;
                }
                i2 += 4;
                vqdVar = vqdVar3;
            } else {
                vqd vqdVar4 = vqdVar;
                if (!this.g) {
                    g3e.a(this.m, vqdVar4, vqdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.vqd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.e(vqd):int");
    }

    @Override
    public final boolean f(defpackage.vqd r11, defpackage.vqd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.f(vqd, vqd):boolean");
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
                                    Object l = v7e.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((lxd) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(v7e.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) v7e.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        v2e s = s(w);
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
                    if (z2 && !s(w).g(v7e.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, uid uidVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(s7f.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(s7f.f(i10, bArr)));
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
                e = s7f.e(bArr, i, uidVar);
                valueOf3 = Long.valueOf(uidVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = s7f.d(bArr, i, uidVar);
                valueOf3 = Integer.valueOf(uidVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(s7f.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(s7f.f(i10, bArr));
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
                e = s7f.e(bArr, i, uidVar);
                if (uidVar.b == 0) {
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
                e = s7f.d(bArr, i, uidVar);
                i11 = uidVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!m8e.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, erd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, uidVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = uidVar.c;
                if (obj2 != null) {
                    valueOf3 = erd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = s7f.d(bArr, i, uidVar);
                i11 = uidVar.a;
                if (i11 == 0) {
                    valueOf3 = eld.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = eld.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = s7f.d(bArr, i, uidVar);
                int i12 = uidVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = s7f.d(bArr, i, uidVar);
                int i13 = uidVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = s7f.e(bArr, i, uidVar);
                long j3 = uidVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, uidVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = uidVar.c;
                    if (obj2 != null) {
                        obj3 = erd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.uid r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, uid):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.uid r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.j(java.lang.Object, byte[], int, int, int, uid):int");
    }

    public final void o(long j, Object obj, int i) {
        lxd lxdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((lxd) object).a) {
            lxd lxdVar2 = lxd.b;
            if (lxdVar2.isEmpty()) {
                lxdVar = new lxd();
            } else {
                ?? linkedHashMap = new LinkedHashMap(lxdVar2);
                linkedHashMap.a = true;
                lxdVar = linkedHashMap;
            }
            yxd.a(lxdVar, object);
            unsafe.putObject(obj, j, lxdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(vqd vqdVar, vqd vqdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, vqdVar2)) {
            Object l = v7e.l(v, vqdVar);
            Object l2 = v7e.l(v, vqdVar2);
            if (l != null && l2 != null) {
                l2 = erd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            v7e.d(v, vqdVar, l2);
            x(vqdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (v7e.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzd.r(int, java.lang.Object):boolean");
    }

    public final v2e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        v2e v2eVar = (v2e) objArr[i2];
        if (v2eVar != null) {
            return v2eVar;
        }
        v2e a = t1e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final yhe u(int i) {
        return (yhe) this.b[((i / 4) << 1) + 1];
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

    public final void x(vqd vqdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        v7e.c(j, vqdVar, v7e.j(j, vqdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(vqd vqdVar, vqd vqdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, vqdVar2)) {
            Object l = v7e.l(j, vqdVar);
            Object l2 = v7e.l(j, vqdVar2);
            if (l != null && l2 != null) {
                v7e.d(j, vqdVar, erd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                v7e.d(j, vqdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            v7e.c(i2 & 1048575, vqdVar, i3);
        }
    }

    public final boolean z(vqd vqdVar, vqd vqdVar2, int i) {
        if (r(i, vqdVar) == r(i, vqdVar2)) {
            return true;
        }
        return false;
    }
}
