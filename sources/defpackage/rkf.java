package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class rkf implements xmf {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final r3f e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ulf j;
    public final ahf k;
    public final mpf l;
    public final jjf m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public rkf(int[] iArr, Object[] objArr, int i, int i2, r3f r3fVar, boolean z, int[] iArr2, int i3, int i4, ulf ulfVar, ahf ahfVar, mpf mpfVar, xaf xafVar, jjf jjfVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ulfVar;
        this.k = ahfVar;
        this.l = mpfVar;
        this.e = r3fVar;
        this.m = jjfVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) jqf.l(obj, j)).longValue();
    }

    public static qpf B(Object obj) {
        odf odfVar = (odf) obj;
        qpf qpfVar = odfVar.zzb;
        if (qpfVar == qpf.f) {
            qpf b = qpf.b();
            odfVar.zzb = b;
            return b;
        }
        return qpfVar;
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
            cq4.i(y40.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.rkf l(defpackage.smf r33, defpackage.ulf r34, defpackage.ahf r35, defpackage.mpf r36, defpackage.xaf r37, defpackage.jjf r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.l(smf, ulf, ahf, mpf, xaf, jjf):rkf");
    }

    public static void n(int i, Object obj, l2f l2fVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            m9f m9fVar = (m9f) l2fVar.a;
            m9fVar.c(i, 2);
            byte[] bArr = m9fVar.b;
            int i2 = m9fVar.d;
            try {
                int t = m9f.t(str.length() * 3);
                int t2 = m9f.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    m9fVar.d = i3;
                    int b = rqf.a.b(str, bArr, i3, m9fVar.e());
                    m9fVar.d = i2;
                    m9fVar.g((b - i2) - t2);
                    m9fVar.d = b;
                    return;
                }
                m9fVar.g(rqf.a(str));
                m9fVar.d = rqf.a.b(str, bArr, m9fVar.d, m9fVar.e());
                return;
            } catch (arf e) {
                m9fVar.d = i2;
                m9f.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(hef.a);
                try {
                    m9fVar.g(bytes.length);
                    m9fVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw new n9f(e2);
                } catch (n9f e3) {
                    throw e3;
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new n9f(e4);
            }
        }
        l2fVar.b(i, (t8f) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) jqf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.a(java.lang.Object):boolean");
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
            Object l = jqf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((bjf) l).a = false;
                jqf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((odf) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, l2f l2fVar) {
        int i;
        int i2;
        int i3;
        int i4;
        l2fVar.getClass();
        m9f m9fVar = (m9f) l2fVar.a;
        boolean z = this.f;
        mpf mpfVar = this.l;
        jjf jjfVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(jqf.c.t(y & 1048575, obj));
                            m9fVar.c(i8, 1);
                            m9fVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(jqf.c.r(y & 1048575, obj));
                            m9fVar.c(i8, 5);
                            m9fVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = jqf.g(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = jqf.g(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = jqf.g(y & 1048575, obj);
                            m9fVar.c(i8, 1);
                            m9fVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 5);
                            m9fVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = jqf.c.q(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, jqf.l(obj, y & 1048575), l2fVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            l2fVar.a(i8, jqf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            l2fVar.b(i8, (t8f) jqf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 5);
                            m9fVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = jqf.g(y & 1048575, obj);
                            m9fVar.c(i8, 1);
                            m9fVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = jqf.b(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = jqf.g(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            l2fVar.d(i8, jqf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        fnf.g(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 19:
                        fnf.n(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 20:
                        fnf.q(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 21:
                        fnf.s(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 22:
                        fnf.B(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 23:
                        fnf.w(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 24:
                        fnf.G(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 25:
                        fnf.J(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 26:
                        fnf.e(i8, (List) jqf.l(obj, y & 1048575), l2fVar);
                        break;
                    case 27:
                        fnf.f(i8, (List) jqf.l(obj, y & 1048575), l2fVar, m(i7));
                        break;
                    case 28:
                        fnf.l(i8, (List) jqf.l(obj, y & 1048575), l2fVar);
                        break;
                    case 29:
                        fnf.E(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 30:
                        fnf.I(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 31:
                        fnf.H(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 32:
                        fnf.y(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 33:
                        fnf.F(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 34:
                        fnf.u(i8, (List) jqf.l(obj, y & 1048575), l2fVar, false);
                        break;
                    case 35:
                        fnf.g(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 36:
                        fnf.n(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 37:
                        fnf.q(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 38:
                        fnf.s(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 39:
                        fnf.B(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 40:
                        fnf.w(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 41:
                        fnf.G(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 42:
                        fnf.J(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 43:
                        fnf.E(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 44:
                        fnf.I(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 45:
                        fnf.H(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 46:
                        fnf.y(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 47:
                        fnf.F(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 48:
                        fnf.u(i8, (List) jqf.l(obj, y & 1048575), l2fVar, true);
                        break;
                    case 49:
                        fnf.m(i8, (List) jqf.l(obj, y & 1048575), l2fVar, m(i7));
                        break;
                    case 50:
                        if (jqf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            jjfVar.getClass();
                            if (t != null) {
                                nhc.g();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) jqf.l(obj, y & 1048575)).doubleValue());
                            m9fVar.c(i8, 1);
                            m9fVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) jqf.l(obj, y & 1048575)).floatValue());
                            m9fVar.c(i8, 5);
                            m9fVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            m9fVar.c(i8, 1);
                            m9fVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            m9fVar.c(i8, 5);
                            m9fVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) jqf.l(obj, y & 1048575)).booleanValue();
                            m9fVar.c(i8, 0);
                            m9fVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, jqf.l(obj, y & 1048575), l2fVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            l2fVar.a(i8, jqf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            l2fVar.b(i8, (t8f) jqf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            m9fVar.c(i8, 5);
                            m9fVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            m9fVar.c(i8, 1);
                            m9fVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            m9fVar.c(i8, 0);
                            m9fVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            l2fVar.d(i8, jqf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            mpfVar.getClass();
            ((odf) obj).zzb.c(l2fVar);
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
            mpf mpfVar2 = mpfVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(jqf.c.t(j, obj));
                        i3 = 1;
                        m9fVar.c(i12, 1);
                        m9fVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(jqf.c.r(j, obj));
                        m9fVar.c(i12, 5);
                        m9fVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        m9fVar.c(i12, 1);
                        m9fVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 5);
                        m9fVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = jqf.c.q(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), l2fVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        l2fVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        l2fVar.b(i12, (t8f) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 5);
                        m9fVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        m9fVar.c(i12, 1);
                        m9fVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        m9fVar.c(i12, 0);
                        m9fVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        l2fVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    fnf.g(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 19:
                    fnf.n(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 20:
                    fnf.q(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 21:
                    fnf.s(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 22:
                    fnf.B(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 23:
                    fnf.w(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 24:
                    fnf.G(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 25:
                    fnf.J(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 26:
                    fnf.e(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar);
                    i3 = 1;
                    break;
                case 27:
                    fnf.f(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    fnf.l(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar);
                    i3 = 1;
                    break;
                case 29:
                    fnf.E(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 30:
                    fnf.I(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 31:
                    fnf.H(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 32:
                    fnf.y(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 33:
                    fnf.F(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 34:
                    fnf.u(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    fnf.g(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    fnf.n(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    fnf.q(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    fnf.s(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    fnf.B(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    fnf.w(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    fnf.G(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    fnf.J(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    fnf.E(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    fnf.I(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    fnf.H(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    fnf.y(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    fnf.F(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    fnf.u(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, true);
                    i3 = i4;
                    break;
                case 49:
                    fnf.m(iArr[i9], (List) unsafe.getObject(obj, j), l2fVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        jjfVar.getClass();
                        if (t2 != null) {
                            nhc.g();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) jqf.l(obj, j)).doubleValue());
                        m9fVar.c(i12, 1);
                        m9fVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) jqf.l(obj, j)).floatValue());
                        m9fVar.c(i12, 5);
                        m9fVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        m9fVar.c(i12, 1);
                        m9fVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        m9fVar.c(i12, 5);
                        m9fVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) jqf.l(obj, j)).booleanValue();
                        m9fVar.c(i12, 0);
                        m9fVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), l2fVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        l2fVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        l2fVar.b(i12, (t8f) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        m9fVar.c(i12, 5);
                        m9fVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        m9fVar.c(i12, i15);
                        m9fVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        m9fVar.c(i12, 0);
                        m9fVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        l2fVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            mpfVar = mpfVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        mpfVar.getClass();
        ((odf) obj).zzb.c(l2fVar);
    }

    @Override
    public final void d(Object obj, byte[] bArr, int i, int i2, y0e y0eVar) {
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
        rkf rkfVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        y0e y0eVar2 = y0eVar;
        if (rkfVar.f) {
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
                        i22 = duf.d(i23, bArr2, i22, y0eVar2);
                        i23 = y0eVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = rkfVar.d;
                    int i28 = rkfVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = rkfVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = rkfVar.s(i25, 0);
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
                        int[] iArr = rkfVar.a;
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
                                        jqf.c.m(obj5, j, Double.longBitsToDouble(duf.j(i24, bArr2)));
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
                                        jqf.c.n(obj5, j, Float.intBitsToFloat(duf.a(i24, bArr2)));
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
                                        i11 = duf.i(bArr2, i24, y0eVar2);
                                        unsafe.putLong(obj5, j, y0eVar2.b);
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
                                        int h = duf.h(bArr2, i24, y0eVar2);
                                        unsafe.putInt(obj5, j, y0eVar2.a);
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
                                        unsafe.putLong(obj5, j, duf.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, duf.a(i24, bArr2));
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
                                        i17 = duf.i(bArr2, i24, y0eVar2);
                                        if (y0eVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        jqf.c.o(obj5, j, z);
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
                                            i17 = duf.k(bArr2, i24, y0eVar2);
                                        } else {
                                            i17 = duf.l(bArr2, i24, y0eVar2);
                                        }
                                        unsafe.putObject(obj5, j, y0eVar2.c);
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
                                        i17 = duf.g(rkfVar.m(i30), bArr2, i24, i16, y0eVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = y0eVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, hef.b(object, obj6));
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
                                        i17 = duf.m(bArr2, i24, y0eVar2);
                                        unsafe.putObject(obj5, j, y0eVar2.c);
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
                                        i17 = duf.h(bArr2, i24, y0eVar2);
                                        unsafe.putInt(obj5, j, y0eVar2.a);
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
                                        i17 = duf.h(bArr2, i24, y0eVar2);
                                        unsafe.putInt(obj5, j, nuf.a(y0eVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = duf.i(bArr2, i24, y0eVar2);
                                        long j2 = y0eVar2.b;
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
                                    lff lffVar = (lff) unsafe.getObject(obj7, j);
                                    if (!lffVar.zza()) {
                                        int size = lffVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        lffVar = lffVar.zza(i14);
                                        unsafe.putObject(obj7, j, lffVar);
                                    }
                                    i17 = duf.e(rkfVar.m(i30), i33, bArr2, i24, i16, lffVar, y0eVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    y0eVar2 = y0eVar;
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
                                    i15 = rkfVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, y0eVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        y0eVar2 = y0eVar;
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
                                            rkfVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = rkfVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, y0eVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            rkfVar = this;
                                            y0eVar2 = y0eVar;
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
                    y0eVar2 = y0eVar;
                    i17 = duf.c(i5, bArr, i7, i2, B(obj2), y0eVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    rkfVar = this;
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
            j(obj5, bArr, i, i16, 0, y0eVar);
        }
    }

    @Override
    public final void e(odf odfVar, odf odfVar2) {
        odf odfVar3;
        odfVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            etc etcVar = jqf.c;
                            etcVar.m(odfVar3, j, etcVar.t(j, odfVar2));
                            u(odfVar3, i);
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 1:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            etc etcVar2 = jqf.c;
                            etcVar2.n(odfVar3, j, etcVar2.r(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 2:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c.a.putLong(odfVar3, j, jqf.g(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 3:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c.a.putLong(odfVar3, j, jqf.g(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 4:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 5:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c.a.putLong(odfVar3, j, jqf.g(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 6:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 7:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            etc etcVar3 = jqf.c;
                            etcVar3.o(odfVar3, j, etcVar3.q(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 8:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.d(j, odfVar3, jqf.l(odfVar2, j));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 9:
                        odfVar3 = odfVar;
                        p(odfVar3, odfVar2, i);
                        continue;
                        i += 3;
                        odfVar = odfVar3;
                    case 10:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.d(j, odfVar3, jqf.l(odfVar2, j));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 11:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 12:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 13:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 14:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c.a.putLong(odfVar3, j, jqf.g(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 15:
                        odfVar3 = odfVar;
                        if (r(i, odfVar2)) {
                            jqf.c(j, odfVar3, jqf.b(j, odfVar2));
                            u(odfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        odfVar = odfVar3;
                    case 16:
                        if (r(i, odfVar2)) {
                            odfVar3 = odfVar;
                            jqf.c.a.putLong(odfVar3, j, jqf.g(j, odfVar2));
                            u(odfVar3, i);
                            continue;
                            i += 3;
                            odfVar = odfVar3;
                        }
                        break;
                    case 17:
                        p(odfVar, odfVar2, i);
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
                        this.k.a(odfVar, odfVar2, j);
                        break;
                    case 50:
                        Class cls = fnf.a;
                        Object l = jqf.l(odfVar, j);
                        Object l2 = jqf.l(odfVar2, j);
                        this.m.getClass();
                        jqf.d(j, odfVar, jjf.a(l, l2));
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
                        if (q(i2, i, odfVar2)) {
                            jqf.d(j, odfVar, jqf.l(odfVar2, j));
                            jqf.c(iArr[i + 2] & 1048575, odfVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(odfVar, odfVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, odfVar2)) {
                            jqf.d(j, odfVar, jqf.l(odfVar2, j));
                            jqf.c(iArr[i + 2] & 1048575, odfVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(odfVar, odfVar2, i);
                        break;
                }
                odfVar3 = odfVar;
                i += 3;
                odfVar = odfVar3;
            } else {
                fnf.h(this.l, odfVar, odfVar2);
                return;
            }
        }
    }

    @Override
    public final boolean f(defpackage.odf r12, defpackage.odf r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.f(odf, odf):boolean");
    }

    @Override
    public final int g(defpackage.odf r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.g(odf):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, y0e y0eVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(duf.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(duf.a(i10, bArr))));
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
                i11 = duf.i(bArr, i, y0eVar);
                unsafe.putObject(obj, j, Long.valueOf(y0eVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = duf.h(bArr, i, y0eVar);
                unsafe.putObject(obj, j, Integer.valueOf(y0eVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(duf.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(duf.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = duf.i(bArr, i, y0eVar);
                if (y0eVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = duf.h(bArr, i, y0eVar);
                int i12 = y0eVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!rqf.a.c(h, h + i12, bArr)) {
                            throw gff.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, hef.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = duf.g(m(i8), bArr, i, i2, y0eVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = y0eVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, hef.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = duf.m(bArr, i, y0eVar);
                unsafe.putObject(obj, j, y0eVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = duf.h(bArr, i, y0eVar);
                int i13 = y0eVar.a;
                cte w = w(i8);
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
                i11 = duf.h(bArr, i, y0eVar);
                unsafe.putObject(obj, j, Integer.valueOf(nuf.a(y0eVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = duf.i(bArr, i, y0eVar);
                long j3 = y0eVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = duf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, y0eVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = y0eVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, hef.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.y0e r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, y0e):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, y0e y0eVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        rkf rkfVar;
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
        y0e y0eVar2;
        int i14;
        int i15;
        boolean z;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int i20;
        int h;
        rkf rkfVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i21 = i2;
        y0e y0eVar3 = y0eVar;
        int i22 = i;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        int i27 = 0;
        while (true) {
            int[] iArr3 = rkfVar2.a;
            Unsafe unsafe3 = o;
            if (i22 < i21) {
                int i28 = i22 + 1;
                int i29 = bArr4[i22];
                if (i29 < 0) {
                    i28 = duf.d(i29, bArr4, i28, y0eVar3);
                    i29 = y0eVar3.a;
                }
                int i30 = i28;
                int i31 = i29;
                int i32 = i31 >>> 3;
                int i33 = i31 & 7;
                int i34 = rkfVar2.d;
                int i35 = rkfVar2.c;
                if (i32 > i23) {
                    int i36 = i24 / 3;
                    if (i32 >= i35 && i32 <= i34) {
                        i7 = rkfVar2.s(i32, i36);
                    } else {
                        i7 = -1;
                    }
                    i6 = 0;
                } else if (i32 >= i35 && i32 <= i34) {
                    i6 = 0;
                    i7 = rkfVar2.s(i32, 0);
                } else {
                    i6 = 0;
                    i7 = -1;
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i31;
                    i4 = i26;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i32;
                    rkfVar = rkfVar2;
                    obj2 = obj4;
                    i10 = i30;
                    i11 = i5;
                } else {
                    int i37 = iArr3[i7 + 1];
                    int i38 = (i37 & 267386880) >>> 20;
                    long j = i37 & 1048575;
                    if (i38 <= 17) {
                        int i39 = iArr3[i7 + 2];
                        int i40 = 1 << (i39 >>> 20);
                        int i41 = i39 & 1048575;
                        if (i41 != i26) {
                            iArr2 = iArr3;
                            if (i26 != 1048575) {
                                unsafe3.putInt(obj4, i26, i27);
                            }
                            i13 = i41;
                            i12 = unsafe3.getInt(obj4, i41);
                        } else {
                            iArr2 = iArr3;
                            i12 = i27;
                            i13 = i26;
                        }
                        switch (i38) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 1) {
                                    jqf.c.m(obj4, j, Double.longBitsToDouble(duf.j(i14, bArr2)));
                                    i22 = i14 + 8;
                                    int i42 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i42;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i43 = i14;
                                    obj2 = obj4;
                                    i10 = i43;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 5) {
                                    jqf.c.n(obj4, j, Float.intBitsToFloat(duf.a(i14, bArr2)));
                                    i22 = i14 + 4;
                                    int i422 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i422;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i432 = i14;
                                    obj2 = obj4;
                                    i10 = i432;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 2:
                            case 3:
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 0) {
                                    int i44 = duf.i(bArr, i14, y0eVar2);
                                    unsafe2.putLong(obj4, j, y0eVar2.b);
                                    int i45 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i45;
                                    i21 = i2;
                                    i22 = i44;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i4322 = i14;
                                    obj2 = obj4;
                                    i10 = i4322;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 4:
                            case 11:
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 0) {
                                    int h2 = duf.h(bArr, i14, y0eVar2);
                                    unsafe2.putInt(obj4, j, y0eVar2.a);
                                    int i46 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i46;
                                    i21 = i2;
                                    i22 = h2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i43222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 1) {
                                    unsafe2.putLong(obj4, j, duf.j(i14, bArr2));
                                    i22 = i14 + 8;
                                    int i4222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i4222;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i432222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i31;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 5) {
                                    unsafe2.putInt(obj4, j, duf.a(i14, bArr2));
                                    i22 = i14 + 4;
                                    int i42222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i42222;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i4322222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i43222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = duf.i(bArr2, i15, y0eVar2);
                                    if (y0eVar2.b != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    jqf.c.o(obj4, j, z);
                                    int i422222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i422222;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i432222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    if ((i37 & 536870912) == 0) {
                                        i22 = duf.k(bArr2, i15, y0eVar2);
                                    } else {
                                        i22 = duf.l(bArr2, i15, y0eVar2);
                                    }
                                    unsafe2.putObject(obj4, j, y0eVar2.c);
                                    int i4222222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i4222222;
                                    i21 = i2;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i4322222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = duf.g(rkfVar2.m(i11), bArr3, i15, i16, y0eVar2);
                                    if ((i12 & i40) == 0) {
                                        unsafe2.putObject(obj4, j, y0eVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, hef.b(unsafe2.getObject(obj4, j), y0eVar2.c));
                                    }
                                    int i47 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i47;
                                    i21 = i16;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i43222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = duf.m(bArr3, i15, y0eVar2);
                                    unsafe2.putObject(obj4, j, y0eVar2.c);
                                    int i472 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i472;
                                    i21 = i16;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i432222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = duf.h(bArr3, i15, y0eVar2);
                                    int i48 = y0eVar2.a;
                                    cte w = rkfVar2.w(i11);
                                    if (w != null && !w.a(i48)) {
                                        B(obj4).a(i8, Long.valueOf(i48));
                                        bArr4 = bArr3;
                                        i21 = i16;
                                        i24 = i11;
                                        i26 = i13;
                                        i27 = i12;
                                        i25 = i8;
                                        i23 = i32;
                                        y0eVar3 = y0eVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i48);
                                        int i4722 = i13;
                                        i27 = i12 | i40;
                                        bArr4 = bArr3;
                                        i26 = i4722;
                                        i21 = i16;
                                        y0eVar3 = y0eVar2;
                                        i24 = i11;
                                        i25 = i8;
                                        i23 = i32;
                                        break;
                                    }
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                y0eVar2 = y0eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i4322222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = duf.h(bArr3, i15, y0eVar2);
                                    unsafe2.putInt(obj4, j, nuf.a(y0eVar2.a));
                                    int i47222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i47222;
                                    i21 = i16;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 16:
                                i8 = i31;
                                i15 = i30;
                                if (i33 == 0) {
                                    int i49 = duf.i(bArr, i15, y0eVar);
                                    int i50 = i7;
                                    long j2 = y0eVar.b;
                                    y0eVar2 = y0eVar;
                                    obj4 = obj;
                                    i11 = i50;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i51 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i51;
                                    i22 = i49;
                                    i21 = i16;
                                    y0eVar3 = y0eVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i43222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 17:
                                if (i33 == 3) {
                                    i22 = duf.f(rkfVar2.m(i7), bArr, i30, i2, (i32 << 3) | 4, y0eVar);
                                    if ((i12 & i40) == 0) {
                                        unsafe3.putObject(obj4, j, y0eVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, hef.b(unsafe3.getObject(obj4, j), y0eVar.c));
                                    }
                                    int i52 = i12 | i40;
                                    i24 = i7;
                                    y0eVar3 = y0eVar;
                                    bArr4 = bArr;
                                    i26 = i13;
                                    i25 = i31;
                                    i23 = i32;
                                    i27 = i52;
                                    i21 = i2;
                                    break;
                                } else {
                                    i8 = i31;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i30;
                                    int i432222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222222222;
                                    rkfVar = rkfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i31;
                                i14 = i30;
                                int i4322222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4322222222222222;
                                rkfVar = rkfVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i32;
                                i4 = i13;
                                i27 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        y0e y0eVar4 = y0eVar3;
                        i8 = i31;
                        i11 = i7;
                        if (i38 == 27) {
                            if (i33 == 2) {
                                lff lffVar = (lff) unsafe3.getObject(obj4, j);
                                if (!lffVar.zza()) {
                                    int size = lffVar.size();
                                    if (size == 0) {
                                        i20 = 10;
                                    } else {
                                        i20 = size << 1;
                                    }
                                    lffVar = lffVar.zza(i20);
                                    unsafe3.putObject(obj4, j, lffVar);
                                }
                                obj4 = obj;
                                i21 = i2;
                                y0eVar3 = y0eVar;
                                i22 = duf.e(rkfVar2.m(i11), i8, bArr, i30, i2, lffVar, y0eVar4);
                                i24 = i11;
                                i25 = i8;
                                i23 = i32;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i30;
                                i18 = i27;
                                iArr = iArr3;
                                i19 = i32;
                                i4 = i26;
                                i5 = 0;
                                rkfVar = rkfVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i38 <= 49) {
                            unsafe = unsafe3;
                            i18 = i27;
                            iArr = iArr3;
                            i4 = i26;
                            i5 = 0;
                            h = rkfVar2.i(obj, bArr, i30, i2, i8, i32, i33, i11, i37, i38, j, y0eVar);
                            obj4 = obj;
                            i8 = i8;
                            i23 = i32;
                            i11 = i11;
                            if (h == i30) {
                                rkfVar = rkfVar2;
                                obj2 = obj4;
                                i9 = i23;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i21 = i2;
                                y0eVar3 = y0eVar;
                                i22 = h;
                                i24 = i11;
                                i25 = i8;
                                i26 = i4;
                                i27 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i27;
                            iArr = iArr3;
                            i4 = i26;
                            i17 = i30;
                            i19 = i32;
                            i5 = 0;
                            if (i38 == 50) {
                                if (i33 == 2) {
                                    rkfVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                rkfVar = rkfVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = rkfVar2.h(obj3, bArr, i17, i2, i8, i9, i33, i37, i38, j, i11, y0eVar);
                                rkfVar = rkfVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i21 = i2;
                                    y0eVar3 = y0eVar;
                                    i23 = i9;
                                    i22 = h;
                                    rkfVar2 = rkfVar;
                                    obj4 = obj2;
                                    i24 = i11;
                                    i25 = i8;
                                    i26 = i4;
                                    i27 = i18;
                                }
                            }
                        }
                        i27 = i18;
                    }
                }
                if (i8 == i3 && i3 != 0) {
                    i21 = i2;
                    i22 = i10;
                    i25 = i8;
                } else {
                    bArr4 = bArr;
                    y0eVar3 = y0eVar;
                    i21 = i2;
                    i23 = i9;
                    rkfVar2 = rkfVar;
                    i24 = i11;
                    i25 = i8;
                    i26 = i4;
                    i22 = duf.c(i8, bArr4, i10, i2, B(obj2), y0eVar);
                    obj4 = obj2;
                }
            } else {
                i4 = i26;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                rkfVar = rkfVar2;
                obj2 = obj4;
            }
        }
        int i53 = i4;
        if (i53 != 1048575) {
            unsafe.putInt(obj2, i53, i27);
        }
        for (int i54 = rkfVar.h; i54 < rkfVar.i; i54++) {
            int i55 = rkfVar.g[i54];
            int i56 = iArr[i55];
            Object l = jqf.l(obj2, rkfVar.y(i55) & 1048575);
            if (l != null && rkfVar.w(i55) != null) {
                rkfVar.m.getClass();
                bjf bjfVar = (bjf) l;
                if (rkfVar.t(i55) != null) {
                    nhc.g();
                    return i5;
                }
                throw new NoSuchMethodError();
            }
        }
        if (i3 == 0) {
            if (i22 != i21) {
                throw new IOException("Failed to parse the message.");
            }
        } else if (i22 > i21 || i25 != i3) {
            throw new IOException("Failed to parse the message.");
        }
        return i22;
    }

    public final xmf m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        xmf xmfVar = (xmf) objArr[i2];
        if (xmfVar != null) {
            return xmfVar;
        }
        xmf a = fmf.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        bjf bjfVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((bjf) object).a) {
            bjf bjfVar2 = bjf.b;
            if (bjfVar2.isEmpty()) {
                bjfVar = new bjf();
            } else {
                ?? linkedHashMap = new LinkedHashMap(bjfVar2);
                linkedHashMap.a = true;
                bjfVar = linkedHashMap;
            }
            jjf.a(bjfVar, object);
            unsafe.putObject(obj, j, bjfVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(odf odfVar, odf odfVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, odfVar2)) {
            Object l = jqf.l(odfVar, y);
            Object l2 = jqf.l(odfVar2, y);
            if (l != null && l2 != null) {
                jqf.d(y, odfVar, hef.b(l, l2));
                u(odfVar, i);
            } else if (l2 != null) {
                jqf.d(y, odfVar, l2);
                u(odfVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (jqf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rkf.r(int, java.lang.Object):boolean");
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

    public final void u(odf odfVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        jqf.c(j, odfVar, jqf.b(j, odfVar) | (1 << (i2 >>> 20)));
    }

    public final void v(odf odfVar, odf odfVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, odfVar2)) {
            if (q(i2, i, odfVar)) {
                obj = jqf.l(odfVar, j);
            } else {
                obj = null;
            }
            Object l = jqf.l(odfVar2, j);
            if (obj != null && l != null) {
                jqf.d(j, odfVar, hef.b(obj, l));
                jqf.c(iArr[i + 2] & 1048575, odfVar, i2);
            } else if (l != null) {
                jqf.d(j, odfVar, l);
                jqf.c(iArr[i + 2] & 1048575, odfVar, i2);
            }
        }
    }

    public final cte w(int i) {
        return (cte) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(odf odfVar, odf odfVar2, int i) {
        if (r(i, odfVar) == r(i, odfVar2)) {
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
        return ((odf) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        mpf mpfVar;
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
        mpf mpfVar2 = this.l;
        jjf jjfVar = this.m;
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
                if (i12 >= zbf.b.a && i12 <= zbf.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = mke.i(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = mke.i(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = jqf.g(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = m9f.n(i14, jqf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = jqf.b(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = m9f.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = m9f.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = mke.i(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = jqf.l(obj, j);
                            if (l instanceof t8f) {
                                n2 = m9f.i(i14, (t8f) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = m9f.t(i14 << 3);
                                o3 = m9f.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = fnf.a(i14, jqf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = m9f.i(i14, (t8f) jqf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = m9f.s(i14, jqf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = jqf.b(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = mke.i(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = mke.i(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = m9f.u(i14, jqf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = m9f.q(i14, jqf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = m9f.h(i14, (r3f) jqf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = fnf.C(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = fnf.z(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) jqf.l(obj, j);
                        Class cls = fnf.a;
                        if (list.size() != 0) {
                            n2 = mke.k(i14, list.size(), fnf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) jqf.l(obj, j);
                        Class cls2 = fnf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = mke.k(i14, size, fnf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) jqf.l(obj, j);
                        Class cls3 = fnf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = mke.k(i14, size2, fnf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = fnf.C(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = fnf.z(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = fnf.a;
                        int size3 = ((List) jqf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (m9f.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = fnf.j(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = fnf.b(i14, (List) jqf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = fnf.o(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) jqf.l(obj, j);
                        Class cls5 = fnf.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = mke.k(i14, size4, fnf.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) jqf.l(obj, j);
                        Class cls6 = fnf.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = mke.k(i14, size5, fnf.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = fnf.z(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = fnf.C(i14, (List) jqf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) jqf.l(obj, j);
                        Class cls7 = fnf.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = mke.k(i14, size6, fnf.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) jqf.l(obj, j);
                        Class cls8 = fnf.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = mke.k(i14, size7, fnf.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = fnf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = mke.j(D, m9f.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = fnf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = mke.j(A, m9f.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = fnf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = mke.j(c, m9f.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = fnf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = mke.j(k, m9f.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = fnf.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = mke.j(t5, m9f.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = fnf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = mke.j(D2, m9f.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = fnf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = mke.j(A2, m9f.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = fnf.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = mke.j(size8, m9f.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = fnf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = mke.j(v, m9f.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = fnf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = mke.j(r, m9f.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = fnf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = mke.j(A3, m9f.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = fnf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = mke.j(D3, m9f.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = fnf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = mke.j(x, m9f.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = fnf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = mke.j(p, m9f.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) jqf.l(obj, j);
                        xmf m = m(i10);
                        Class cls10 = fnf.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = m9f.h(i14, (r3f) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = jqf.l(obj, j);
                        Object t6 = t(i10);
                        jjfVar.getClass();
                        jjf.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = mke.i(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = mke.i(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = mke.i(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = jqf.l(obj, j);
                            if (l3 instanceof t8f) {
                                n2 = m9f.i(i14, (t8f) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = m9f.t(i14 << 3);
                                o3 = m9f.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = fnf.a(i14, jqf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.i(i14, (t8f) jqf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = m9f.t(i14 << 3);
                            o3 = m9f.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = mke.i(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = mke.i(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = m9f.h(i14, (r3f) jqf.l(obj, j), m(i10));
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
            mpfVar2.getClass();
            return ((odf) obj).zzb.d() + i11;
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
                mpfVar = mpfVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                mpfVar = mpfVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = mke.i(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = mke.i(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = m9f.o(unsafe.getLong(obj, j2)) + m9f.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = m9f.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = m9f.p(unsafe.getInt(obj, j2)) + m9f.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = m9f.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = m9f.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = mke.i(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof t8f) {
                            i3 = m9f.i(i22, (t8f) object);
                            i20 += i3;
                        } else {
                            t = m9f.t(i22 << 3);
                            f = m9f.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = fnf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = m9f.i(i22, (t8f) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = m9f.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = m9f.t(i22 << 3);
                        f = m9f.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = mke.i(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = mke.i(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = m9f.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = m9f.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = m9f.h(i22, (r3f) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = fnf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = fnf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = fnf.a;
                    if (list9.size() != 0) {
                        i3 = mke.k(i22, list9.size(), fnf.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = fnf.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = mke.k(i22, size10, fnf.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = fnf.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = mke.k(i22, size11, fnf.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = fnf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = fnf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = fnf.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (m9f.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = fnf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = fnf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = fnf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = fnf.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = mke.k(i22, size13, fnf.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = fnf.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = mke.k(i22, size14, fnf.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = fnf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = fnf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = fnf.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = mke.k(i22, size15, fnf.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = fnf.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = mke.k(i22, size16, fnf.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = fnf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = mke.j(D4, m9f.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = fnf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = mke.j(A5, m9f.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = fnf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = mke.j(c2, m9f.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = fnf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = mke.j(k2, m9f.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = fnf.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = mke.j(t7, m9f.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = fnf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = mke.j(D5, m9f.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = fnf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = mke.j(A6, m9f.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = fnf.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = mke.j(size17, m9f.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = fnf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = mke.j(v2, m9f.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = fnf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = mke.j(r2, m9f.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = fnf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = mke.j(A7, m9f.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = fnf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = mke.j(D6, m9f.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = fnf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = mke.j(x2, m9f.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = fnf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = mke.j(p2, m9f.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    xmf m2 = m(i19);
                    Class cls20 = fnf.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += m9f.h(i22, (r3f) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    jjfVar.getClass();
                    jjf.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = mke.i(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = mke.i(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = m9f.o(A(j2, obj)) + m9f.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = m9f.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = m9f.t(i22 << 3);
                        f = m9f.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = m9f.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = m9f.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = mke.i(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof t8f) {
                            i5 = m9f.i(i22, (t8f) object3);
                            i20 += i5;
                        } else {
                            t3 = m9f.t(i22 << 3);
                            f2 = m9f.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = fnf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = m9f.i(i22, (t8f) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = m9f.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = m9f.t(i22 << 3);
                        f2 = m9f.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = mke.i(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = mke.i(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = m9f.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = m9f.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = m9f.h(i22, (r3f) unsafe.getObject(obj, j2), m(i19));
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
            mpfVar2 = mpfVar;
        }
        mpfVar2.getClass();
        return ((odf) obj).zzb.d() + i20;
    }
}
