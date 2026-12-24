package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class enf implements kpf {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final e6f e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final hof j;
    public final njf k;
    public final zrf l;
    public final wlf m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public enf(int[] iArr, Object[] objArr, int i, int i2, e6f e6fVar, boolean z, int[] iArr2, int i3, int i4, hof hofVar, njf njfVar, zrf zrfVar, kdf kdfVar, wlf wlfVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = hofVar;
        this.k = njfVar;
        this.l = zrfVar;
        this.e = e6fVar;
        this.m = wlfVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) wsf.l(obj, j)).longValue();
    }

    public static dsf B(Object obj) {
        bgf bgfVar = (bgf) obj;
        dsf dsfVar = bgfVar.zzb;
        if (dsfVar == dsf.f) {
            dsf b = dsf.b();
            bgfVar.zzb = b;
            return b;
        }
        return dsfVar;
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
            jr4.h(y50.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.enf l(defpackage.fpf r33, defpackage.hof r34, defpackage.njf r35, defpackage.zrf r36, defpackage.kdf r37, defpackage.wlf r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.l(fpf, hof, njf, zrf, kdf, wlf):enf");
    }

    public static void n(int i, Object obj, hee heeVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            zbf zbfVar = (zbf) heeVar.b;
            zbfVar.c(i, 2);
            byte[] bArr = zbfVar.b;
            int i2 = zbfVar.d;
            try {
                int t = zbf.t(str.length() * 3);
                int t2 = zbf.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    zbfVar.d = i3;
                    int b = etf.a.b(str, bArr, i3, zbfVar.e());
                    zbfVar.d = i2;
                    zbfVar.g((b - i2) - t2);
                    zbfVar.d = b;
                    return;
                }
                zbfVar.g(etf.a(str));
                zbfVar.d = etf.a.b(str, bArr, zbfVar.d, zbfVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new acf(e);
            } catch (ntf e2) {
                zbfVar.d = i2;
                zbf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(ugf.a);
                try {
                    zbfVar.g(bytes.length);
                    zbfVar.k(bytes, 0, bytes.length);
                    return;
                } catch (acf e3) {
                    throw e3;
                } catch (IndexOutOfBoundsException e4) {
                    throw new acf(e4);
                }
            }
        }
        heeVar.h(i, (gbf) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) wsf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.a(java.lang.Object):boolean");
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
            Object l = wsf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((olf) l).a = false;
                wsf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((bgf) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, m3e m3eVar) {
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
        enf enfVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        m3e m3eVar2 = m3eVar;
        if (enfVar.f) {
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
                        i22 = qwf.d(i23, bArr2, i22, m3eVar2);
                        i23 = m3eVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = enfVar.d;
                    int i28 = enfVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = enfVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = enfVar.s(i25, 0);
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
                        int[] iArr = enfVar.a;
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
                                        wsf.c.m(obj5, j, Double.longBitsToDouble(qwf.j(i24, bArr2)));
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
                                        wsf.c.n(obj5, j, Float.intBitsToFloat(qwf.a(i24, bArr2)));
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
                                        i11 = qwf.i(bArr2, i24, m3eVar2);
                                        unsafe.putLong(obj5, j, m3eVar2.b);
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
                                        int h = qwf.h(bArr2, i24, m3eVar2);
                                        unsafe.putInt(obj5, j, m3eVar2.a);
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
                                        unsafe.putLong(obj5, j, qwf.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, qwf.a(i24, bArr2));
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
                                        i17 = qwf.i(bArr2, i24, m3eVar2);
                                        if (m3eVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        wsf.c.o(obj5, j, z);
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
                                            i17 = qwf.k(bArr2, i24, m3eVar2);
                                        } else {
                                            i17 = qwf.l(bArr2, i24, m3eVar2);
                                        }
                                        unsafe.putObject(obj5, j, m3eVar2.c);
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
                                        i17 = qwf.g(enfVar.m(i30), bArr2, i24, i16, m3eVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = m3eVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, ugf.b(object, obj6));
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
                                        i17 = qwf.m(bArr2, i24, m3eVar2);
                                        unsafe.putObject(obj5, j, m3eVar2.c);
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
                                        i17 = qwf.h(bArr2, i24, m3eVar2);
                                        unsafe.putInt(obj5, j, m3eVar2.a);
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
                                        i17 = qwf.h(bArr2, i24, m3eVar2);
                                        unsafe.putInt(obj5, j, axf.a(m3eVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = qwf.i(bArr2, i24, m3eVar2);
                                        long j2 = m3eVar2.b;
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
                                    yhf yhfVar = (yhf) unsafe.getObject(obj7, j);
                                    if (!yhfVar.zza()) {
                                        int size = yhfVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        yhfVar = yhfVar.zza(i14);
                                        unsafe.putObject(obj7, j, yhfVar);
                                    }
                                    i17 = qwf.e(enfVar.m(i30), i33, bArr2, i24, i16, yhfVar, m3eVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    m3eVar2 = m3eVar;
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
                                    i15 = enfVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, m3eVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        m3eVar2 = m3eVar;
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
                                            enfVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = enfVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, m3eVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            enfVar = this;
                                            m3eVar2 = m3eVar;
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
                    m3eVar2 = m3eVar;
                    i17 = qwf.c(i5, bArr, i7, i2, B(obj2), m3eVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    enfVar = this;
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
            j(obj5, bArr, i, i16, 0, m3eVar);
        }
    }

    @Override
    public final void d(Object obj, hee heeVar) {
        int i;
        int i2;
        int i3;
        int i4;
        heeVar.getClass();
        zbf zbfVar = (zbf) heeVar.b;
        boolean z = this.f;
        zrf zrfVar = this.l;
        wlf wlfVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(wsf.c.t(y & 1048575, obj));
                            zbfVar.c(i8, 1);
                            zbfVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(wsf.c.r(y & 1048575, obj));
                            zbfVar.c(i8, 5);
                            zbfVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = wsf.g(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = wsf.g(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = wsf.g(y & 1048575, obj);
                            zbfVar.c(i8, 1);
                            zbfVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 5);
                            zbfVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = wsf.c.q(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, wsf.l(obj, y & 1048575), heeVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            heeVar.g(i8, wsf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            heeVar.h(i8, (gbf) wsf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 5);
                            zbfVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = wsf.g(y & 1048575, obj);
                            zbfVar.c(i8, 1);
                            zbfVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = wsf.b(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = wsf.g(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            heeVar.i(i8, wsf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        spf.g(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 19:
                        spf.n(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 20:
                        spf.q(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 21:
                        spf.s(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 22:
                        spf.B(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 23:
                        spf.w(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 24:
                        spf.G(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 25:
                        spf.J(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 26:
                        spf.e(i8, (List) wsf.l(obj, y & 1048575), heeVar);
                        break;
                    case 27:
                        spf.f(i8, (List) wsf.l(obj, y & 1048575), heeVar, m(i7));
                        break;
                    case 28:
                        spf.l(i8, (List) wsf.l(obj, y & 1048575), heeVar);
                        break;
                    case 29:
                        spf.E(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 30:
                        spf.I(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 31:
                        spf.H(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 32:
                        spf.y(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 33:
                        spf.F(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 34:
                        spf.u(i8, (List) wsf.l(obj, y & 1048575), heeVar, false);
                        break;
                    case 35:
                        spf.g(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 36:
                        spf.n(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 37:
                        spf.q(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 38:
                        spf.s(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 39:
                        spf.B(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 40:
                        spf.w(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 41:
                        spf.G(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 42:
                        spf.J(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 43:
                        spf.E(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 44:
                        spf.I(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 45:
                        spf.H(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 46:
                        spf.y(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 47:
                        spf.F(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 48:
                        spf.u(i8, (List) wsf.l(obj, y & 1048575), heeVar, true);
                        break;
                    case 49:
                        spf.m(i8, (List) wsf.l(obj, y & 1048575), heeVar, m(i7));
                        break;
                    case 50:
                        if (wsf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            wlfVar.getClass();
                            if (t != null) {
                                w5c.o();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) wsf.l(obj, y & 1048575)).doubleValue());
                            zbfVar.c(i8, 1);
                            zbfVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) wsf.l(obj, y & 1048575)).floatValue());
                            zbfVar.c(i8, 5);
                            zbfVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            zbfVar.c(i8, 1);
                            zbfVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            zbfVar.c(i8, 5);
                            zbfVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) wsf.l(obj, y & 1048575)).booleanValue();
                            zbfVar.c(i8, 0);
                            zbfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, wsf.l(obj, y & 1048575), heeVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            heeVar.g(i8, wsf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            heeVar.h(i8, (gbf) wsf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            zbfVar.c(i8, 5);
                            zbfVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            zbfVar.c(i8, 1);
                            zbfVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            zbfVar.c(i8, 0);
                            zbfVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            heeVar.i(i8, wsf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zrfVar.getClass();
            ((bgf) obj).zzb.c(heeVar);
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
            zrf zrfVar2 = zrfVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(wsf.c.t(j, obj));
                        i3 = 1;
                        zbfVar.c(i12, 1);
                        zbfVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(wsf.c.r(j, obj));
                        zbfVar.c(i12, 5);
                        zbfVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        zbfVar.c(i12, 1);
                        zbfVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 5);
                        zbfVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = wsf.c.q(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), heeVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        heeVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        heeVar.h(i12, (gbf) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 5);
                        zbfVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        zbfVar.c(i12, 1);
                        zbfVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        zbfVar.c(i12, 0);
                        zbfVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        heeVar.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    spf.g(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 19:
                    spf.n(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 20:
                    spf.q(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 21:
                    spf.s(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 22:
                    spf.B(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 23:
                    spf.w(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 24:
                    spf.G(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 25:
                    spf.J(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 26:
                    spf.e(iArr[i9], (List) unsafe.getObject(obj, j), heeVar);
                    i3 = 1;
                    break;
                case 27:
                    spf.f(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    spf.l(iArr[i9], (List) unsafe.getObject(obj, j), heeVar);
                    i3 = 1;
                    break;
                case 29:
                    spf.E(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 30:
                    spf.I(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 31:
                    spf.H(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 32:
                    spf.y(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 33:
                    spf.F(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 34:
                    spf.u(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    spf.g(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    spf.n(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    spf.q(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    spf.s(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    spf.B(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    spf.w(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    spf.G(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    spf.J(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    spf.E(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    spf.I(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    spf.H(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    spf.y(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    spf.F(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    spf.u(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, true);
                    i3 = i4;
                    break;
                case 49:
                    spf.m(iArr[i9], (List) unsafe.getObject(obj, j), heeVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        wlfVar.getClass();
                        if (t2 != null) {
                            w5c.o();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) wsf.l(obj, j)).doubleValue());
                        zbfVar.c(i12, 1);
                        zbfVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) wsf.l(obj, j)).floatValue());
                        zbfVar.c(i12, 5);
                        zbfVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        zbfVar.c(i12, 1);
                        zbfVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        zbfVar.c(i12, 5);
                        zbfVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) wsf.l(obj, j)).booleanValue();
                        zbfVar.c(i12, 0);
                        zbfVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), heeVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        heeVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        heeVar.h(i12, (gbf) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        zbfVar.c(i12, 5);
                        zbfVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        zbfVar.c(i12, i15);
                        zbfVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        zbfVar.c(i12, 0);
                        zbfVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        heeVar.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            zrfVar = zrfVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        zrfVar.getClass();
        ((bgf) obj).zzb.c(heeVar);
    }

    @Override
    public final void e(bgf bgfVar, bgf bgfVar2) {
        bgf bgfVar3;
        bgfVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            mvc mvcVar = wsf.c;
                            mvcVar.m(bgfVar3, j, mvcVar.t(j, bgfVar2));
                            u(bgfVar3, i);
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 1:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            mvc mvcVar2 = wsf.c;
                            mvcVar2.n(bgfVar3, j, mvcVar2.r(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 2:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c.a.putLong(bgfVar3, j, wsf.g(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 3:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c.a.putLong(bgfVar3, j, wsf.g(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 4:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 5:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c.a.putLong(bgfVar3, j, wsf.g(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 6:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 7:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            mvc mvcVar3 = wsf.c;
                            mvcVar3.o(bgfVar3, j, mvcVar3.q(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 8:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.d(j, bgfVar3, wsf.l(bgfVar2, j));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 9:
                        bgfVar3 = bgfVar;
                        p(bgfVar3, bgfVar2, i);
                        continue;
                        i += 3;
                        bgfVar = bgfVar3;
                    case 10:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.d(j, bgfVar3, wsf.l(bgfVar2, j));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 11:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 12:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 13:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 14:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c.a.putLong(bgfVar3, j, wsf.g(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 15:
                        bgfVar3 = bgfVar;
                        if (r(i, bgfVar2)) {
                            wsf.c(j, bgfVar3, wsf.b(j, bgfVar2));
                            u(bgfVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bgfVar = bgfVar3;
                    case 16:
                        if (r(i, bgfVar2)) {
                            bgfVar3 = bgfVar;
                            wsf.c.a.putLong(bgfVar3, j, wsf.g(j, bgfVar2));
                            u(bgfVar3, i);
                            continue;
                            i += 3;
                            bgfVar = bgfVar3;
                        }
                        break;
                    case 17:
                        p(bgfVar, bgfVar2, i);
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
                        this.k.a(bgfVar, bgfVar2, j);
                        break;
                    case 50:
                        Class cls = spf.a;
                        Object l = wsf.l(bgfVar, j);
                        Object l2 = wsf.l(bgfVar2, j);
                        this.m.getClass();
                        wsf.d(j, bgfVar, wlf.a(l, l2));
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
                        if (q(i2, i, bgfVar2)) {
                            wsf.d(j, bgfVar, wsf.l(bgfVar2, j));
                            wsf.c(iArr[i + 2] & 1048575, bgfVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(bgfVar, bgfVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, bgfVar2)) {
                            wsf.d(j, bgfVar, wsf.l(bgfVar2, j));
                            wsf.c(iArr[i + 2] & 1048575, bgfVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(bgfVar, bgfVar2, i);
                        break;
                }
                bgfVar3 = bgfVar;
                i += 3;
                bgfVar = bgfVar3;
            } else {
                spf.h(this.l, bgfVar, bgfVar2);
                return;
            }
        }
    }

    @Override
    public final boolean f(defpackage.bgf r12, defpackage.bgf r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.f(bgf, bgf):boolean");
    }

    @Override
    public final int g(defpackage.bgf r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.g(bgf):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, m3e m3eVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(qwf.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(qwf.a(i10, bArr))));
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
                i11 = qwf.i(bArr, i, m3eVar);
                unsafe.putObject(obj, j, Long.valueOf(m3eVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = qwf.h(bArr, i, m3eVar);
                unsafe.putObject(obj, j, Integer.valueOf(m3eVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(qwf.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(qwf.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = qwf.i(bArr, i, m3eVar);
                if (m3eVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = qwf.h(bArr, i, m3eVar);
                int i12 = m3eVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!etf.a.c(h, h + i12, bArr)) {
                            throw thf.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, ugf.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = qwf.g(m(i8), bArr, i, i2, m3eVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = m3eVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, ugf.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = qwf.m(bArr, i, m3eVar);
                unsafe.putObject(obj, j, m3eVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = qwf.h(bArr, i, m3eVar);
                int i13 = m3eVar.a;
                rve w = w(i8);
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
                i11 = qwf.h(bArr, i, m3eVar);
                unsafe.putObject(obj, j, Integer.valueOf(axf.a(m3eVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = qwf.i(bArr, i, m3eVar);
                long j3 = m3eVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = qwf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, m3eVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = m3eVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, ugf.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.m3e r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, m3e):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, m3e m3eVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        enf enfVar;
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
        m3e m3eVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        enf enfVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        m3e m3eVar3 = m3eVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = enfVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = qwf.d(i28, bArr4, i27, m3eVar3);
                    i28 = m3eVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = enfVar2.d;
                int i34 = enfVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : enfVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = enfVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    wsf.c.m(obj4, j, Double.longBitsToDouble(qwf.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    wsf.c.n(obj4, j, Float.intBitsToFloat(qwf.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = qwf.i(bArr, i14, m3eVar2);
                                    unsafe2.putLong(obj4, j, m3eVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = qwf.h(bArr, i14, m3eVar2);
                                    unsafe2.putInt(obj4, j, m3eVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, qwf.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, qwf.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = qwf.i(bArr2, i15, m3eVar2);
                                    wsf.c.o(obj4, j, m3eVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = qwf.k(bArr2, i15, m3eVar2);
                                    } else {
                                        i21 = qwf.l(bArr2, i15, m3eVar2);
                                    }
                                    unsafe2.putObject(obj4, j, m3eVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = qwf.g(enfVar2.m(i11), bArr3, i15, i16, m3eVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, m3eVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, ugf.b(unsafe2.getObject(obj4, j), m3eVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = qwf.m(bArr3, i15, m3eVar2);
                                    unsafe2.putObject(obj4, j, m3eVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = qwf.h(bArr3, i15, m3eVar2);
                                    int i46 = m3eVar2.a;
                                    rve w = enfVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        m3eVar3 = m3eVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        m3eVar3 = m3eVar2;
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
                                    enfVar = enfVar2;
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
                                m3eVar2 = m3eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = qwf.h(bArr3, i15, m3eVar2);
                                    unsafe2.putInt(obj4, j, axf.a(m3eVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    m3eVar3 = m3eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    enfVar = enfVar2;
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
                                    int i47 = qwf.i(bArr, i15, m3eVar);
                                    int i48 = i7;
                                    long j2 = m3eVar.b;
                                    m3eVar2 = m3eVar;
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
                                    m3eVar3 = m3eVar2;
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
                                    enfVar = enfVar2;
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
                                    i21 = qwf.f(enfVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, m3eVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, m3eVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, ugf.b(unsafe3.getObject(obj4, j), m3eVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    m3eVar3 = m3eVar;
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
                                    enfVar = enfVar2;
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
                                enfVar = enfVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        m3e m3eVar4 = m3eVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                yhf yhfVar = (yhf) unsafe3.getObject(obj4, j);
                                if (!yhfVar.zza()) {
                                    int size = yhfVar.size();
                                    yhfVar = yhfVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, yhfVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                m3eVar3 = m3eVar;
                                i21 = qwf.e(enfVar2.m(i11), i8, bArr, i29, i2, yhfVar, m3eVar4);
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
                                enfVar = enfVar2;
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
                            h = enfVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, m3eVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                enfVar = enfVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                m3eVar3 = m3eVar;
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
                                    enfVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                enfVar = enfVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = enfVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, m3eVar);
                                enfVar = enfVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    m3eVar3 = m3eVar;
                                    i22 = i9;
                                    i21 = h;
                                    enfVar2 = enfVar;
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
                    m3eVar3 = m3eVar;
                    i20 = i2;
                    i22 = i9;
                    enfVar2 = enfVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = qwf.c(i8, bArr4, i10, i2, B(obj2), m3eVar);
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
                enfVar = enfVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = enfVar.h; i52 < enfVar.i; i52++) {
            int i53 = enfVar.g[i52];
            int i54 = iArr[i53];
            Object l = wsf.l(obj2, enfVar.y(i53) & 1048575);
            if (l != null && enfVar.w(i53) != null) {
                enfVar.m.getClass();
                olf olfVar = (olf) l;
                if (enfVar.t(i53) != null) {
                    w5c.o();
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

    public final kpf m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        kpf kpfVar = (kpf) objArr[i2];
        if (kpfVar != null) {
            return kpfVar;
        }
        kpf a = sof.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        olf olfVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((olf) object).a) {
            olf olfVar2 = olf.b;
            if (olfVar2.isEmpty()) {
                olfVar = new olf();
            } else {
                ?? linkedHashMap = new LinkedHashMap(olfVar2);
                linkedHashMap.a = true;
                olfVar = linkedHashMap;
            }
            wlf.a(olfVar, object);
            unsafe.putObject(obj, j, olfVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(bgf bgfVar, bgf bgfVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, bgfVar2)) {
            Object l = wsf.l(bgfVar, y);
            Object l2 = wsf.l(bgfVar2, y);
            if (l != null && l2 != null) {
                wsf.d(y, bgfVar, ugf.b(l, l2));
                u(bgfVar, i);
            } else if (l2 != null) {
                wsf.d(y, bgfVar, l2);
                u(bgfVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (wsf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enf.r(int, java.lang.Object):boolean");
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

    public final void u(bgf bgfVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        wsf.c(j, bgfVar, wsf.b(j, bgfVar) | (1 << (i2 >>> 20)));
    }

    public final void v(bgf bgfVar, bgf bgfVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, bgfVar2)) {
            if (q(i2, i, bgfVar)) {
                obj = wsf.l(bgfVar, j);
            } else {
                obj = null;
            }
            Object l = wsf.l(bgfVar2, j);
            if (obj != null && l != null) {
                wsf.d(j, bgfVar, ugf.b(obj, l));
                wsf.c(iArr[i + 2] & 1048575, bgfVar, i2);
            } else if (l != null) {
                wsf.d(j, bgfVar, l);
                wsf.c(iArr[i + 2] & 1048575, bgfVar, i2);
            }
        }
    }

    public final rve w(int i) {
        return (rve) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(bgf bgfVar, bgf bgfVar2, int i) {
        if (r(i, bgfVar) == r(i, bgfVar2)) {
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
        return ((bgf) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        zrf zrfVar;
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
        zrf zrfVar2 = this.l;
        wlf wlfVar = this.m;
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
                if (i12 >= mef.b.a && i12 <= mef.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = ide.k(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = ide.k(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = wsf.g(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = zbf.n(i14, wsf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = wsf.b(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = zbf.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = zbf.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = ide.k(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = wsf.l(obj, j);
                            if (l instanceof gbf) {
                                n2 = zbf.i(i14, (gbf) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = zbf.t(i14 << 3);
                                o3 = zbf.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = spf.a(i14, wsf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = zbf.i(i14, (gbf) wsf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = zbf.s(i14, wsf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = wsf.b(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = ide.k(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = ide.k(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = zbf.u(i14, wsf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = zbf.q(i14, wsf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = zbf.h(i14, (e6f) wsf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = spf.C(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = spf.z(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) wsf.l(obj, j);
                        Class cls = spf.a;
                        if (list.size() != 0) {
                            n2 = ide.m(i14, list.size(), spf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) wsf.l(obj, j);
                        Class cls2 = spf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = ide.m(i14, size, spf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) wsf.l(obj, j);
                        Class cls3 = spf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = ide.m(i14, size2, spf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = spf.C(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = spf.z(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = spf.a;
                        int size3 = ((List) wsf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (zbf.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = spf.j(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = spf.b(i14, (List) wsf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = spf.o(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) wsf.l(obj, j);
                        Class cls5 = spf.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = ide.m(i14, size4, spf.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) wsf.l(obj, j);
                        Class cls6 = spf.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = ide.m(i14, size5, spf.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = spf.z(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = spf.C(i14, (List) wsf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) wsf.l(obj, j);
                        Class cls7 = spf.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = ide.m(i14, size6, spf.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) wsf.l(obj, j);
                        Class cls8 = spf.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = ide.m(i14, size7, spf.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = spf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = ide.l(D, zbf.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = spf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = ide.l(A, zbf.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = spf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = ide.l(c, zbf.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = spf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = ide.l(k, zbf.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = spf.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = ide.l(t5, zbf.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = spf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = ide.l(D2, zbf.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = spf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = ide.l(A2, zbf.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = spf.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = ide.l(size8, zbf.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = spf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = ide.l(v, zbf.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = spf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = ide.l(r, zbf.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = spf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = ide.l(A3, zbf.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = spf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = ide.l(D3, zbf.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = spf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = ide.l(x, zbf.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = spf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = ide.l(p, zbf.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) wsf.l(obj, j);
                        kpf m = m(i10);
                        Class cls10 = spf.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = zbf.h(i14, (e6f) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = wsf.l(obj, j);
                        Object t6 = t(i10);
                        wlfVar.getClass();
                        wlf.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = ide.k(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = ide.k(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = ide.k(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = wsf.l(obj, j);
                            if (l3 instanceof gbf) {
                                n2 = zbf.i(i14, (gbf) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = zbf.t(i14 << 3);
                                o3 = zbf.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = spf.a(i14, wsf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.i(i14, (gbf) wsf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = zbf.t(i14 << 3);
                            o3 = zbf.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = ide.k(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = ide.k(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = zbf.h(i14, (e6f) wsf.l(obj, j), m(i10));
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
            zrfVar2.getClass();
            return ((bgf) obj).zzb.d() + i11;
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
                zrfVar = zrfVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                zrfVar = zrfVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ide.k(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ide.k(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zbf.o(unsafe.getLong(obj, j2)) + zbf.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zbf.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zbf.p(unsafe.getInt(obj, j2)) + zbf.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zbf.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zbf.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = ide.k(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof gbf) {
                            i3 = zbf.i(i22, (gbf) object);
                            i20 += i3;
                        } else {
                            t = zbf.t(i22 << 3);
                            f = zbf.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = spf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = zbf.i(i22, (gbf) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = zbf.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = zbf.t(i22 << 3);
                        f = zbf.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = ide.k(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = ide.k(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = zbf.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = zbf.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = zbf.h(i22, (e6f) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = spf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = spf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = spf.a;
                    if (list9.size() != 0) {
                        i3 = ide.m(i22, list9.size(), spf.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = spf.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = ide.m(i22, size10, spf.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = spf.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = ide.m(i22, size11, spf.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = spf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = spf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = spf.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (zbf.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = spf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = spf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = spf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = spf.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = ide.m(i22, size13, spf.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = spf.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = ide.m(i22, size14, spf.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = spf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = spf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = spf.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = ide.m(i22, size15, spf.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = spf.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = ide.m(i22, size16, spf.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = spf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = ide.l(D4, zbf.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = spf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = ide.l(A5, zbf.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = spf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = ide.l(c2, zbf.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = spf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = ide.l(k2, zbf.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = spf.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = ide.l(t7, zbf.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = spf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = ide.l(D5, zbf.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = spf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = ide.l(A6, zbf.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = spf.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = ide.l(size17, zbf.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = spf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = ide.l(v2, zbf.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = spf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = ide.l(r2, zbf.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = spf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = ide.l(A7, zbf.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = spf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = ide.l(D6, zbf.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = spf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = ide.l(x2, zbf.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = spf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = ide.l(p2, zbf.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    kpf m2 = m(i19);
                    Class cls20 = spf.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += zbf.h(i22, (e6f) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    wlfVar.getClass();
                    wlf.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = ide.k(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = ide.k(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = zbf.o(A(j2, obj)) + zbf.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = zbf.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = zbf.t(i22 << 3);
                        f = zbf.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = zbf.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = zbf.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = ide.k(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof gbf) {
                            i5 = zbf.i(i22, (gbf) object3);
                            i20 += i5;
                        } else {
                            t3 = zbf.t(i22 << 3);
                            f2 = zbf.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = spf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = zbf.i(i22, (gbf) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = zbf.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = zbf.t(i22 << 3);
                        f2 = zbf.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = ide.k(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = ide.k(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = zbf.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = zbf.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = zbf.h(i22, (e6f) unsafe.getObject(obj, j2), m(i19));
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
            zrfVar2 = zrfVar;
        }
        zrfVar2.getClass();
        return ((bgf) obj).zzb.d() + i20;
    }
}
