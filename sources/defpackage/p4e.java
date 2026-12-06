package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class p4e implements y7e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final zvd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final r5e k;
    public final wzd l;
    public final mbe m;
    public final b3e n;

    static {
        Unsafe unsafe;
        Logger logger = xce.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public p4e(int[] iArr, Object[] objArr, int i, int i2, int i3, zvd zvdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, r5e r5eVar, wzd wzdVar, mbe mbeVar, osd osdVar, b3e b3eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = r5eVar;
        this.l = wzdVar;
        this.m = mbeVar;
        this.f = zvdVar;
        this.n = b3eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) xce.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) xce.l(j, obj)).longValue();
    }

    public static int k(y7e y7eVar, int i, byte[] bArr, int i2, int i3, qxd qxdVar, ynd yndVar) {
        int m = m(y7eVar, bArr, i2, i3, yndVar);
        while (true) {
            qxdVar.add(yndVar.c);
            if (m >= i3) {
                break;
            }
            int d = ldf.d(bArr, m, yndVar);
            if (i != yndVar.a) {
                break;
            }
            m = m(y7eVar, bArr, d, i3, yndVar);
        }
        return m;
    }

    public static int l(y7e y7eVar, byte[] bArr, int i, int i2, int i3, ynd yndVar) {
        p4e p4eVar = (p4e) y7eVar;
        Object a = p4eVar.a();
        int j = p4eVar.j(a, bArr, i, i2, i3, yndVar);
        p4eVar.b(a);
        yndVar.c = a;
        return j;
    }

    public static int m(y7e y7eVar, byte[] bArr, int i, int i2, ynd yndVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = ldf.c(i4, bArr, i3, yndVar);
            i4 = yndVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = y7eVar.a();
            int i6 = i5 + i4;
            y7eVar.c(a, bArr, i5, i6, yndVar);
            y7eVar.b(a);
            yndVar.c = a;
            return i6;
        }
        throw zxd.a();
    }

    public static defpackage.p4e n(defpackage.i7e r24, defpackage.r5e r25, defpackage.wzd r26, defpackage.mbe r27, defpackage.osd r28, defpackage.b3e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.n(i7e, r5e, wzd, mbe, osd, b3e):p4e");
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
                Object l = xce.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((o2e) l).a = false;
                    xce.d(v, obj, l);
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
        ((zvd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.ynd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.c(java.lang.Object, byte[], int, int, ynd):void");
    }

    @Override
    public final void d(zvd zvdVar, zvd zvdVar2) {
        zvd zvdVar3;
        long k;
        Unsafe unsafe;
        int i;
        zvdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        } else {
                            yhc yhcVar = xce.d;
                            yhcVar.m(zvdVar3, j, yhcVar.A(zvdVar2, j));
                            x(zvdVar3, i2);
                            break;
                        }
                    case 1:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        } else {
                            yhc yhcVar2 = xce.d;
                            yhcVar2.n(zvdVar3, j, yhcVar2.z(j, zvdVar2));
                            x(zvdVar3, i2);
                            break;
                        }
                    case 2:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        k = xce.k(j, zvdVar2);
                        unsafe = xce.d.a;
                        unsafe.putLong(zvdVar3, j, k);
                        x(zvdVar3, i2);
                        break;
                    case 3:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        k = xce.k(j, zvdVar2);
                        unsafe = xce.d.a;
                        unsafe.putLong(zvdVar3, j, k);
                        x(zvdVar3, i2);
                        break;
                    case 4:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 5:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        k = xce.k(j, zvdVar2);
                        unsafe = xce.d.a;
                        unsafe.putLong(zvdVar3, j, k);
                        x(zvdVar3, i2);
                        break;
                    case 6:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 7:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        } else {
                            yhc yhcVar3 = xce.d;
                            yhcVar3.o(zvdVar3, j, yhcVar3.y(j, zvdVar2));
                            x(zvdVar3, i2);
                            break;
                        }
                    case 8:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.d(j, zvdVar3, xce.l(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 9:
                        zvdVar3 = zvdVar;
                        p(zvdVar3, zvdVar2, i2);
                        break;
                    case 10:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.d(j, zvdVar3, xce.l(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 11:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 12:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 13:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 14:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        k = xce.k(j, zvdVar2);
                        unsafe = xce.d.a;
                        unsafe.putLong(zvdVar3, j, k);
                        x(zvdVar3, i2);
                        break;
                    case 15:
                        zvdVar3 = zvdVar;
                        if (!r(i2, zvdVar2)) {
                            break;
                        }
                        xce.c(j, zvdVar3, xce.j(j, zvdVar2));
                        x(zvdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, zvdVar2)) {
                            k = xce.k(j, zvdVar2);
                            unsafe = xce.d.a;
                            zvdVar3 = zvdVar;
                            unsafe.putLong(zvdVar3, j, k);
                            x(zvdVar3, i2);
                            break;
                        }
                        zvdVar3 = zvdVar;
                        break;
                    case 17:
                        p(zvdVar, zvdVar2, i2);
                        zvdVar3 = zvdVar;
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
                        this.l.b(zvdVar, zvdVar2, j);
                        zvdVar3 = zvdVar;
                        break;
                    case 50:
                        Class cls = j8e.a;
                        Object l = xce.l(j, zvdVar);
                        Object l2 = xce.l(j, zvdVar2);
                        this.n.getClass();
                        xce.d(j, zvdVar, b3e.a(l, l2));
                        zvdVar3 = zvdVar;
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
                        if (q(i3, i2, zvdVar2)) {
                            xce.d(j, zvdVar, xce.l(j, zvdVar2));
                            i = iArr[i2 + 2];
                            xce.c(i & 1048575, zvdVar, i3);
                        }
                        zvdVar3 = zvdVar;
                        break;
                    case 60:
                    case 68:
                        y(zvdVar, zvdVar2, i2);
                        zvdVar3 = zvdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, zvdVar2)) {
                            xce.d(j, zvdVar, xce.l(j, zvdVar2));
                            i = iArr[i2 + 2];
                            xce.c(i & 1048575, zvdVar, i3);
                        }
                        zvdVar3 = zvdVar;
                        break;
                    default:
                        zvdVar3 = zvdVar;
                        break;
                }
                i2 += 4;
                zvdVar = zvdVar3;
            } else {
                zvd zvdVar4 = zvdVar;
                if (!this.g) {
                    j8e.a(this.m, zvdVar4, zvdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.zvd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.e(zvd):int");
    }

    @Override
    public final boolean f(defpackage.zvd r11, defpackage.zvd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.f(zvd, zvd):boolean");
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
                                    Object l = xce.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((o2e) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(xce.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) xce.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        y7e s = s(w);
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
                    if (z2 && !s(w).g(xce.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ynd yndVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(ldf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(ldf.f(i10, bArr)));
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
                e = ldf.e(bArr, i, yndVar);
                valueOf3 = Long.valueOf(yndVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = ldf.d(bArr, i, yndVar);
                valueOf3 = Integer.valueOf(yndVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(ldf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(ldf.f(i10, bArr));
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
                e = ldf.e(bArr, i, yndVar);
                if (yndVar.b == 0) {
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
                e = ldf.d(bArr, i, yndVar);
                i11 = yndVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!ode.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, iwd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, yndVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = yndVar.c;
                if (obj2 != null) {
                    valueOf3 = iwd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = ldf.d(bArr, i, yndVar);
                i11 = yndVar.a;
                if (i11 == 0) {
                    valueOf3 = iqd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = iqd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = ldf.d(bArr, i, yndVar);
                int i12 = yndVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = ldf.d(bArr, i, yndVar);
                int i13 = yndVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = ldf.e(bArr, i, yndVar);
                long j3 = yndVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, yndVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = yndVar.c;
                    if (obj2 != null) {
                        obj3 = iwd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.ynd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, ynd):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.ynd r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.j(java.lang.Object, byte[], int, int, int, ynd):int");
    }

    public final void o(long j, Object obj, int i) {
        o2e o2eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((o2e) object).a) {
            o2e o2eVar2 = o2e.b;
            if (o2eVar2.isEmpty()) {
                o2eVar = new o2e();
            } else {
                ?? linkedHashMap = new LinkedHashMap(o2eVar2);
                linkedHashMap.a = true;
                o2eVar = linkedHashMap;
            }
            b3e.a(o2eVar, object);
            unsafe.putObject(obj, j, o2eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(zvd zvdVar, zvd zvdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, zvdVar2)) {
            Object l = xce.l(v, zvdVar);
            Object l2 = xce.l(v, zvdVar2);
            if (l != null && l2 != null) {
                l2 = iwd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            xce.d(v, zvdVar, l2);
            x(zvdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (xce.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4e.r(int, java.lang.Object):boolean");
    }

    public final y7e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        y7e y7eVar = (y7e) objArr[i2];
        if (y7eVar != null) {
            return y7eVar;
        }
        y7e a = w6e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final ane u(int i) {
        return (ane) this.b[((i / 4) << 1) + 1];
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

    public final void x(zvd zvdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        xce.c(j, zvdVar, xce.j(j, zvdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(zvd zvdVar, zvd zvdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, zvdVar2)) {
            Object l = xce.l(j, zvdVar);
            Object l2 = xce.l(j, zvdVar2);
            if (l != null && l2 != null) {
                xce.d(j, zvdVar, iwd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                xce.d(j, zvdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            xce.c(i2 & 1048575, zvdVar, i3);
        }
    }

    public final boolean z(zvd zvdVar, zvd zvdVar2, int i) {
        if (r(i, zvdVar) == r(i, zvdVar2)) {
            return true;
        }
        return false;
    }
}
