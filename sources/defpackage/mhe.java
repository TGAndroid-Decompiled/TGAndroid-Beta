package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class mhe implements wke {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final x8e f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final pie k;
    public final uce l;
    public final koe m;
    public final yfe n;

    static {
        Unsafe unsafe;
        Logger logger = vpe.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public mhe(int[] iArr, Object[] objArr, int i, int i2, int i3, x8e x8eVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, pie pieVar, uce uceVar, koe koeVar, l5e l5eVar, yfe yfeVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = pieVar;
        this.l = uceVar;
        this.m = koeVar;
        this.f = x8eVar;
        this.n = yfeVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) vpe.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) vpe.l(j, obj)).longValue();
    }

    public static int k(wke wkeVar, int i, byte[] bArr, int i2, int i3, oae oaeVar, y0e y0eVar) {
        int m = m(wkeVar, bArr, i2, i3, y0eVar);
        while (true) {
            oaeVar.add(y0eVar.c);
            if (m >= i3) {
                break;
            }
            int d = yqf.d(bArr, m, y0eVar);
            if (i != y0eVar.a) {
                break;
            }
            m = m(wkeVar, bArr, d, i3, y0eVar);
        }
        return m;
    }

    public static int l(wke wkeVar, byte[] bArr, int i, int i2, int i3, y0e y0eVar) {
        mhe mheVar = (mhe) wkeVar;
        Object a = mheVar.a();
        int j = mheVar.j(a, bArr, i, i2, i3, y0eVar);
        mheVar.b(a);
        y0eVar.c = a;
        return j;
    }

    public static int m(wke wkeVar, byte[] bArr, int i, int i2, y0e y0eVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = yqf.c(i4, bArr, i3, y0eVar);
            i4 = y0eVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = wkeVar.a();
            int i6 = i5 + i4;
            wkeVar.c(a, bArr, i5, i6, y0eVar);
            wkeVar.b(a);
            y0eVar.c = a;
            return i6;
        }
        throw xae.a();
    }

    public static defpackage.mhe n(defpackage.fke r24, defpackage.pie r25, defpackage.uce r26, defpackage.koe r27, defpackage.l5e r28, defpackage.yfe r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.n(fke, pie, uce, koe, l5e, yfe):mhe");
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
                Object l = vpe.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((lfe) l).a = false;
                    vpe.d(v, obj, l);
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
        ((x8e) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.y0e r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.c(java.lang.Object, byte[], int, int, y0e):void");
    }

    @Override
    public final void d(x8e x8eVar, x8e x8eVar2) {
        x8e x8eVar3;
        long k;
        Unsafe unsafe;
        int i;
        x8eVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        } else {
                            etc etcVar = vpe.d;
                            etcVar.m(x8eVar3, j, etcVar.A(x8eVar2, j));
                            x(x8eVar3, i2);
                            break;
                        }
                    case 1:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        } else {
                            etc etcVar2 = vpe.d;
                            etcVar2.n(x8eVar3, j, etcVar2.z(j, x8eVar2));
                            x(x8eVar3, i2);
                            break;
                        }
                    case 2:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        k = vpe.k(j, x8eVar2);
                        unsafe = vpe.d.a;
                        unsafe.putLong(x8eVar3, j, k);
                        x(x8eVar3, i2);
                        break;
                    case 3:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        k = vpe.k(j, x8eVar2);
                        unsafe = vpe.d.a;
                        unsafe.putLong(x8eVar3, j, k);
                        x(x8eVar3, i2);
                        break;
                    case 4:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 5:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        k = vpe.k(j, x8eVar2);
                        unsafe = vpe.d.a;
                        unsafe.putLong(x8eVar3, j, k);
                        x(x8eVar3, i2);
                        break;
                    case 6:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 7:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        } else {
                            etc etcVar3 = vpe.d;
                            etcVar3.o(x8eVar3, j, etcVar3.y(j, x8eVar2));
                            x(x8eVar3, i2);
                            break;
                        }
                    case 8:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.d(j, x8eVar3, vpe.l(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 9:
                        x8eVar3 = x8eVar;
                        p(x8eVar3, x8eVar2, i2);
                        break;
                    case 10:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.d(j, x8eVar3, vpe.l(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 11:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 12:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 13:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 14:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        k = vpe.k(j, x8eVar2);
                        unsafe = vpe.d.a;
                        unsafe.putLong(x8eVar3, j, k);
                        x(x8eVar3, i2);
                        break;
                    case 15:
                        x8eVar3 = x8eVar;
                        if (!r(i2, x8eVar2)) {
                            break;
                        }
                        vpe.c(j, x8eVar3, vpe.j(j, x8eVar2));
                        x(x8eVar3, i2);
                        break;
                    case 16:
                        if (r(i2, x8eVar2)) {
                            k = vpe.k(j, x8eVar2);
                            unsafe = vpe.d.a;
                            x8eVar3 = x8eVar;
                            unsafe.putLong(x8eVar3, j, k);
                            x(x8eVar3, i2);
                            break;
                        }
                        x8eVar3 = x8eVar;
                        break;
                    case 17:
                        p(x8eVar, x8eVar2, i2);
                        x8eVar3 = x8eVar;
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
                        this.l.b(x8eVar, x8eVar2, j);
                        x8eVar3 = x8eVar;
                        break;
                    case 50:
                        Class cls = hle.a;
                        Object l = vpe.l(j, x8eVar);
                        Object l2 = vpe.l(j, x8eVar2);
                        this.n.getClass();
                        vpe.d(j, x8eVar, yfe.a(l, l2));
                        x8eVar3 = x8eVar;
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
                        if (q(i3, i2, x8eVar2)) {
                            vpe.d(j, x8eVar, vpe.l(j, x8eVar2));
                            i = iArr[i2 + 2];
                            vpe.c(i & 1048575, x8eVar, i3);
                        }
                        x8eVar3 = x8eVar;
                        break;
                    case 60:
                    case 68:
                        y(x8eVar, x8eVar2, i2);
                        x8eVar3 = x8eVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, x8eVar2)) {
                            vpe.d(j, x8eVar, vpe.l(j, x8eVar2));
                            i = iArr[i2 + 2];
                            vpe.c(i & 1048575, x8eVar, i3);
                        }
                        x8eVar3 = x8eVar;
                        break;
                    default:
                        x8eVar3 = x8eVar;
                        break;
                }
                i2 += 4;
                x8eVar = x8eVar3;
            } else {
                x8e x8eVar4 = x8eVar;
                if (!this.g) {
                    hle.a(this.m, x8eVar4, x8eVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.x8e r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.e(x8e):int");
    }

    @Override
    public final boolean f(defpackage.x8e r11, defpackage.x8e r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.f(x8e, x8e):boolean");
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
                                    Object l = vpe.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((lfe) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(vpe.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) vpe.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        wke s = s(w);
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
                    if (z2 && !s(w).g(vpe.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, y0e y0eVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(yqf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(yqf.f(i10, bArr)));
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
                e = yqf.e(bArr, i, y0eVar);
                valueOf3 = Long.valueOf(y0eVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = yqf.d(bArr, i, y0eVar);
                valueOf3 = Integer.valueOf(y0eVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(yqf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(yqf.f(i10, bArr));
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
                e = yqf.e(bArr, i, y0eVar);
                if (y0eVar.b == 0) {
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
                e = yqf.d(bArr, i, y0eVar);
                i11 = y0eVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!mqe.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, g9e.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, y0eVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = y0eVar.c;
                if (obj2 != null) {
                    valueOf3 = g9e.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = yqf.d(bArr, i, y0eVar);
                i11 = y0eVar.a;
                if (i11 == 0) {
                    valueOf3 = g3e.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = g3e.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = yqf.d(bArr, i, y0eVar);
                int i12 = y0eVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = yqf.d(bArr, i, y0eVar);
                int i13 = y0eVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = yqf.e(bArr, i, y0eVar);
                long j3 = y0eVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, y0eVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = y0eVar.c;
                    if (obj2 != null) {
                        obj3 = g9e.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.y0e r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, y0e):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.y0e r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.j(java.lang.Object, byte[], int, int, int, y0e):int");
    }

    public final void o(long j, Object obj, int i) {
        lfe lfeVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((lfe) object).a) {
            lfe lfeVar2 = lfe.b;
            if (lfeVar2.isEmpty()) {
                lfeVar = new lfe();
            } else {
                ?? linkedHashMap = new LinkedHashMap(lfeVar2);
                linkedHashMap.a = true;
                lfeVar = linkedHashMap;
            }
            yfe.a(lfeVar, object);
            unsafe.putObject(obj, j, lfeVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(x8e x8eVar, x8e x8eVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, x8eVar2)) {
            Object l = vpe.l(v, x8eVar);
            Object l2 = vpe.l(v, x8eVar2);
            if (l != null && l2 != null) {
                l2 = g9e.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            vpe.d(v, x8eVar, l2);
            x(x8eVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (vpe.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhe.r(int, java.lang.Object):boolean");
    }

    public final wke s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        wke wkeVar = (wke) objArr[i2];
        if (wkeVar != null) {
            return wkeVar;
        }
        wke a = uje.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final yze u(int i) {
        return (yze) this.b[((i / 4) << 1) + 1];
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

    public final void x(x8e x8eVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        vpe.c(j, x8eVar, vpe.j(j, x8eVar) | (1 << (i2 >>> 20)));
    }

    public final void y(x8e x8eVar, x8e x8eVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, x8eVar2)) {
            Object l = vpe.l(j, x8eVar);
            Object l2 = vpe.l(j, x8eVar2);
            if (l != null && l2 != null) {
                vpe.d(j, x8eVar, g9e.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                vpe.d(j, x8eVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            vpe.c(i2 & 1048575, x8eVar, i3);
        }
    }

    public final boolean z(x8e x8eVar, x8e x8eVar2, int i) {
        if (r(i, x8eVar) == r(i, x8eVar2)) {
            return true;
        }
        return false;
    }
}
