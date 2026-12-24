package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class pae implements yde {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final b2e f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final rbe k;
    public final y5e l;
    public final nhe m;
    public final b9e n;

    static {
        Unsafe unsafe;
        Logger logger = yie.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public pae(int[] iArr, Object[] objArr, int i, int i2, int i3, b2e b2eVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, rbe rbeVar, y5e y5eVar, nhe nheVar, oyd oydVar, b9e b9eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = rbeVar;
        this.l = y5eVar;
        this.m = nheVar;
        this.f = b2eVar;
        this.n = b9eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) yie.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) yie.l(j, obj)).longValue();
    }

    public static int k(yde ydeVar, int i, byte[] bArr, int i2, int i3, s3e s3eVar, ytd ytdVar) {
        int m = m(ydeVar, bArr, i2, i3, ytdVar);
        while (true) {
            s3eVar.add(ytdVar.c);
            if (m >= i3) {
                break;
            }
            int d = ljf.d(bArr, m, ytdVar);
            if (i != ytdVar.a) {
                break;
            }
            m = m(ydeVar, bArr, d, i3, ytdVar);
        }
        return m;
    }

    public static int l(yde ydeVar, byte[] bArr, int i, int i2, int i3, ytd ytdVar) {
        pae paeVar = (pae) ydeVar;
        Object a = paeVar.a();
        int j = paeVar.j(a, bArr, i, i2, i3, ytdVar);
        paeVar.b(a);
        ytdVar.c = a;
        return j;
    }

    public static int m(yde ydeVar, byte[] bArr, int i, int i2, ytd ytdVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = ljf.c(i4, bArr, i3, ytdVar);
            i4 = ytdVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = ydeVar.a();
            int i6 = i5 + i4;
            ydeVar.c(a, bArr, i5, i6, ytdVar);
            ydeVar.b(a);
            ytdVar.c = a;
            return i6;
        }
        throw b4e.a();
    }

    public static defpackage.pae n(defpackage.ide r24, defpackage.rbe r25, defpackage.y5e r26, defpackage.nhe r27, defpackage.oyd r28, defpackage.b9e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.n(ide, rbe, y5e, nhe, oyd, b9e):pae");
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
                Object l = yie.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((o8e) l).a = false;
                    yie.d(v, obj, l);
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
        ((b2e) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.ytd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.c(java.lang.Object, byte[], int, int, ytd):void");
    }

    @Override
    public final void d(b2e b2eVar, b2e b2eVar2) {
        b2e b2eVar3;
        long k;
        Unsafe unsafe;
        int i;
        b2eVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        } else {
                            enc encVar = yie.d;
                            encVar.m(b2eVar3, j, encVar.A(b2eVar2, j));
                            x(b2eVar3, i2);
                            break;
                        }
                    case 1:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        } else {
                            enc encVar2 = yie.d;
                            encVar2.n(b2eVar3, j, encVar2.z(j, b2eVar2));
                            x(b2eVar3, i2);
                            break;
                        }
                    case 2:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        k = yie.k(j, b2eVar2);
                        unsafe = yie.d.a;
                        unsafe.putLong(b2eVar3, j, k);
                        x(b2eVar3, i2);
                        break;
                    case 3:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        k = yie.k(j, b2eVar2);
                        unsafe = yie.d.a;
                        unsafe.putLong(b2eVar3, j, k);
                        x(b2eVar3, i2);
                        break;
                    case 4:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 5:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        k = yie.k(j, b2eVar2);
                        unsafe = yie.d.a;
                        unsafe.putLong(b2eVar3, j, k);
                        x(b2eVar3, i2);
                        break;
                    case 6:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 7:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        } else {
                            enc encVar3 = yie.d;
                            encVar3.o(b2eVar3, j, encVar3.y(j, b2eVar2));
                            x(b2eVar3, i2);
                            break;
                        }
                    case 8:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.d(j, b2eVar3, yie.l(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 9:
                        b2eVar3 = b2eVar;
                        p(b2eVar3, b2eVar2, i2);
                        break;
                    case 10:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.d(j, b2eVar3, yie.l(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 11:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 12:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 13:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 14:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        k = yie.k(j, b2eVar2);
                        unsafe = yie.d.a;
                        unsafe.putLong(b2eVar3, j, k);
                        x(b2eVar3, i2);
                        break;
                    case 15:
                        b2eVar3 = b2eVar;
                        if (!r(i2, b2eVar2)) {
                            break;
                        }
                        yie.c(j, b2eVar3, yie.j(j, b2eVar2));
                        x(b2eVar3, i2);
                        break;
                    case 16:
                        if (r(i2, b2eVar2)) {
                            k = yie.k(j, b2eVar2);
                            unsafe = yie.d.a;
                            b2eVar3 = b2eVar;
                            unsafe.putLong(b2eVar3, j, k);
                            x(b2eVar3, i2);
                            break;
                        }
                        b2eVar3 = b2eVar;
                        break;
                    case 17:
                        p(b2eVar, b2eVar2, i2);
                        b2eVar3 = b2eVar;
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
                        this.l.b(b2eVar, b2eVar2, j);
                        b2eVar3 = b2eVar;
                        break;
                    case 50:
                        Class cls = jee.a;
                        Object l = yie.l(j, b2eVar);
                        Object l2 = yie.l(j, b2eVar2);
                        this.n.getClass();
                        yie.d(j, b2eVar, b9e.a(l, l2));
                        b2eVar3 = b2eVar;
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
                        if (q(i3, i2, b2eVar2)) {
                            yie.d(j, b2eVar, yie.l(j, b2eVar2));
                            i = iArr[i2 + 2];
                            yie.c(i & 1048575, b2eVar, i3);
                        }
                        b2eVar3 = b2eVar;
                        break;
                    case 60:
                    case 68:
                        y(b2eVar, b2eVar2, i2);
                        b2eVar3 = b2eVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, b2eVar2)) {
                            yie.d(j, b2eVar, yie.l(j, b2eVar2));
                            i = iArr[i2 + 2];
                            yie.c(i & 1048575, b2eVar, i3);
                        }
                        b2eVar3 = b2eVar;
                        break;
                    default:
                        b2eVar3 = b2eVar;
                        break;
                }
                i2 += 4;
                b2eVar = b2eVar3;
            } else {
                b2e b2eVar4 = b2eVar;
                if (!this.g) {
                    jee.a(this.m, b2eVar4, b2eVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.b2e r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.e(b2e):int");
    }

    @Override
    public final boolean f(defpackage.b2e r11, defpackage.b2e r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.f(b2e, b2e):boolean");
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
                                    Object l = yie.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((o8e) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(yie.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) yie.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        yde s = s(w);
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
                    if (z2 && !s(w).g(yie.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, ytd ytdVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(ljf.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(ljf.f(i10, bArr)));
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
                e = ljf.e(bArr, i, ytdVar);
                valueOf3 = Long.valueOf(ytdVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = ljf.d(bArr, i, ytdVar);
                valueOf3 = Integer.valueOf(ytdVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(ljf.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(ljf.f(i10, bArr));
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
                e = ljf.e(bArr, i, ytdVar);
                if (ytdVar.b == 0) {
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
                e = ljf.d(bArr, i, ytdVar);
                i11 = ytdVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!pje.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, k2e.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, ytdVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = ytdVar.c;
                if (obj2 != null) {
                    valueOf3 = k2e.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = ljf.d(bArr, i, ytdVar);
                i11 = ytdVar.a;
                if (i11 == 0) {
                    valueOf3 = jwd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = jwd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = ljf.d(bArr, i, ytdVar);
                int i12 = ytdVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = ljf.d(bArr, i, ytdVar);
                int i13 = ytdVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = ljf.e(bArr, i, ytdVar);
                long j3 = ytdVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, ytdVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = ytdVar.c;
                    if (obj2 != null) {
                        obj3 = k2e.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.ytd r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, ytd):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.ytd r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.j(java.lang.Object, byte[], int, int, int, ytd):int");
    }

    public final void o(long j, Object obj, int i) {
        o8e o8eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((o8e) object).a) {
            o8e o8eVar2 = o8e.b;
            if (o8eVar2.isEmpty()) {
                o8eVar = new o8e();
            } else {
                ?? linkedHashMap = new LinkedHashMap(o8eVar2);
                linkedHashMap.a = true;
                o8eVar = linkedHashMap;
            }
            b9e.a(o8eVar, object);
            unsafe.putObject(obj, j, o8eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(b2e b2eVar, b2e b2eVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, b2eVar2)) {
            Object l = yie.l(v, b2eVar);
            Object l2 = yie.l(v, b2eVar2);
            if (l != null && l2 != null) {
                l2 = k2e.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            yie.d(v, b2eVar, l2);
            x(b2eVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (yie.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pae.r(int, java.lang.Object):boolean");
    }

    public final yde s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        yde ydeVar = (yde) objArr[i2];
        if (ydeVar != null) {
            return ydeVar;
        }
        yde a = wce.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final ate u(int i) {
        return (ate) this.b[((i / 4) << 1) + 1];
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

    public final void x(b2e b2eVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        yie.c(j, b2eVar, yie.j(j, b2eVar) | (1 << (i2 >>> 20)));
    }

    public final void y(b2e b2eVar, b2e b2eVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, b2eVar2)) {
            Object l = yie.l(j, b2eVar);
            Object l2 = yie.l(j, b2eVar2);
            if (l != null && l2 != null) {
                yie.d(j, b2eVar, k2e.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                yie.d(j, b2eVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            yie.c(i2 & 1048575, b2eVar, i3);
        }
    }

    public final boolean z(b2e b2eVar, b2e b2eVar2, int i) {
        if (r(i, b2eVar) == r(i, b2eVar2)) {
            return true;
        }
        return false;
    }
}
