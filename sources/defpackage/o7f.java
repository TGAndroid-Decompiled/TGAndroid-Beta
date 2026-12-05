package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class o7f implements u9f {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final nqe e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final q8f j;
    public final x3f k;
    public final jcf l;
    public final g6f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public o7f(int[] iArr, Object[] objArr, int i, int i2, nqe nqeVar, boolean z, int[] iArr2, int i3, int i4, q8f q8fVar, x3f x3fVar, jcf jcfVar, uxe uxeVar, g6f g6fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = q8fVar;
        this.k = x3fVar;
        this.l = jcfVar;
        this.e = nqeVar;
        this.m = g6fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) gdf.l(obj, j)).longValue();
    }

    public static ncf B(Object obj) {
        l0f l0fVar = (l0f) obj;
        ncf ncfVar = l0fVar.zzb;
        if (ncfVar == ncf.f) {
            ncf b = ncf.b();
            l0fVar.zzb = b;
            return b;
        }
        return ncfVar;
    }

    public static Field k(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            ol4.i(a10.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.o7f l(defpackage.p9f r33, defpackage.q8f r34, defpackage.x3f r35, defpackage.jcf r36, defpackage.uxe r37, defpackage.g6f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.l(p9f, q8f, x3f, jcf, uxe, g6f):o7f");
    }

    public static void n(int i, Object obj, hpe hpeVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            jwe jweVar = (jwe) hpeVar.a;
            jweVar.c(i, 2);
            byte[] bArr = jweVar.b;
            int i2 = jweVar.d;
            try {
                int t = jwe.t(str.length() * 3);
                int t2 = jwe.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    jweVar.d = i3;
                    int b = odf.a.b(str, bArr, i3, jweVar.e());
                    jweVar.d = i2;
                    jweVar.g((b - i2) - t2);
                    jweVar.d = b;
                    return;
                }
                jweVar.g(odf.a(str));
                jweVar.d = odf.a.b(str, bArr, jweVar.d, jweVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new kwe(e);
            } catch (wdf e2) {
                jweVar.d = i2;
                jwe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(e1f.a);
                try {
                    jweVar.g(bytes.length);
                    jweVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e3) {
                    throw new kwe(e3);
                } catch (kwe e4) {
                    throw e4;
                }
            }
        }
        hpeVar.f(i, (pve) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) gdf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.a(java.lang.Object):boolean");
    }

    @Override
    public final void b(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.h;
        while (true) {
            iArr = this.g;
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long y = y(iArr[i2]) & 1048575;
            Object l = gdf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((y5f) l).a = false;
                gdf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((l0f) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, hpe hpeVar) {
        int i;
        int i2;
        int i3;
        int i4;
        hpeVar.getClass();
        jwe jweVar = (jwe) hpeVar.a;
        boolean z = this.f;
        jcf jcfVar = this.l;
        g6f g6fVar = this.m;
        int[] iArr = this.a;
        int i5 = 1;
        int i6 = 1048575;
        if (z) {
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7 += 3) {
                int y = y(i7);
                int i8 = iArr[i7];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (r(i7, obj)) {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(gdf.c.t(y & 1048575, obj));
                            jweVar.c(i8, 1);
                            jweVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(gdf.c.r(y & 1048575, obj));
                            jweVar.c(i8, 5);
                            jweVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = gdf.g(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = gdf.g(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = gdf.g(y & 1048575, obj);
                            jweVar.c(i8, 1);
                            jweVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 5);
                            jweVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = gdf.c.q(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, gdf.l(obj, y & 1048575), hpeVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            hpeVar.d(i8, gdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            hpeVar.f(i8, (pve) gdf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 5);
                            jweVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = gdf.g(y & 1048575, obj);
                            jweVar.c(i8, 1);
                            jweVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = gdf.b(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = gdf.g(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            hpeVar.g(i8, gdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        caf.g(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 19:
                        caf.n(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 20:
                        caf.q(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 21:
                        caf.s(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 22:
                        caf.B(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 23:
                        caf.w(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 24:
                        caf.G(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 25:
                        caf.J(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 26:
                        caf.e(i8, (List) gdf.l(obj, y & 1048575), hpeVar);
                        break;
                    case 27:
                        caf.f(i8, (List) gdf.l(obj, y & 1048575), hpeVar, m(i7));
                        break;
                    case 28:
                        caf.l(i8, (List) gdf.l(obj, y & 1048575), hpeVar);
                        break;
                    case 29:
                        caf.E(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 30:
                        caf.I(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 31:
                        caf.H(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 32:
                        caf.y(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 33:
                        caf.F(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 34:
                        caf.u(i8, (List) gdf.l(obj, y & 1048575), hpeVar, false);
                        break;
                    case 35:
                        caf.g(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 36:
                        caf.n(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 37:
                        caf.q(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 38:
                        caf.s(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 39:
                        caf.B(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 40:
                        caf.w(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 41:
                        caf.G(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 42:
                        caf.J(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 43:
                        caf.E(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 44:
                        caf.I(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 45:
                        caf.H(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 46:
                        caf.y(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 47:
                        caf.F(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 48:
                        caf.u(i8, (List) gdf.l(obj, y & 1048575), hpeVar, true);
                        break;
                    case 49:
                        caf.m(i8, (List) gdf.l(obj, y & 1048575), hpeVar, m(i7));
                        break;
                    case 50:
                        if (gdf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            g6fVar.getClass();
                            if (t != null) {
                                ucc.d();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) gdf.l(obj, y & 1048575)).doubleValue());
                            jweVar.c(i8, 1);
                            jweVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) gdf.l(obj, y & 1048575)).floatValue());
                            jweVar.c(i8, 5);
                            jweVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            jweVar.c(i8, 1);
                            jweVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            jweVar.c(i8, 5);
                            jweVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) gdf.l(obj, y & 1048575)).booleanValue();
                            jweVar.c(i8, 0);
                            jweVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, gdf.l(obj, y & 1048575), hpeVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            hpeVar.d(i8, gdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            hpeVar.f(i8, (pve) gdf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            jweVar.c(i8, 5);
                            jweVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            jweVar.c(i8, 1);
                            jweVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            jweVar.c(i8, 0);
                            jweVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            hpeVar.g(i8, gdf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            jcfVar.getClass();
            ((l0f) obj).zzb.c(hpeVar);
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int y2 = y(i9);
            int i12 = iArr[i9];
            int i13 = i6;
            int i14 = (y2 & 267386880) >>> 20;
            int i15 = i5;
            Unsafe unsafe = o;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                i = length2;
                int i17 = i16 & i13;
                if (i17 != i11) {
                    i10 = unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i2 = i15 << (i16 >>> 20);
            } else {
                i = length2;
                i2 = 0;
            }
            int i18 = i2;
            jcf jcfVar2 = jcfVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(gdf.c.t(j, obj));
                        i3 = 1;
                        jweVar.c(i12, 1);
                        jweVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(gdf.c.r(j, obj));
                        jweVar.c(i12, 5);
                        jweVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        jweVar.c(i12, 1);
                        jweVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 5);
                        jweVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = gdf.c.q(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), hpeVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        hpeVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        hpeVar.f(i12, (pve) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 5);
                        jweVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        jweVar.c(i12, 1);
                        jweVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        jweVar.c(i12, 0);
                        jweVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        hpeVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    caf.g(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 19:
                    caf.n(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 20:
                    caf.q(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 21:
                    caf.s(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 22:
                    caf.B(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 23:
                    caf.w(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 24:
                    caf.G(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 25:
                    caf.J(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 26:
                    caf.e(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar);
                    i3 = 1;
                    break;
                case 27:
                    caf.f(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    caf.l(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar);
                    i3 = 1;
                    break;
                case 29:
                    caf.E(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 30:
                    caf.I(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 31:
                    caf.H(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 32:
                    caf.y(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 33:
                    caf.F(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 34:
                    caf.u(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    caf.g(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    caf.n(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    caf.q(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    caf.s(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    caf.B(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    caf.w(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    caf.G(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    caf.J(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    caf.E(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    caf.I(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    caf.H(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    caf.y(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    caf.F(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    caf.u(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, true);
                    i3 = i4;
                    break;
                case 49:
                    caf.m(iArr[i9], (List) unsafe.getObject(obj, j), hpeVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        g6fVar.getClass();
                        if (t2 != null) {
                            ucc.d();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) gdf.l(obj, j)).doubleValue());
                        jweVar.c(i12, 1);
                        jweVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) gdf.l(obj, j)).floatValue());
                        jweVar.c(i12, 5);
                        jweVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        jweVar.c(i12, 1);
                        jweVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        jweVar.c(i12, 5);
                        jweVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) gdf.l(obj, j)).booleanValue();
                        jweVar.c(i12, 0);
                        jweVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), hpeVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        hpeVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        hpeVar.f(i12, (pve) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        jweVar.c(i12, 5);
                        jweVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        jweVar.c(i12, i15);
                        jweVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        jweVar.c(i12, 0);
                        jweVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        hpeVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            jcfVar = jcfVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        jcfVar.getClass();
        ((l0f) obj).zzb.c(hpeVar);
    }

    @Override
    public final void d(Object obj, byte[] bArr, int i, int i2, tnd tndVar) {
        int i3;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj3;
        int i10;
        int i11;
        boolean z;
        Object obj4;
        int i12;
        int i13;
        int i14;
        int i15;
        o7f o7fVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        tnd tndVar2 = tndVar;
        if (o7fVar.f) {
            int i17 = i;
            int i18 = -1;
            int i19 = 0;
            int i20 = 1048575;
            int i21 = 0;
            while (true) {
                Unsafe unsafe = o;
                if (i17 < i16) {
                    int i22 = i17 + 1;
                    int i23 = bArr2[i17];
                    if (i23 < 0) {
                        i22 = mff.d(i23, bArr2, i22, tndVar2);
                        i23 = tndVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = o7fVar.d;
                    int i28 = o7fVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = o7fVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = o7fVar.s(i25, 0);
                    } else {
                        i3 = 0;
                        i4 = -1;
                    }
                    int i30 = i4;
                    if (i30 == -1) {
                        i5 = i23;
                        obj2 = obj5;
                        i6 = i21;
                        i7 = i24;
                        i8 = i3;
                    } else {
                        int[] iArr = o7fVar.a;
                        int i31 = iArr[i30 + 1];
                        int i32 = (i31 & 267386880) >>> 20;
                        int i33 = i23;
                        long j = i31 & 1048575;
                        if (i32 <= 17) {
                            int i34 = iArr[i30 + 2];
                            int i35 = 1 << (i34 >>> 20);
                            int i36 = i34 & 1048575;
                            if (i36 != i20) {
                                int i37 = 1048575;
                                i9 = 1;
                                if (i20 != 1048575) {
                                    unsafe.putInt(obj5, i20, i21);
                                    i37 = 1048575;
                                }
                                if (i36 != i37) {
                                    i21 = unsafe.getInt(obj5, i36);
                                }
                                i20 = i36;
                            } else {
                                i9 = 1;
                            }
                            switch (i32) {
                                case 0:
                                    i10 = i25;
                                    if (i26 != i9) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        gdf.c.m(obj5, j, Double.longBitsToDouble(mff.j(i24, bArr2)));
                                        i21 |= i35;
                                        obj5 = obj5;
                                        i17 = i24 + 8;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 1:
                                    i10 = i25;
                                    if (i26 != 5) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        gdf.c.n(obj5, j, Float.intBitsToFloat(mff.a(i24, bArr2)));
                                        i17 = i24 + 4;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 2:
                                case 3:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i11 = mff.i(bArr2, i24, tndVar2);
                                        unsafe.putLong(obj5, j, tndVar2.b);
                                        i21 |= i35;
                                        i17 = i11;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 4:
                                case 11:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        int h = mff.h(bArr2, i24, tndVar2);
                                        unsafe.putInt(obj5, j, tndVar2.a);
                                        i21 |= i35;
                                        i17 = h;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 5:
                                case 14:
                                    i10 = i25;
                                    if (i26 != i9) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        unsafe.putLong(obj5, j, mff.j(i24, bArr2));
                                        i17 = i24 + 8;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i10 = i25;
                                    if (i26 != 5) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        unsafe.putInt(obj5, j, mff.a(i24, bArr2));
                                        i17 = i24 + 4;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 7:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = mff.i(bArr2, i24, tndVar2);
                                        if (tndVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        gdf.c.o(obj5, j, z);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 8:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        if ((i31 & 536870912) == 0) {
                                            i17 = mff.k(bArr2, i24, tndVar2);
                                        } else {
                                            i17 = mff.l(bArr2, i24, tndVar2);
                                        }
                                        unsafe.putObject(obj5, j, tndVar2.c);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 9:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = mff.g(o7fVar.m(i30), bArr2, i24, i16, tndVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = tndVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, e1f.b(object, obj6));
                                        }
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 10:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = mff.m(bArr2, i24, tndVar2);
                                        unsafe.putObject(obj5, j, tndVar2.c);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 12:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = mff.h(bArr2, i24, tndVar2);
                                        unsafe.putInt(obj5, j, tndVar2.a);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 15:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = mff.h(bArr2, i24, tndVar2);
                                        unsafe.putInt(obj5, j, cgf.a(tndVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = mff.i(bArr2, i24, tndVar2);
                                        long j2 = tndVar2.b;
                                        i10 = i25;
                                        unsafe.putLong(obj5, j, (j2 >>> i9) ^ (-(j2 & 1)));
                                        i21 |= i35;
                                        i17 = i11;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    } else {
                                        i10 = i25;
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    }
                                default:
                                    obj3 = obj5;
                                    i10 = i25;
                                    obj2 = obj3;
                                    i6 = i21;
                                    i7 = i24;
                                    i8 = i30;
                                    i25 = i10;
                                    i5 = i33;
                                    break;
                            }
                        } else {
                            Object obj7 = obj5;
                            i10 = i25;
                            if (i32 == 27) {
                                if (i26 == 2) {
                                    i2f i2fVar = (i2f) unsafe.getObject(obj7, j);
                                    if (!i2fVar.zza()) {
                                        int size = i2fVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        i2fVar = i2fVar.zza(i14);
                                        unsafe.putObject(obj7, j, i2fVar);
                                    }
                                    i17 = mff.e(o7fVar.m(i30), i33, bArr2, i24, i16, i2fVar, tndVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    tndVar2 = tndVar;
                                    i19 = i30;
                                    i18 = i10;
                                } else {
                                    obj4 = obj;
                                    i6 = i21;
                                    i12 = i24;
                                    i8 = i30;
                                    i25 = i10;
                                    i5 = i33;
                                    i13 = i20;
                                }
                            } else {
                                i5 = i33;
                                if (i32 <= 49) {
                                    i6 = i21;
                                    i13 = i20;
                                    i25 = i10;
                                    i15 = o7fVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, tndVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        tndVar2 = tndVar;
                                        i18 = i25;
                                        i17 = i15;
                                        i19 = i8;
                                        i20 = i13;
                                        i21 = i6;
                                        bArr2 = bArr;
                                    }
                                } else {
                                    obj4 = obj;
                                    i6 = i21;
                                    i8 = i30;
                                    i13 = i20;
                                    i12 = i24;
                                    i25 = i10;
                                    if (i32 == 50) {
                                        if (i26 == 2) {
                                            o7fVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = o7fVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, tndVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            o7fVar = this;
                                            tndVar2 = tndVar;
                                            i18 = i25;
                                            i17 = i15;
                                            obj5 = obj2;
                                            i19 = i8;
                                            i20 = i13;
                                            i21 = i6;
                                            bArr2 = bArr;
                                            i16 = i2;
                                        }
                                    }
                                }
                                i20 = i13;
                            }
                            obj2 = obj4;
                            i7 = i12;
                            i20 = i13;
                        }
                    }
                    bArr2 = bArr;
                    tndVar2 = tndVar;
                    i17 = mff.c(i5, bArr, i7, i2, B(obj2), tndVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    o7fVar = this;
                    i16 = i2;
                    i18 = i25;
                } else {
                    int i38 = i16;
                    int i39 = i20;
                    int i40 = i21;
                    Object obj8 = obj5;
                    if (i39 != 1048575) {
                        unsafe.putInt(obj8, i39, i40);
                    }
                    if (i17 == i38) {
                        return;
                    }
                    throw new IOException("Failed to parse the message.");
                }
            }
        } else {
            j(obj5, bArr, i, i16, 0, tndVar);
        }
    }

    @Override
    public final void e(l0f l0fVar, l0f l0fVar2) {
        l0f l0fVar3;
        l0fVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            rhc rhcVar = gdf.c;
                            rhcVar.m(l0fVar3, j, rhcVar.t(j, l0fVar2));
                            u(l0fVar3, i);
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 1:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            rhc rhcVar2 = gdf.c;
                            rhcVar2.n(l0fVar3, j, rhcVar2.r(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 2:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c.a.putLong(l0fVar3, j, gdf.g(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 3:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c.a.putLong(l0fVar3, j, gdf.g(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 4:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 5:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c.a.putLong(l0fVar3, j, gdf.g(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 6:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 7:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            rhc rhcVar3 = gdf.c;
                            rhcVar3.o(l0fVar3, j, rhcVar3.q(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 8:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.d(j, l0fVar3, gdf.l(l0fVar2, j));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 9:
                        l0fVar3 = l0fVar;
                        p(l0fVar3, l0fVar2, i);
                        continue;
                        i += 3;
                        l0fVar = l0fVar3;
                    case 10:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.d(j, l0fVar3, gdf.l(l0fVar2, j));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 11:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 12:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 13:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 14:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c.a.putLong(l0fVar3, j, gdf.g(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 15:
                        l0fVar3 = l0fVar;
                        if (r(i, l0fVar2)) {
                            gdf.c(j, l0fVar3, gdf.b(j, l0fVar2));
                            u(l0fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        l0fVar = l0fVar3;
                    case 16:
                        if (r(i, l0fVar2)) {
                            l0fVar3 = l0fVar;
                            gdf.c.a.putLong(l0fVar3, j, gdf.g(j, l0fVar2));
                            u(l0fVar3, i);
                            continue;
                            i += 3;
                            l0fVar = l0fVar3;
                        }
                        break;
                    case 17:
                        p(l0fVar, l0fVar2, i);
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
                        this.k.a(l0fVar, l0fVar2, j);
                        break;
                    case 50:
                        Class cls = caf.a;
                        Object l = gdf.l(l0fVar, j);
                        Object l2 = gdf.l(l0fVar2, j);
                        this.m.getClass();
                        gdf.d(j, l0fVar, g6f.a(l, l2));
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
                        if (q(i2, i, l0fVar2)) {
                            gdf.d(j, l0fVar, gdf.l(l0fVar2, j));
                            gdf.c(iArr[i + 2] & 1048575, l0fVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(l0fVar, l0fVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, l0fVar2)) {
                            gdf.d(j, l0fVar, gdf.l(l0fVar2, j));
                            gdf.c(iArr[i + 2] & 1048575, l0fVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(l0fVar, l0fVar2, i);
                        break;
                }
                l0fVar3 = l0fVar;
                i += 3;
                l0fVar = l0fVar3;
            } else {
                caf.h(this.l, l0fVar, l0fVar2);
                return;
            }
        }
    }

    @Override
    public final boolean f(defpackage.l0f r12, defpackage.l0f r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.f(l0f, l0f):boolean");
    }

    @Override
    public final int g(defpackage.l0f r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.g(l0f):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, tnd tndVar) {
        int i9;
        int i10;
        int i11;
        long j2 = this.a[i8 + 2] & 1048575;
        Object obj2 = null;
        boolean z = true;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(mff.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(mff.a(i10, bArr))));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                i11 = mff.i(bArr, i, tndVar);
                unsafe.putObject(obj, j, Long.valueOf(tndVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = mff.h(bArr, i, tndVar);
                unsafe.putObject(obj, j, Integer.valueOf(tndVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(mff.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(mff.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = mff.i(bArr, i, tndVar);
                if (tndVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = mff.h(bArr, i, tndVar);
                int i12 = tndVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!odf.a.c(h, h + i12, bArr)) {
                            throw d2f.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, e1f.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = mff.g(m(i8), bArr, i, i2, tndVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = tndVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, e1f.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = mff.m(bArr, i, tndVar);
                unsafe.putObject(obj, j, tndVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = mff.h(bArr, i, tndVar);
                int i13 = tndVar.a;
                zfe w = w(i8);
                if (w != null && !w.a(i13)) {
                    B(obj).a(i3, Long.valueOf(i13));
                    return h2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i13));
                i11 = h2;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                i11 = mff.h(bArr, i, tndVar);
                unsafe.putObject(obj, j, Integer.valueOf(cgf.a(tndVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = mff.i(bArr, i, tndVar);
                long j3 = tndVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = mff.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, tndVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = tndVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, e1f.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.tnd r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, tnd):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, tnd tndVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        o7f o7fVar;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr2;
        int i12;
        int i13;
        Unsafe unsafe2;
        byte[] bArr2;
        tnd tndVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        o7f o7fVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        tnd tndVar3 = tndVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = o7fVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = mff.d(i28, bArr4, i27, tndVar3);
                    i28 = tndVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = o7fVar2.d;
                int i34 = o7fVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : o7fVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = o7fVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    o7fVar = o7fVar2;
                    obj2 = obj4;
                    i10 = i29;
                    i11 = i5;
                } else {
                    int i35 = iArr3[i7 + 1];
                    int i36 = (i35 & 267386880) >>> 20;
                    long j = i35 & 1048575;
                    if (i36 <= 17) {
                        int i37 = iArr3[i7 + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i25) {
                            iArr2 = iArr3;
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj4, i25, i26);
                            }
                            i13 = i39;
                            i12 = unsafe3.getInt(obj4, i39);
                        } else {
                            iArr2 = iArr3;
                            i12 = i26;
                            i13 = i25;
                        }
                        switch (i36) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    gdf.c.m(obj4, j, Double.longBitsToDouble(mff.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    gdf.c.n(obj4, j, Float.intBitsToFloat(mff.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 2:
                            case 3:
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = mff.i(bArr, i14, tndVar2);
                                    unsafe2.putLong(obj4, j, tndVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 4:
                            case 11:
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = mff.h(bArr, i14, tndVar2);
                                    unsafe2.putInt(obj4, j, tndVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, mff.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i30;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, mff.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = mff.i(bArr2, i15, tndVar2);
                                    gdf.c.o(obj4, j, tndVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = mff.k(bArr2, i15, tndVar2);
                                    } else {
                                        i21 = mff.l(bArr2, i15, tndVar2);
                                    }
                                    unsafe2.putObject(obj4, j, tndVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = mff.g(o7fVar2.m(i11), bArr3, i15, i16, tndVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, tndVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, e1f.b(unsafe2.getObject(obj4, j), tndVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = mff.m(bArr3, i15, tndVar2);
                                    unsafe2.putObject(obj4, j, tndVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = mff.h(bArr3, i15, tndVar2);
                                    int i46 = tndVar2.a;
                                    zfe w = o7fVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        tndVar3 = tndVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        tndVar3 = tndVar2;
                                        i23 = i11;
                                        i24 = i8;
                                        i22 = i31;
                                        break;
                                    }
                                } else {
                                    i14 = i15;
                                    int i412222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                tndVar2 = tndVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = mff.h(bArr3, i15, tndVar2);
                                    unsafe2.putInt(obj4, j, cgf.a(tndVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 16:
                                i8 = i30;
                                i15 = i29;
                                if (i32 == 0) {
                                    int i47 = mff.i(bArr, i15, tndVar);
                                    int i48 = i7;
                                    long j2 = tndVar.b;
                                    tndVar2 = tndVar;
                                    obj4 = obj;
                                    i11 = i48;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i49 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i49;
                                    i21 = i47;
                                    i20 = i16;
                                    tndVar3 = tndVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i41222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 17:
                                if (i32 == 3) {
                                    i21 = mff.f(o7fVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, tndVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, tndVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, e1f.b(unsafe3.getObject(obj4, j), tndVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    tndVar3 = tndVar;
                                    bArr4 = bArr;
                                    i25 = i13;
                                    i24 = i30;
                                    i22 = i31;
                                    i26 = i50;
                                    i20 = i2;
                                    break;
                                } else {
                                    i8 = i30;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i29;
                                    int i412222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222222222;
                                    o7fVar = o7fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i30;
                                i14 = i29;
                                int i4122222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4122222222222222;
                                o7fVar = o7fVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        tnd tndVar4 = tndVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                i2f i2fVar = (i2f) unsafe3.getObject(obj4, j);
                                if (!i2fVar.zza()) {
                                    int size = i2fVar.size();
                                    i2fVar = i2fVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, i2fVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                tndVar3 = tndVar;
                                i21 = mff.e(o7fVar2.m(i11), i8, bArr, i29, i2, i2fVar, tndVar4);
                                i23 = i11;
                                i24 = i8;
                                i22 = i31;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i29;
                                i18 = i26;
                                iArr = iArr3;
                                i19 = i31;
                                i4 = i25;
                                i5 = 0;
                                o7fVar = o7fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i36 <= 49) {
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i5 = 0;
                            h = o7fVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, tndVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                o7fVar = o7fVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                tndVar3 = tndVar;
                                i21 = h;
                                i23 = i11;
                                i24 = i8;
                                i25 = i4;
                                i26 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i17 = i29;
                            i19 = i31;
                            i5 = 0;
                            if (i36 == 50) {
                                if (i32 == 2) {
                                    o7fVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                o7fVar = o7fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = o7fVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, tndVar);
                                o7fVar = o7fVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    tndVar3 = tndVar;
                                    i22 = i9;
                                    i21 = h;
                                    o7fVar2 = o7fVar;
                                    obj4 = obj2;
                                    i23 = i11;
                                    i24 = i8;
                                    i25 = i4;
                                    i26 = i18;
                                }
                            }
                        }
                        i26 = i18;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    bArr4 = bArr;
                    tndVar3 = tndVar;
                    i20 = i2;
                    i22 = i9;
                    o7fVar2 = o7fVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = mff.c(i8, bArr4, i10, i2, B(obj2), tndVar);
                    obj4 = obj2;
                } else {
                    i20 = i2;
                    i21 = i10;
                    i24 = i8;
                }
            } else {
                i4 = i25;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                o7fVar = o7fVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = o7fVar.h; i52 < o7fVar.i; i52++) {
            int i53 = o7fVar.g[i52];
            int i54 = iArr[i53];
            Object l = gdf.l(obj2, o7fVar.y(i53) & 1048575);
            if (l != null && o7fVar.w(i53) != null) {
                o7fVar.m.getClass();
                y5f y5fVar = (y5f) l;
                if (o7fVar.t(i53) != null) {
                    ucc.d();
                    return i5;
                }
                throw new NoSuchMethodError();
            }
        }
        if (i3 == 0) {
            if (i21 != i20) {
                throw new IOException("Failed to parse the message.");
            }
        } else if (i21 > i20 || i24 != i3) {
            throw new IOException("Failed to parse the message.");
        }
        return i21;
    }

    public final u9f m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        u9f u9fVar = (u9f) objArr[i2];
        if (u9fVar != null) {
            return u9fVar;
        }
        u9f a = c9f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        y5f y5fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((y5f) object).a) {
            y5f y5fVar2 = y5f.b;
            if (y5fVar2.isEmpty()) {
                y5fVar = new y5f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(y5fVar2);
                linkedHashMap.a = true;
                y5fVar = linkedHashMap;
            }
            g6f.a(y5fVar, object);
            unsafe.putObject(obj, j, y5fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(l0f l0fVar, l0f l0fVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, l0fVar2)) {
            Object l = gdf.l(l0fVar, y);
            Object l2 = gdf.l(l0fVar2, y);
            if (l != null && l2 != null) {
                gdf.d(y, l0fVar, e1f.b(l, l2));
                u(l0fVar, i);
            } else if (l2 != null) {
                gdf.d(y, l0fVar, l2);
                u(l0fVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (gdf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.r(int, java.lang.Object):boolean");
    }

    public final int s(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final Object t(int i) {
        return this.b[(i / 3) << 1];
    }

    public final void u(l0f l0fVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        gdf.c(j, l0fVar, gdf.b(j, l0fVar) | (1 << (i2 >>> 20)));
    }

    public final void v(l0f l0fVar, l0f l0fVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, l0fVar2)) {
            if (q(i2, i, l0fVar)) {
                obj = gdf.l(l0fVar, j);
            } else {
                obj = null;
            }
            Object l = gdf.l(l0fVar2, j);
            if (obj != null && l != null) {
                gdf.d(j, l0fVar, e1f.b(obj, l));
                gdf.c(iArr[i + 2] & 1048575, l0fVar, i2);
            } else if (l != null) {
                gdf.d(j, l0fVar, l);
                gdf.c(iArr[i + 2] & 1048575, l0fVar, i2);
            }
        }
    }

    public final zfe w(int i) {
        return (zfe) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(l0f l0fVar, l0f l0fVar2, int i) {
        if (r(i, l0fVar) == r(i, l0fVar2)) {
            return true;
        }
        return false;
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override
    public final Object zza() {
        this.j.getClass();
        return ((l0f) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        jcf jcfVar;
        int i;
        int i2;
        int o2;
        int t;
        int f;
        int i3;
        int t2;
        int i4;
        int t3;
        int f2;
        int i5;
        int t4;
        int o3;
        int n2;
        int i6;
        jcf jcfVar2 = this.l;
        g6f g6fVar = this.m;
        int i7 = 267386880;
        int i8 = 1048575;
        int[] iArr = this.a;
        int i9 = 1;
        boolean z = this.f;
        Unsafe unsafe = o;
        if (z) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < iArr.length) {
                int y = y(i10);
                int i12 = (y & i7) >>> 20;
                int i13 = i7;
                int i14 = iArr[i10];
                int i15 = i8;
                int[] iArr2 = iArr;
                long j = y & i8;
                if (i12 >= wye.b.a && i12 <= wye.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = iwe.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = iwe.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = gdf.g(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = jwe.n(i14, gdf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = gdf.b(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = jwe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = jwe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = iwe.a(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = gdf.l(obj, j);
                            if (l instanceof pve) {
                                n2 = jwe.i(i14, (pve) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = jwe.t(i14 << 3);
                                o3 = jwe.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = caf.a(i14, gdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = jwe.i(i14, (pve) gdf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = jwe.s(i14, gdf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = gdf.b(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = iwe.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = iwe.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = jwe.u(i14, gdf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = jwe.q(i14, gdf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = jwe.h(i14, (nqe) gdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = caf.C(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = caf.z(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) gdf.l(obj, j);
                        Class cls = caf.a;
                        if (list.size() != 0) {
                            n2 = iwe.d(i14, list.size(), caf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) gdf.l(obj, j);
                        Class cls2 = caf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = iwe.d(i14, size, caf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) gdf.l(obj, j);
                        Class cls3 = caf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = iwe.d(i14, size2, caf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = caf.C(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = caf.z(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = caf.a;
                        int size3 = ((List) gdf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (jwe.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = caf.j(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = caf.b(i14, (List) gdf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = caf.o(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) gdf.l(obj, j);
                        Class cls5 = caf.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = iwe.d(i14, size4, caf.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) gdf.l(obj, j);
                        Class cls6 = caf.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = iwe.d(i14, size5, caf.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = caf.z(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = caf.C(i14, (List) gdf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) gdf.l(obj, j);
                        Class cls7 = caf.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = iwe.d(i14, size6, caf.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) gdf.l(obj, j);
                        Class cls8 = caf.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = iwe.d(i14, size7, caf.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = caf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = iwe.b(D, jwe.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = caf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = iwe.b(A, jwe.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = caf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = iwe.b(c, jwe.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = caf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = iwe.b(k, jwe.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = caf.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = iwe.b(t5, jwe.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = caf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = iwe.b(D2, jwe.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = caf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = iwe.b(A2, jwe.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = caf.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = iwe.b(size8, jwe.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = caf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = iwe.b(v, jwe.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = caf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = iwe.b(r, jwe.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = caf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = iwe.b(A3, jwe.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = caf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = iwe.b(D3, jwe.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = caf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = iwe.b(x, jwe.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = caf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = iwe.b(p, jwe.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) gdf.l(obj, j);
                        u9f m = m(i10);
                        Class cls10 = caf.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = jwe.h(i14, (nqe) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = gdf.l(obj, j);
                        Object t6 = t(i10);
                        g6fVar.getClass();
                        g6f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = iwe.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = iwe.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = iwe.a(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = gdf.l(obj, j);
                            if (l3 instanceof pve) {
                                n2 = jwe.i(i14, (pve) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = jwe.t(i14 << 3);
                                o3 = jwe.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = caf.a(i14, gdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.i(i14, (pve) gdf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = jwe.t(i14 << 3);
                            o3 = jwe.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = iwe.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = iwe.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = jwe.h(i14, (nqe) gdf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i7 = i13;
                i8 = i15;
                iArr = iArr2;
            }
            jcfVar2.getClass();
            return ((l0f) obj).zzb.d() + i11;
        }
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < iArr.length) {
            int y2 = y(i19);
            int i22 = iArr[i19];
            int i23 = (y2 & 267386880) >>> 20;
            int i24 = i9;
            if (i23 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & 1048575;
                i = i24 << (i25 >>> 20);
                jcfVar = jcfVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                jcfVar = jcfVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = iwe.a(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = iwe.a(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = jwe.o(unsafe.getLong(obj, j2)) + jwe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = jwe.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = jwe.p(unsafe.getInt(obj, j2)) + jwe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = jwe.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = jwe.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = iwe.a(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof pve) {
                            i3 = jwe.i(i22, (pve) object);
                            i20 += i3;
                        } else {
                            t = jwe.t(i22 << 3);
                            f = jwe.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = caf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = jwe.i(i22, (pve) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = jwe.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = jwe.t(i22 << 3);
                        f = jwe.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = iwe.a(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = iwe.a(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = jwe.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = jwe.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = jwe.h(i22, (nqe) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = caf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = caf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = caf.a;
                    if (list9.size() != 0) {
                        i3 = iwe.d(i22, list9.size(), caf.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = caf.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = iwe.d(i22, size10, caf.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = caf.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = iwe.d(i22, size11, caf.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = caf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = caf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = caf.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (jwe.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = caf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = caf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = caf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = caf.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = iwe.d(i22, size13, caf.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = caf.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = iwe.d(i22, size14, caf.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = caf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = caf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = caf.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = iwe.d(i22, size15, caf.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = caf.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = iwe.d(i22, size16, caf.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = caf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = iwe.b(D4, jwe.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = caf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = iwe.b(A5, jwe.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = caf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = iwe.b(c2, jwe.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = caf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = iwe.b(k2, jwe.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = caf.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = iwe.b(t7, jwe.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = caf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = iwe.b(D5, jwe.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = caf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = iwe.b(A6, jwe.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = caf.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = iwe.b(size17, jwe.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = caf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = iwe.b(v2, jwe.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = caf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = iwe.b(r2, jwe.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = caf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = iwe.b(A7, jwe.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = caf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = iwe.b(D6, jwe.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = caf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = iwe.b(x2, jwe.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = caf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = iwe.b(p2, jwe.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    u9f m2 = m(i19);
                    Class cls20 = caf.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += jwe.h(i22, (nqe) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    g6fVar.getClass();
                    g6f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = iwe.a(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = iwe.a(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = jwe.o(A(j2, obj)) + jwe.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = jwe.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = jwe.t(i22 << 3);
                        f = jwe.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = jwe.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = jwe.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = iwe.a(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof pve) {
                            i5 = jwe.i(i22, (pve) object3);
                            i20 += i5;
                        } else {
                            t3 = jwe.t(i22 << 3);
                            f2 = jwe.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = caf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = jwe.i(i22, (pve) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = jwe.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = jwe.t(i22 << 3);
                        f2 = jwe.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = iwe.a(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = iwe.a(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = jwe.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = jwe.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = jwe.h(i22, (nqe) unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                default:
                    i2 = i24;
                    break;
            }
            i19 += 3;
            i9 = i2;
            jcfVar2 = jcfVar;
        }
        jcfVar2.getClass();
        return ((l0f) obj).zzb.d() + i20;
    }
}
