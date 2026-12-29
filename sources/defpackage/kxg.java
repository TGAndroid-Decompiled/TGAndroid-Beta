package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class kxg implements t0h {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final vog f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final nyg k;
    public final ssg l;
    public final h4h m;
    public final wvg n;

    static {
        Unsafe unsafe;
        Logger logger = s5h.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public kxg(int[] iArr, Object[] objArr, int i, int i2, int i3, vog vogVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, nyg nygVar, ssg ssgVar, h4h h4hVar, jlg jlgVar, wvg wvgVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = nygVar;
        this.l = ssgVar;
        this.m = h4hVar;
        this.f = vogVar;
        this.n = wvgVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) s5h.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) s5h.l(j, obj)).longValue();
    }

    public static int k(t0h t0hVar, int i, byte[] bArr, int i2, int i3, mqg mqgVar, vgg vggVar) {
        int m = m(t0hVar, bArr, i2, i3, vggVar);
        while (true) {
            mqgVar.add(vggVar.c);
            if (m >= i3) {
                break;
            }
            int d = j7i.d(bArr, m, vggVar);
            if (i != vggVar.a) {
                break;
            }
            m = m(t0hVar, bArr, d, i3, vggVar);
        }
        return m;
    }

    public static int l(t0h t0hVar, byte[] bArr, int i, int i2, int i3, vgg vggVar) {
        kxg kxgVar = (kxg) t0hVar;
        Object a = kxgVar.a();
        int j = kxgVar.j(a, bArr, i, i2, i3, vggVar);
        kxgVar.b(a);
        vggVar.c = a;
        return j;
    }

    public static int m(t0h t0hVar, byte[] bArr, int i, int i2, vgg vggVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = j7i.c(i4, bArr, i3, vggVar);
            i4 = vggVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = t0hVar.a();
            int i6 = i5 + i4;
            t0hVar.c(a, bArr, i5, i6, vggVar);
            t0hVar.b(a);
            vggVar.c = a;
            return i6;
        }
        throw vqg.a();
    }

    public static defpackage.kxg n(defpackage.d0h r24, defpackage.nyg r25, defpackage.ssg r26, defpackage.h4h r27, defpackage.jlg r28, defpackage.wvg r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.n(d0h, nyg, ssg, h4h, jlg, wvg):kxg");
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
                Object l = s5h.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((jvg) l).a = false;
                    s5h.d(v, obj, l);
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
        ((vog) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.vgg r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.c(java.lang.Object, byte[], int, int, vgg):void");
    }

    @Override
    public final void d(vog vogVar, vog vogVar2) {
        vog vogVar3;
        long k;
        Unsafe unsafe;
        int i;
        vogVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        } else {
                            z8f z8fVar = s5h.d;
                            z8fVar.m(vogVar3, j, z8fVar.A(vogVar2, j));
                            x(vogVar3, i2);
                            break;
                        }
                    case 1:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        } else {
                            z8f z8fVar2 = s5h.d;
                            z8fVar2.n(vogVar3, j, z8fVar2.z(j, vogVar2));
                            x(vogVar3, i2);
                            break;
                        }
                    case 2:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        k = s5h.k(j, vogVar2);
                        unsafe = s5h.d.a;
                        unsafe.putLong(vogVar3, j, k);
                        x(vogVar3, i2);
                        break;
                    case 3:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        k = s5h.k(j, vogVar2);
                        unsafe = s5h.d.a;
                        unsafe.putLong(vogVar3, j, k);
                        x(vogVar3, i2);
                        break;
                    case 4:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 5:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        k = s5h.k(j, vogVar2);
                        unsafe = s5h.d.a;
                        unsafe.putLong(vogVar3, j, k);
                        x(vogVar3, i2);
                        break;
                    case 6:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 7:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        } else {
                            z8f z8fVar3 = s5h.d;
                            z8fVar3.o(vogVar3, j, z8fVar3.y(j, vogVar2));
                            x(vogVar3, i2);
                            break;
                        }
                    case 8:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.d(j, vogVar3, s5h.l(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 9:
                        vogVar3 = vogVar;
                        p(vogVar3, vogVar2, i2);
                        break;
                    case 10:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.d(j, vogVar3, s5h.l(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 11:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 12:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 13:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 14:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        k = s5h.k(j, vogVar2);
                        unsafe = s5h.d.a;
                        unsafe.putLong(vogVar3, j, k);
                        x(vogVar3, i2);
                        break;
                    case 15:
                        vogVar3 = vogVar;
                        if (!r(i2, vogVar2)) {
                            break;
                        }
                        s5h.c(j, vogVar3, s5h.j(j, vogVar2));
                        x(vogVar3, i2);
                        break;
                    case 16:
                        if (r(i2, vogVar2)) {
                            k = s5h.k(j, vogVar2);
                            unsafe = s5h.d.a;
                            vogVar3 = vogVar;
                            unsafe.putLong(vogVar3, j, k);
                            x(vogVar3, i2);
                            break;
                        }
                        vogVar3 = vogVar;
                        break;
                    case 17:
                        p(vogVar, vogVar2, i2);
                        vogVar3 = vogVar;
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
                        this.l.b(vogVar, vogVar2, j);
                        vogVar3 = vogVar;
                        break;
                    case 50:
                        Class cls = e1h.a;
                        Object l = s5h.l(j, vogVar);
                        Object l2 = s5h.l(j, vogVar2);
                        this.n.getClass();
                        s5h.d(j, vogVar, wvg.a(l, l2));
                        vogVar3 = vogVar;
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
                        if (q(i3, i2, vogVar2)) {
                            s5h.d(j, vogVar, s5h.l(j, vogVar2));
                            i = iArr[i2 + 2];
                            s5h.c(i & 1048575, vogVar, i3);
                        }
                        vogVar3 = vogVar;
                        break;
                    case 60:
                    case 68:
                        y(vogVar, vogVar2, i2);
                        vogVar3 = vogVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, vogVar2)) {
                            s5h.d(j, vogVar, s5h.l(j, vogVar2));
                            i = iArr[i2 + 2];
                            s5h.c(i & 1048575, vogVar, i3);
                        }
                        vogVar3 = vogVar;
                        break;
                    default:
                        vogVar3 = vogVar;
                        break;
                }
                i2 += 4;
                vogVar = vogVar3;
            } else {
                vog vogVar4 = vogVar;
                if (!this.g) {
                    e1h.a(this.m, vogVar4, vogVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.vog r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.e(vog):int");
    }

    @Override
    public final boolean f(defpackage.vog r11, defpackage.vog r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.f(vog, vog):boolean");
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
                                    Object l = s5h.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((jvg) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(s5h.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) s5h.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        t0h s = s(w);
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
                    if (z2 && !s(w).g(s5h.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, vgg vggVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(j7i.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(j7i.f(i10, bArr)));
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
                e = j7i.e(bArr, i, vggVar);
                valueOf3 = Long.valueOf(vggVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = j7i.d(bArr, i, vggVar);
                valueOf3 = Integer.valueOf(vggVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(j7i.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(j7i.f(i10, bArr));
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
                e = j7i.e(bArr, i, vggVar);
                if (vggVar.b == 0) {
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
                e = j7i.d(bArr, i, vggVar);
                i11 = vggVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!j6h.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, epg.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, vggVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = vggVar.c;
                if (obj2 != null) {
                    valueOf3 = epg.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = j7i.d(bArr, i, vggVar);
                i11 = vggVar.a;
                if (i11 == 0) {
                    valueOf3 = cjg.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = cjg.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = j7i.d(bArr, i, vggVar);
                int i12 = vggVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = j7i.d(bArr, i, vggVar);
                int i13 = vggVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = j7i.e(bArr, i, vggVar);
                long j3 = vggVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, vggVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = vggVar.c;
                    if (obj2 != null) {
                        obj3 = epg.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.vgg r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, vgg):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.vgg r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.j(java.lang.Object, byte[], int, int, int, vgg):int");
    }

    public final void o(long j, Object obj, int i) {
        jvg jvgVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((jvg) object).a) {
            jvg jvgVar2 = jvg.b;
            if (jvgVar2.isEmpty()) {
                jvgVar = new jvg();
            } else {
                ?? linkedHashMap = new LinkedHashMap(jvgVar2);
                linkedHashMap.a = true;
                jvgVar = linkedHashMap;
            }
            wvg.a(jvgVar, object);
            unsafe.putObject(obj, j, jvgVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(vog vogVar, vog vogVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, vogVar2)) {
            Object l = s5h.l(v, vogVar);
            Object l2 = s5h.l(v, vogVar2);
            if (l != null && l2 != null) {
                l2 = epg.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            s5h.d(v, vogVar, l2);
            x(vogVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (s5h.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxg.r(int, java.lang.Object):boolean");
    }

    public final t0h s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        t0h t0hVar = (t0h) objArr[i2];
        if (t0hVar != null) {
            return t0hVar;
        }
        t0h a = rzg.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final tfh u(int i) {
        return (tfh) this.b[((i / 4) << 1) + 1];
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

    public final void x(vog vogVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        s5h.c(j, vogVar, s5h.j(j, vogVar) | (1 << (i2 >>> 20)));
    }

    public final void y(vog vogVar, vog vogVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, vogVar2)) {
            Object l = s5h.l(j, vogVar);
            Object l2 = s5h.l(j, vogVar2);
            if (l != null && l2 != null) {
                s5h.d(j, vogVar, epg.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                s5h.d(j, vogVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            s5h.c(i2 & 1048575, vogVar, i3);
        }
    }

    public final boolean z(vog vogVar, vog vogVar2, int i) {
        if (r(i, vogVar) == r(i, vogVar2)) {
            return true;
        }
        return false;
    }
}
