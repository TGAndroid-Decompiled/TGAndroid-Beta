package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class k4e implements t7e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final uvd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final m5e k;
    public final szd l;
    public final hbe m;
    public final w2e n;

    static {
        Unsafe unsafe;
        Logger logger = sce.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public k4e(int[] iArr, Object[] objArr, int i, int i2, int i3, uvd uvdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, m5e m5eVar, szd szdVar, hbe hbeVar, jsd jsdVar, w2e w2eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = m5eVar;
        this.l = szdVar;
        this.m = hbeVar;
        this.f = uvdVar;
        this.n = w2eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) sce.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) sce.l(j, obj)).longValue();
    }

    public static int k(t7e t7eVar, int i, byte[] bArr, int i2, int i3, lxd lxdVar, tnd tndVar) {
        int m = m(t7eVar, bArr, i2, i3, tndVar);
        while (true) {
            lxdVar.add(tndVar.c);
            if (m >= i3) {
                break;
            }
            int d = fdf.d(bArr, m, tndVar);
            if (i != tndVar.a) {
                break;
            }
            m = m(t7eVar, bArr, d, i3, tndVar);
        }
        return m;
    }

    public static int l(t7e t7eVar, byte[] bArr, int i, int i2, int i3, tnd tndVar) {
        k4e k4eVar = (k4e) t7eVar;
        Object a = k4eVar.a();
        int j = k4eVar.j(a, bArr, i, i2, i3, tndVar);
        k4eVar.b(a);
        tndVar.c = a;
        return j;
    }

    public static int m(t7e t7eVar, byte[] bArr, int i, int i2, tnd tndVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = fdf.c(i4, bArr, i3, tndVar);
            i4 = tndVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = t7eVar.a();
            int i6 = i5 + i4;
            t7eVar.c(a, bArr, i5, i6, tndVar);
            t7eVar.b(a);
            tndVar.c = a;
            return i6;
        }
        throw uxd.a();
    }

    public static defpackage.k4e n(defpackage.d7e r24, defpackage.m5e r25, defpackage.szd r26, defpackage.hbe r27, defpackage.jsd r28, defpackage.w2e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.n(d7e, m5e, szd, hbe, jsd, w2e):k4e");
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
                Object l = sce.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((j2e) l).a = false;
                    sce.d(v, obj, l);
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
        ((uvd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.tnd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.c(java.lang.Object, byte[], int, int, tnd):void");
    }

    @Override
    public final void d(uvd uvdVar, uvd uvdVar2) {
        uvd uvdVar3;
        long k;
        Unsafe unsafe;
        int i;
        uvdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        } else {
                            rhc rhcVar = sce.d;
                            rhcVar.m(uvdVar3, j, rhcVar.A(uvdVar2, j));
                            x(uvdVar3, i2);
                            break;
                        }
                    case 1:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        } else {
                            rhc rhcVar2 = sce.d;
                            rhcVar2.n(uvdVar3, j, rhcVar2.z(j, uvdVar2));
                            x(uvdVar3, i2);
                            break;
                        }
                    case 2:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        k = sce.k(j, uvdVar2);
                        unsafe = sce.d.a;
                        unsafe.putLong(uvdVar3, j, k);
                        x(uvdVar3, i2);
                        break;
                    case 3:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        k = sce.k(j, uvdVar2);
                        unsafe = sce.d.a;
                        unsafe.putLong(uvdVar3, j, k);
                        x(uvdVar3, i2);
                        break;
                    case 4:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 5:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        k = sce.k(j, uvdVar2);
                        unsafe = sce.d.a;
                        unsafe.putLong(uvdVar3, j, k);
                        x(uvdVar3, i2);
                        break;
                    case 6:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 7:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        } else {
                            rhc rhcVar3 = sce.d;
                            rhcVar3.o(uvdVar3, j, rhcVar3.y(j, uvdVar2));
                            x(uvdVar3, i2);
                            break;
                        }
                    case 8:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.d(j, uvdVar3, sce.l(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 9:
                        uvdVar3 = uvdVar;
                        p(uvdVar3, uvdVar2, i2);
                        break;
                    case 10:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.d(j, uvdVar3, sce.l(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 11:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 12:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 13:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 14:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        k = sce.k(j, uvdVar2);
                        unsafe = sce.d.a;
                        unsafe.putLong(uvdVar3, j, k);
                        x(uvdVar3, i2);
                        break;
                    case 15:
                        uvdVar3 = uvdVar;
                        if (!r(i2, uvdVar2)) {
                            break;
                        }
                        sce.c(j, uvdVar3, sce.j(j, uvdVar2));
                        x(uvdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, uvdVar2)) {
                            k = sce.k(j, uvdVar2);
                            unsafe = sce.d.a;
                            uvdVar3 = uvdVar;
                            unsafe.putLong(uvdVar3, j, k);
                            x(uvdVar3, i2);
                            break;
                        }
                        uvdVar3 = uvdVar;
                        break;
                    case 17:
                        p(uvdVar, uvdVar2, i2);
                        uvdVar3 = uvdVar;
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
                        this.l.b(uvdVar, uvdVar2, j);
                        uvdVar3 = uvdVar;
                        break;
                    case 50:
                        Class cls = e8e.a;
                        Object l = sce.l(j, uvdVar);
                        Object l2 = sce.l(j, uvdVar2);
                        this.n.getClass();
                        sce.d(j, uvdVar, w2e.a(l, l2));
                        uvdVar3 = uvdVar;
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
                        if (q(i3, i2, uvdVar2)) {
                            sce.d(j, uvdVar, sce.l(j, uvdVar2));
                            i = iArr[i2 + 2];
                            sce.c(i & 1048575, uvdVar, i3);
                        }
                        uvdVar3 = uvdVar;
                        break;
                    case 60:
                    case 68:
                        y(uvdVar, uvdVar2, i2);
                        uvdVar3 = uvdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, uvdVar2)) {
                            sce.d(j, uvdVar, sce.l(j, uvdVar2));
                            i = iArr[i2 + 2];
                            sce.c(i & 1048575, uvdVar, i3);
                        }
                        uvdVar3 = uvdVar;
                        break;
                    default:
                        uvdVar3 = uvdVar;
                        break;
                }
                i2 += 4;
                uvdVar = uvdVar3;
            } else {
                uvd uvdVar4 = uvdVar;
                if (!this.g) {
                    e8e.a(this.m, uvdVar4, uvdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.uvd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.e(uvd):int");
    }

    @Override
    public final boolean f(defpackage.uvd r11, defpackage.uvd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.f(uvd, uvd):boolean");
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
                                    Object l = sce.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((j2e) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(sce.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) sce.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        t7e s = s(w);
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
                    if (z2 && !s(w).g(sce.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, tnd tndVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(fdf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(fdf.f(i10, bArr)));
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
                e = fdf.e(bArr, i, tndVar);
                valueOf3 = Long.valueOf(tndVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                valueOf3 = Integer.valueOf(tndVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(fdf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(fdf.f(i10, bArr));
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
                e = fdf.e(bArr, i, tndVar);
                if (tndVar.b == 0) {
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
                e = fdf.d(bArr, i, tndVar);
                i11 = tndVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!jde.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, dwd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, tndVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = tndVar.c;
                if (obj2 != null) {
                    valueOf3 = dwd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                i11 = tndVar.a;
                if (i11 == 0) {
                    valueOf3 = eqd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = eqd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = fdf.d(bArr, i, tndVar);
                int i12 = tndVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.d(bArr, i, tndVar);
                int i13 = tndVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = fdf.e(bArr, i, tndVar);
                long j3 = tndVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, tndVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = tndVar.c;
                    if (obj2 != null) {
                        obj3 = dwd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.tnd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, tnd):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.tnd r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.j(java.lang.Object, byte[], int, int, int, tnd):int");
    }

    public final void o(long j, Object obj, int i) {
        j2e j2eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((j2e) object).a) {
            j2e j2eVar2 = j2e.b;
            if (j2eVar2.isEmpty()) {
                j2eVar = new j2e();
            } else {
                ?? linkedHashMap = new LinkedHashMap(j2eVar2);
                linkedHashMap.a = true;
                j2eVar = linkedHashMap;
            }
            w2e.a(j2eVar, object);
            unsafe.putObject(obj, j, j2eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(uvd uvdVar, uvd uvdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, uvdVar2)) {
            Object l = sce.l(v, uvdVar);
            Object l2 = sce.l(v, uvdVar2);
            if (l != null && l2 != null) {
                l2 = dwd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            sce.d(v, uvdVar, l2);
            x(uvdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (sce.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.r(int, java.lang.Object):boolean");
    }

    public final t7e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        t7e t7eVar = (t7e) objArr[i2];
        if (t7eVar != null) {
            return t7eVar;
        }
        t7e a = r6e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final ume u(int i) {
        return (ume) this.b[((i / 4) << 1) + 1];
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

    public final void x(uvd uvdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        sce.c(j, uvdVar, sce.j(j, uvdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(uvd uvdVar, uvd uvdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, uvdVar2)) {
            Object l = sce.l(j, uvdVar);
            Object l2 = sce.l(j, uvdVar2);
            if (l != null && l2 != null) {
                sce.d(j, uvdVar, dwd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                sce.d(j, uvdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            sce.c(i2 & 1048575, uvdVar, i3);
        }
    }

    public final boolean z(uvd uvdVar, uvd uvdVar2, int i) {
        if (r(i, uvdVar) == r(i, uvdVar2)) {
            return true;
        }
        return false;
    }
}
