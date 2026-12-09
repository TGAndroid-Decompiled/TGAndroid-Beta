package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class i5e implements r8e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final swd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final k6e k;
    public final p0e l;
    public final fce m;
    public final u3e n;

    static {
        Unsafe unsafe;
        Logger logger = qde.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public i5e(int[] iArr, Object[] objArr, int i, int i2, int i3, swd swdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, k6e k6eVar, p0e p0eVar, fce fceVar, gtd gtdVar, u3e u3eVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = k6eVar;
        this.l = p0eVar;
        this.m = fceVar;
        this.f = swdVar;
        this.n = u3eVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) qde.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) qde.l(j, obj)).longValue();
    }

    public static int k(r8e r8eVar, int i, byte[] bArr, int i2, int i3, jyd jydVar, rod rodVar) {
        int m = m(r8eVar, bArr, i2, i3, rodVar);
        while (true) {
            jydVar.add(rodVar.c);
            if (m >= i3) {
                break;
            }
            int d = hef.d(bArr, m, rodVar);
            if (i != rodVar.a) {
                break;
            }
            m = m(r8eVar, bArr, d, i3, rodVar);
        }
        return m;
    }

    public static int l(r8e r8eVar, byte[] bArr, int i, int i2, int i3, rod rodVar) {
        i5e i5eVar = (i5e) r8eVar;
        Object a = i5eVar.a();
        int j = i5eVar.j(a, bArr, i, i2, i3, rodVar);
        i5eVar.b(a);
        rodVar.c = a;
        return j;
    }

    public static int m(r8e r8eVar, byte[] bArr, int i, int i2, rod rodVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = hef.c(i4, bArr, i3, rodVar);
            i4 = rodVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = r8eVar.a();
            int i6 = i5 + i4;
            r8eVar.c(a, bArr, i5, i6, rodVar);
            r8eVar.b(a);
            rodVar.c = a;
            return i6;
        }
        throw syd.a();
    }

    public static defpackage.i5e n(defpackage.b8e r24, defpackage.k6e r25, defpackage.p0e r26, defpackage.fce r27, defpackage.gtd r28, defpackage.u3e r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.n(b8e, k6e, p0e, fce, gtd, u3e):i5e");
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
                Object l = qde.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((h3e) l).a = false;
                    qde.d(v, obj, l);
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
        ((swd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.rod r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.c(java.lang.Object, byte[], int, int, rod):void");
    }

    @Override
    public final void d(swd swdVar, swd swdVar2) {
        swd swdVar3;
        long k;
        Unsafe unsafe;
        int i;
        swdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        } else {
                            sic sicVar = qde.d;
                            sicVar.m(swdVar3, j, sicVar.A(swdVar2, j));
                            x(swdVar3, i2);
                            break;
                        }
                    case 1:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        } else {
                            sic sicVar2 = qde.d;
                            sicVar2.n(swdVar3, j, sicVar2.z(j, swdVar2));
                            x(swdVar3, i2);
                            break;
                        }
                    case 2:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        k = qde.k(j, swdVar2);
                        unsafe = qde.d.a;
                        unsafe.putLong(swdVar3, j, k);
                        x(swdVar3, i2);
                        break;
                    case 3:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        k = qde.k(j, swdVar2);
                        unsafe = qde.d.a;
                        unsafe.putLong(swdVar3, j, k);
                        x(swdVar3, i2);
                        break;
                    case 4:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 5:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        k = qde.k(j, swdVar2);
                        unsafe = qde.d.a;
                        unsafe.putLong(swdVar3, j, k);
                        x(swdVar3, i2);
                        break;
                    case 6:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 7:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        } else {
                            sic sicVar3 = qde.d;
                            sicVar3.o(swdVar3, j, sicVar3.y(j, swdVar2));
                            x(swdVar3, i2);
                            break;
                        }
                    case 8:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.d(j, swdVar3, qde.l(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 9:
                        swdVar3 = swdVar;
                        p(swdVar3, swdVar2, i2);
                        break;
                    case 10:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.d(j, swdVar3, qde.l(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 11:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 12:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 13:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 14:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        k = qde.k(j, swdVar2);
                        unsafe = qde.d.a;
                        unsafe.putLong(swdVar3, j, k);
                        x(swdVar3, i2);
                        break;
                    case 15:
                        swdVar3 = swdVar;
                        if (!r(i2, swdVar2)) {
                            break;
                        }
                        qde.c(j, swdVar3, qde.j(j, swdVar2));
                        x(swdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, swdVar2)) {
                            k = qde.k(j, swdVar2);
                            unsafe = qde.d.a;
                            swdVar3 = swdVar;
                            unsafe.putLong(swdVar3, j, k);
                            x(swdVar3, i2);
                            break;
                        }
                        swdVar3 = swdVar;
                        break;
                    case 17:
                        p(swdVar, swdVar2, i2);
                        swdVar3 = swdVar;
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
                        this.l.b(swdVar, swdVar2, j);
                        swdVar3 = swdVar;
                        break;
                    case 50:
                        Class cls = c9e.a;
                        Object l = qde.l(j, swdVar);
                        Object l2 = qde.l(j, swdVar2);
                        this.n.getClass();
                        qde.d(j, swdVar, u3e.a(l, l2));
                        swdVar3 = swdVar;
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
                        if (q(i3, i2, swdVar2)) {
                            qde.d(j, swdVar, qde.l(j, swdVar2));
                            i = iArr[i2 + 2];
                            qde.c(i & 1048575, swdVar, i3);
                        }
                        swdVar3 = swdVar;
                        break;
                    case 60:
                    case 68:
                        y(swdVar, swdVar2, i2);
                        swdVar3 = swdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, swdVar2)) {
                            qde.d(j, swdVar, qde.l(j, swdVar2));
                            i = iArr[i2 + 2];
                            qde.c(i & 1048575, swdVar, i3);
                        }
                        swdVar3 = swdVar;
                        break;
                    default:
                        swdVar3 = swdVar;
                        break;
                }
                i2 += 4;
                swdVar = swdVar3;
            } else {
                swd swdVar4 = swdVar;
                if (!this.g) {
                    c9e.a(this.m, swdVar4, swdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.swd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.e(swd):int");
    }

    @Override
    public final boolean f(defpackage.swd r11, defpackage.swd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.f(swd, swd):boolean");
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
                                    Object l = qde.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((h3e) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(qde.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) qde.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        r8e s = s(w);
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
                    if (z2 && !s(w).g(qde.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, rod rodVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(hef.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(hef.f(i10, bArr)));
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
                e = hef.e(bArr, i, rodVar);
                valueOf3 = Long.valueOf(rodVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                valueOf3 = Integer.valueOf(rodVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(hef.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(hef.f(i10, bArr));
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
                e = hef.e(bArr, i, rodVar);
                if (rodVar.b == 0) {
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
                e = hef.d(bArr, i, rodVar);
                i11 = rodVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!hee.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, bxd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, rodVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = rodVar.c;
                if (obj2 != null) {
                    valueOf3 = bxd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                i11 = rodVar.a;
                if (i11 == 0) {
                    valueOf3 = brd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = brd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = hef.d(bArr, i, rodVar);
                int i12 = rodVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = hef.d(bArr, i, rodVar);
                int i13 = rodVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = hef.e(bArr, i, rodVar);
                long j3 = rodVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, rodVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = rodVar.c;
                    if (obj2 != null) {
                        obj3 = bxd.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.rod r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, rod):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.rod r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.j(java.lang.Object, byte[], int, int, int, rod):int");
    }

    public final void o(long j, Object obj, int i) {
        h3e h3eVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((h3e) object).a) {
            h3e h3eVar2 = h3e.b;
            if (h3eVar2.isEmpty()) {
                h3eVar = new h3e();
            } else {
                ?? linkedHashMap = new LinkedHashMap(h3eVar2);
                linkedHashMap.a = true;
                h3eVar = linkedHashMap;
            }
            u3e.a(h3eVar, object);
            unsafe.putObject(obj, j, h3eVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(swd swdVar, swd swdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, swdVar2)) {
            Object l = qde.l(v, swdVar);
            Object l2 = qde.l(v, swdVar2);
            if (l != null && l2 != null) {
                l2 = bxd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            qde.d(v, swdVar, l2);
            x(swdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (qde.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5e.r(int, java.lang.Object):boolean");
    }

    public final r8e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        r8e r8eVar = (r8e) objArr[i2];
        if (r8eVar != null) {
            return r8eVar;
        }
        r8e a = p7e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final tne u(int i) {
        return (tne) this.b[((i / 4) << 1) + 1];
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

    public final void x(swd swdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        qde.c(j, swdVar, qde.j(j, swdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(swd swdVar, swd swdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, swdVar2)) {
            Object l = qde.l(j, swdVar);
            Object l2 = qde.l(j, swdVar2);
            if (l != null && l2 != null) {
                qde.d(j, swdVar, bxd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                qde.d(j, swdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            qde.c(i2 & 1048575, swdVar, i3);
        }
    }

    public final boolean z(swd swdVar, swd swdVar2, int i) {
        if (r(i, swdVar) == r(i, swdVar2)) {
            return true;
        }
        return false;
    }
}
