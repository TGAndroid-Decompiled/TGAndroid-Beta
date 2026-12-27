package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class i3g implements r6g {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final uuf f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final l4g k;
    public final ryf l;
    public final fag m;
    public final u1g n;

    static {
        Unsafe unsafe;
        Logger logger = qbg.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public i3g(int[] iArr, Object[] objArr, int i, int i2, int i3, uuf uufVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, l4g l4gVar, ryf ryfVar, fag fagVar, hrf hrfVar, u1g u1gVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = l4gVar;
        this.l = ryfVar;
        this.m = fagVar;
        this.f = uufVar;
        this.n = u1gVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) qbg.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) qbg.l(j, obj)).longValue();
    }

    public static int k(r6g r6gVar, int i, byte[] bArr, int i2, int i3, lwf lwfVar, tmf tmfVar) {
        int m = m(r6gVar, bArr, i2, i3, tmfVar);
        while (true) {
            lwfVar.add(tmfVar.c);
            if (m >= i3) {
                break;
            }
            int d = ych.d(bArr, m, tmfVar);
            if (i != tmfVar.a) {
                break;
            }
            m = m(r6gVar, bArr, d, i3, tmfVar);
        }
        return m;
    }

    public static int l(r6g r6gVar, byte[] bArr, int i, int i2, int i3, tmf tmfVar) {
        i3g i3gVar = (i3g) r6gVar;
        Object a = i3gVar.a();
        int j = i3gVar.j(a, bArr, i, i2, i3, tmfVar);
        i3gVar.b(a);
        tmfVar.c = a;
        return j;
    }

    public static int m(r6g r6gVar, byte[] bArr, int i, int i2, tmf tmfVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = ych.c(i4, bArr, i3, tmfVar);
            i4 = tmfVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = r6gVar.a();
            int i6 = i5 + i4;
            r6gVar.c(a, bArr, i5, i6, tmfVar);
            r6gVar.b(a);
            tmfVar.c = a;
            return i6;
        }
        throw uwf.a();
    }

    public static defpackage.i3g n(defpackage.c6g r24, defpackage.l4g r25, defpackage.ryf r26, defpackage.fag r27, defpackage.hrf r28, defpackage.u1g r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.n(c6g, l4g, ryf, fag, hrf, u1g):i3g");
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
                Object l = qbg.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((h1g) l).a = false;
                    qbg.d(v, obj, l);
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
        ((uuf) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.tmf r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.c(java.lang.Object, byte[], int, int, tmf):void");
    }

    @Override
    public final void d(uuf uufVar, uuf uufVar2) {
        uuf uufVar3;
        long k;
        Unsafe unsafe;
        int i;
        uufVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        } else {
                            qee qeeVar = qbg.d;
                            qeeVar.m(uufVar3, j, qeeVar.A(uufVar2, j));
                            x(uufVar3, i2);
                            break;
                        }
                    case 1:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        } else {
                            qee qeeVar2 = qbg.d;
                            qeeVar2.n(uufVar3, j, qeeVar2.z(j, uufVar2));
                            x(uufVar3, i2);
                            break;
                        }
                    case 2:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        k = qbg.k(j, uufVar2);
                        unsafe = qbg.d.a;
                        unsafe.putLong(uufVar3, j, k);
                        x(uufVar3, i2);
                        break;
                    case 3:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        k = qbg.k(j, uufVar2);
                        unsafe = qbg.d.a;
                        unsafe.putLong(uufVar3, j, k);
                        x(uufVar3, i2);
                        break;
                    case 4:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 5:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        k = qbg.k(j, uufVar2);
                        unsafe = qbg.d.a;
                        unsafe.putLong(uufVar3, j, k);
                        x(uufVar3, i2);
                        break;
                    case 6:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 7:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        } else {
                            qee qeeVar3 = qbg.d;
                            qeeVar3.o(uufVar3, j, qeeVar3.y(j, uufVar2));
                            x(uufVar3, i2);
                            break;
                        }
                    case 8:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.d(j, uufVar3, qbg.l(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 9:
                        uufVar3 = uufVar;
                        p(uufVar3, uufVar2, i2);
                        break;
                    case 10:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.d(j, uufVar3, qbg.l(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 11:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 12:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 13:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 14:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        k = qbg.k(j, uufVar2);
                        unsafe = qbg.d.a;
                        unsafe.putLong(uufVar3, j, k);
                        x(uufVar3, i2);
                        break;
                    case 15:
                        uufVar3 = uufVar;
                        if (!r(i2, uufVar2)) {
                            break;
                        }
                        qbg.c(j, uufVar3, qbg.j(j, uufVar2));
                        x(uufVar3, i2);
                        break;
                    case 16:
                        if (r(i2, uufVar2)) {
                            k = qbg.k(j, uufVar2);
                            unsafe = qbg.d.a;
                            uufVar3 = uufVar;
                            unsafe.putLong(uufVar3, j, k);
                            x(uufVar3, i2);
                            break;
                        }
                        uufVar3 = uufVar;
                        break;
                    case 17:
                        p(uufVar, uufVar2, i2);
                        uufVar3 = uufVar;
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
                        this.l.b(uufVar, uufVar2, j);
                        uufVar3 = uufVar;
                        break;
                    case 50:
                        Class cls = c7g.a;
                        Object l = qbg.l(j, uufVar);
                        Object l2 = qbg.l(j, uufVar2);
                        this.n.getClass();
                        qbg.d(j, uufVar, u1g.a(l, l2));
                        uufVar3 = uufVar;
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
                        if (q(i3, i2, uufVar2)) {
                            qbg.d(j, uufVar, qbg.l(j, uufVar2));
                            i = iArr[i2 + 2];
                            qbg.c(i & 1048575, uufVar, i3);
                        }
                        uufVar3 = uufVar;
                        break;
                    case 60:
                    case 68:
                        y(uufVar, uufVar2, i2);
                        uufVar3 = uufVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, uufVar2)) {
                            qbg.d(j, uufVar, qbg.l(j, uufVar2));
                            i = iArr[i2 + 2];
                            qbg.c(i & 1048575, uufVar, i3);
                        }
                        uufVar3 = uufVar;
                        break;
                    default:
                        uufVar3 = uufVar;
                        break;
                }
                i2 += 4;
                uufVar = uufVar3;
            } else {
                uuf uufVar4 = uufVar;
                if (!this.g) {
                    c7g.a(this.m, uufVar4, uufVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.uuf r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.e(uuf):int");
    }

    @Override
    public final boolean f(defpackage.uuf r11, defpackage.uuf r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.f(uuf, uuf):boolean");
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
                                    Object l = qbg.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((h1g) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(qbg.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) qbg.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        r6g s = s(w);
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
                    if (z2 && !s(w).g(qbg.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, tmf tmfVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(ych.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(ych.f(i10, bArr)));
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
                e = ych.e(bArr, i, tmfVar);
                valueOf3 = Long.valueOf(tmfVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = ych.d(bArr, i, tmfVar);
                valueOf3 = Integer.valueOf(tmfVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(ych.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(ych.f(i10, bArr));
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
                e = ych.e(bArr, i, tmfVar);
                if (tmfVar.b == 0) {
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
                e = ych.d(bArr, i, tmfVar);
                i11 = tmfVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!hcg.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, dvf.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, tmfVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = tmfVar.c;
                if (obj2 != null) {
                    valueOf3 = dvf.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = ych.d(bArr, i, tmfVar);
                i11 = tmfVar.a;
                if (i11 == 0) {
                    valueOf3 = cpf.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = cpf.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = ych.d(bArr, i, tmfVar);
                int i12 = tmfVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = ych.d(bArr, i, tmfVar);
                int i13 = tmfVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = ych.e(bArr, i, tmfVar);
                long j3 = tmfVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, tmfVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = tmfVar.c;
                    if (obj2 != null) {
                        obj3 = dvf.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.tmf r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, tmf):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.tmf r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.j(java.lang.Object, byte[], int, int, int, tmf):int");
    }

    public final void o(long j, Object obj, int i) {
        h1g h1gVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((h1g) object).a) {
            h1g h1gVar2 = h1g.b;
            if (h1gVar2.isEmpty()) {
                h1gVar = new h1g();
            } else {
                ?? linkedHashMap = new LinkedHashMap(h1gVar2);
                linkedHashMap.a = true;
                h1gVar = linkedHashMap;
            }
            u1g.a(h1gVar, object);
            unsafe.putObject(obj, j, h1gVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(uuf uufVar, uuf uufVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, uufVar2)) {
            Object l = qbg.l(v, uufVar);
            Object l2 = qbg.l(v, uufVar2);
            if (l != null && l2 != null) {
                l2 = dvf.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            qbg.d(v, uufVar, l2);
            x(uufVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (qbg.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3g.r(int, java.lang.Object):boolean");
    }

    public final r6g s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        r6g r6gVar = (r6g) objArr[i2];
        if (r6gVar != null) {
            return r6gVar;
        }
        r6g a = q5g.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final slg u(int i) {
        return (slg) this.b[((i / 4) << 1) + 1];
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

    public final void x(uuf uufVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        qbg.c(j, uufVar, qbg.j(j, uufVar) | (1 << (i2 >>> 20)));
    }

    public final void y(uuf uufVar, uuf uufVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, uufVar2)) {
            Object l = qbg.l(j, uufVar);
            Object l2 = qbg.l(j, uufVar2);
            if (l != null && l2 != null) {
                qbg.d(j, uufVar, dvf.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                qbg.d(j, uufVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            qbg.c(i2 & 1048575, uufVar, i3);
        }
    }

    public final boolean z(uuf uufVar, uuf uufVar2, int i) {
        if (r(i, uufVar) == r(i, uufVar2)) {
            return true;
        }
        return false;
    }
}
