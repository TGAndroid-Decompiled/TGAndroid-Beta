package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class swh implements zyh {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final rfh e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final vxh j;
    public final ath k;
    public final o1i l;
    public final jvh m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public swh(int[] iArr, Object[] objArr, int i, int i2, rfh rfhVar, boolean z, int[] iArr2, int i3, int i4, vxh vxhVar, ath athVar, o1i o1iVar, xmh xmhVar, jvh jvhVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = vxhVar;
        this.k = athVar;
        this.l = o1iVar;
        this.e = rfhVar;
        this.m = jvhVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) k2i.l(obj, j)).longValue();
    }

    public static r1i B(Object obj) {
        oph ophVar = (oph) obj;
        r1i r1iVar = ophVar.zzb;
        if (r1iVar == r1i.f) {
            r1i b = r1i.b();
            ophVar.zzb = b;
            return b;
        }
        return r1iVar;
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
            fn4.g(h50.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.swh l(defpackage.tyh r33, defpackage.vxh r34, defpackage.ath r35, defpackage.o1i r36, defpackage.xmh r37, defpackage.jvh r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.l(tyh, vxh, ath, o1i, xmh, jvh):swh");
    }

    public static void n(int i, Object obj, afe afeVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            mlh mlhVar = (mlh) afeVar.b;
            mlhVar.c(i, 2);
            byte[] bArr = mlhVar.b;
            int i2 = mlhVar.d;
            try {
                int t = mlh.t(str.length() * 3);
                int t2 = mlh.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    mlhVar.d = i3;
                    int b = s2i.a.b(str, bArr, i3, mlhVar.e());
                    mlhVar.d = i2;
                    mlhVar.g((b - i2) - t2);
                    mlhVar.d = b;
                    return;
                }
                mlhVar.g(s2i.a(str));
                mlhVar.d = s2i.a.b(str, bArr, mlhVar.d, mlhVar.e());
                return;
            } catch (b3i e) {
                mlhVar.d = i2;
                mlh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(hqh.a);
                try {
                    mlhVar.g(bytes.length);
                    mlhVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw new nlh(e2);
                } catch (nlh e3) {
                    throw e3;
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new nlh(e4);
            }
        }
        afeVar.i(i, (tkh) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) k2i.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.a(java.lang.Object):boolean");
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
            Object l = k2i.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((bvh) l).a = false;
                k2i.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((oph) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, bdg bdgVar) {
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
        swh swhVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        bdg bdgVar2 = bdgVar;
        if (swhVar.f) {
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
                        i22 = d8i.d(i23, bArr2, i22, bdgVar2);
                        i23 = bdgVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = swhVar.d;
                    int i28 = swhVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = swhVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = swhVar.s(i25, 0);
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
                        int[] iArr = swhVar.a;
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
                                        k2i.c.m(obj5, j, Double.longBitsToDouble(d8i.j(i24, bArr2)));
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
                                        k2i.c.n(obj5, j, Float.intBitsToFloat(d8i.a(i24, bArr2)));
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
                                        i11 = d8i.i(bArr2, i24, bdgVar2);
                                        unsafe.putLong(obj5, j, bdgVar2.b);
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
                                        int h = d8i.h(bArr2, i24, bdgVar2);
                                        unsafe.putInt(obj5, j, bdgVar2.a);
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
                                        unsafe.putLong(obj5, j, d8i.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, d8i.a(i24, bArr2));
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
                                        i17 = d8i.i(bArr2, i24, bdgVar2);
                                        if (bdgVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        k2i.c.o(obj5, j, z);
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
                                            i17 = d8i.k(bArr2, i24, bdgVar2);
                                        } else {
                                            i17 = d8i.l(bArr2, i24, bdgVar2);
                                        }
                                        unsafe.putObject(obj5, j, bdgVar2.c);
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
                                        i17 = d8i.g(swhVar.m(i30), bArr2, i24, i16, bdgVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = bdgVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, hqh.b(object, obj6));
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
                                        i17 = d8i.m(bArr2, i24, bdgVar2);
                                        unsafe.putObject(obj5, j, bdgVar2.c);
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
                                        i17 = d8i.h(bArr2, i24, bdgVar2);
                                        unsafe.putInt(obj5, j, bdgVar2.a);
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
                                        i17 = d8i.h(bArr2, i24, bdgVar2);
                                        unsafe.putInt(obj5, j, n8i.a(bdgVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = d8i.i(bArr2, i24, bdgVar2);
                                        long j2 = bdgVar2.b;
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
                                    mrh mrhVar = (mrh) unsafe.getObject(obj7, j);
                                    if (!mrhVar.zza()) {
                                        int size = mrhVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        mrhVar = mrhVar.zza(i14);
                                        unsafe.putObject(obj7, j, mrhVar);
                                    }
                                    i17 = d8i.e(swhVar.m(i30), i33, bArr2, i24, i16, mrhVar, bdgVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    bdgVar2 = bdgVar;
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
                                    i15 = swhVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, bdgVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        bdgVar2 = bdgVar;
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
                                            swhVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = swhVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, bdgVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            swhVar = this;
                                            bdgVar2 = bdgVar;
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
                    bdgVar2 = bdgVar;
                    i17 = d8i.c(i5, bArr, i7, i2, B(obj2), bdgVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    swhVar = this;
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
            j(obj5, bArr, i, i16, 0, bdgVar);
        }
    }

    @Override
    public final void d(Object obj, afe afeVar) {
        int i;
        int i2;
        int i3;
        int i4;
        afeVar.getClass();
        mlh mlhVar = (mlh) afeVar.b;
        boolean z = this.f;
        o1i o1iVar = this.l;
        jvh jvhVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(k2i.c.t(y & 1048575, obj));
                            mlhVar.c(i8, 1);
                            mlhVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(k2i.c.r(y & 1048575, obj));
                            mlhVar.c(i8, 5);
                            mlhVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = k2i.g(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = k2i.g(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = k2i.g(y & 1048575, obj);
                            mlhVar.c(i8, 1);
                            mlhVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 5);
                            mlhVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = k2i.c.q(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, k2i.l(obj, y & 1048575), afeVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            afeVar.f(i8, k2i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            afeVar.i(i8, (tkh) k2i.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 5);
                            mlhVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = k2i.g(y & 1048575, obj);
                            mlhVar.c(i8, 1);
                            mlhVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = k2i.b(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = k2i.g(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            afeVar.l(i8, k2i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        hzh.g(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 19:
                        hzh.n(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 20:
                        hzh.q(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 21:
                        hzh.s(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 22:
                        hzh.B(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 23:
                        hzh.w(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 24:
                        hzh.G(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 25:
                        hzh.J(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 26:
                        hzh.e(i8, (List) k2i.l(obj, y & 1048575), afeVar);
                        break;
                    case 27:
                        hzh.f(i8, (List) k2i.l(obj, y & 1048575), afeVar, m(i7));
                        break;
                    case 28:
                        hzh.l(i8, (List) k2i.l(obj, y & 1048575), afeVar);
                        break;
                    case 29:
                        hzh.E(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 30:
                        hzh.I(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 31:
                        hzh.H(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 32:
                        hzh.y(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 33:
                        hzh.F(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 34:
                        hzh.u(i8, (List) k2i.l(obj, y & 1048575), afeVar, false);
                        break;
                    case 35:
                        hzh.g(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 36:
                        hzh.n(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 37:
                        hzh.q(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 38:
                        hzh.s(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 39:
                        hzh.B(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 40:
                        hzh.w(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 41:
                        hzh.G(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 42:
                        hzh.J(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 43:
                        hzh.E(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 44:
                        hzh.I(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 45:
                        hzh.H(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 46:
                        hzh.y(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 47:
                        hzh.F(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 48:
                        hzh.u(i8, (List) k2i.l(obj, y & 1048575), afeVar, true);
                        break;
                    case 49:
                        hzh.m(i8, (List) k2i.l(obj, y & 1048575), afeVar, m(i7));
                        break;
                    case 50:
                        if (k2i.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            jvhVar.getClass();
                            if (t != null) {
                                wte.g();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) k2i.l(obj, y & 1048575)).doubleValue());
                            mlhVar.c(i8, 1);
                            mlhVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) k2i.l(obj, y & 1048575)).floatValue());
                            mlhVar.c(i8, 5);
                            mlhVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            mlhVar.c(i8, 1);
                            mlhVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            mlhVar.c(i8, 5);
                            mlhVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) k2i.l(obj, y & 1048575)).booleanValue();
                            mlhVar.c(i8, 0);
                            mlhVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, k2i.l(obj, y & 1048575), afeVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            afeVar.f(i8, k2i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            afeVar.i(i8, (tkh) k2i.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            mlhVar.c(i8, 5);
                            mlhVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            mlhVar.c(i8, 1);
                            mlhVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            mlhVar.c(i8, 0);
                            mlhVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            afeVar.l(i8, k2i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            o1iVar.getClass();
            ((oph) obj).zzb.c(afeVar);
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
            o1i o1iVar2 = o1iVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(k2i.c.t(j, obj));
                        i3 = 1;
                        mlhVar.c(i12, 1);
                        mlhVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(k2i.c.r(j, obj));
                        mlhVar.c(i12, 5);
                        mlhVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        mlhVar.c(i12, 1);
                        mlhVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 5);
                        mlhVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = k2i.c.q(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), afeVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        afeVar.f(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        afeVar.i(i12, (tkh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 5);
                        mlhVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        mlhVar.c(i12, 1);
                        mlhVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        mlhVar.c(i12, 0);
                        mlhVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        afeVar.l(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    hzh.g(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 19:
                    hzh.n(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 20:
                    hzh.q(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 21:
                    hzh.s(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 22:
                    hzh.B(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 23:
                    hzh.w(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 24:
                    hzh.G(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 25:
                    hzh.J(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 26:
                    hzh.e(iArr[i9], (List) unsafe.getObject(obj, j), afeVar);
                    i3 = 1;
                    break;
                case 27:
                    hzh.f(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    hzh.l(iArr[i9], (List) unsafe.getObject(obj, j), afeVar);
                    i3 = 1;
                    break;
                case 29:
                    hzh.E(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 30:
                    hzh.I(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 31:
                    hzh.H(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 32:
                    hzh.y(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 33:
                    hzh.F(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 34:
                    hzh.u(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    hzh.g(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    hzh.n(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    hzh.q(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    hzh.s(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    hzh.B(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    hzh.w(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    hzh.G(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    hzh.J(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    hzh.E(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    hzh.I(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    hzh.H(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    hzh.y(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    hzh.F(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    hzh.u(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, true);
                    i3 = i4;
                    break;
                case 49:
                    hzh.m(iArr[i9], (List) unsafe.getObject(obj, j), afeVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        jvhVar.getClass();
                        if (t2 != null) {
                            wte.g();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) k2i.l(obj, j)).doubleValue());
                        mlhVar.c(i12, 1);
                        mlhVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) k2i.l(obj, j)).floatValue());
                        mlhVar.c(i12, 5);
                        mlhVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        mlhVar.c(i12, 1);
                        mlhVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        mlhVar.c(i12, 5);
                        mlhVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) k2i.l(obj, j)).booleanValue();
                        mlhVar.c(i12, 0);
                        mlhVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), afeVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        afeVar.f(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        afeVar.i(i12, (tkh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        mlhVar.c(i12, 5);
                        mlhVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        mlhVar.c(i12, i15);
                        mlhVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        mlhVar.c(i12, 0);
                        mlhVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        afeVar.l(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            o1iVar = o1iVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        o1iVar.getClass();
        ((oph) obj).zzb.c(afeVar);
    }

    @Override
    public final void e(oph ophVar, oph ophVar2) {
        oph ophVar3;
        ophVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            i5f i5fVar = k2i.c;
                            i5fVar.m(ophVar3, j, i5fVar.t(j, ophVar2));
                            u(ophVar3, i);
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 1:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            i5f i5fVar2 = k2i.c;
                            i5fVar2.n(ophVar3, j, i5fVar2.r(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 2:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c.a.putLong(ophVar3, j, k2i.g(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 3:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c.a.putLong(ophVar3, j, k2i.g(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 4:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 5:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c.a.putLong(ophVar3, j, k2i.g(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 6:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 7:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            i5f i5fVar3 = k2i.c;
                            i5fVar3.o(ophVar3, j, i5fVar3.q(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 8:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.d(j, ophVar3, k2i.l(ophVar2, j));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 9:
                        ophVar3 = ophVar;
                        p(ophVar3, ophVar2, i);
                        continue;
                        i += 3;
                        ophVar = ophVar3;
                    case 10:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.d(j, ophVar3, k2i.l(ophVar2, j));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 11:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 12:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 13:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 14:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c.a.putLong(ophVar3, j, k2i.g(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 15:
                        ophVar3 = ophVar;
                        if (r(i, ophVar2)) {
                            k2i.c(j, ophVar3, k2i.b(j, ophVar2));
                            u(ophVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ophVar = ophVar3;
                    case 16:
                        if (r(i, ophVar2)) {
                            ophVar3 = ophVar;
                            k2i.c.a.putLong(ophVar3, j, k2i.g(j, ophVar2));
                            u(ophVar3, i);
                            continue;
                            i += 3;
                            ophVar = ophVar3;
                        }
                        break;
                    case 17:
                        p(ophVar, ophVar2, i);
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
                        this.k.a(ophVar, ophVar2, j);
                        break;
                    case 50:
                        Class cls = hzh.a;
                        Object l = k2i.l(ophVar, j);
                        Object l2 = k2i.l(ophVar2, j);
                        this.m.getClass();
                        k2i.d(j, ophVar, jvh.a(l, l2));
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
                        if (q(i2, i, ophVar2)) {
                            k2i.d(j, ophVar, k2i.l(ophVar2, j));
                            k2i.c(iArr[i + 2] & 1048575, ophVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(ophVar, ophVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, ophVar2)) {
                            k2i.d(j, ophVar, k2i.l(ophVar2, j));
                            k2i.c(iArr[i + 2] & 1048575, ophVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(ophVar, ophVar2, i);
                        break;
                }
                ophVar3 = ophVar;
                i += 3;
                ophVar = ophVar3;
            } else {
                hzh.h(this.l, ophVar, ophVar2);
                return;
            }
        }
    }

    @Override
    public final boolean f(defpackage.oph r12, defpackage.oph r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.f(oph, oph):boolean");
    }

    @Override
    public final int g(defpackage.oph r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.g(oph):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, bdg bdgVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(d8i.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(d8i.a(i10, bArr))));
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
                i11 = d8i.i(bArr, i, bdgVar);
                unsafe.putObject(obj, j, Long.valueOf(bdgVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = d8i.h(bArr, i, bdgVar);
                unsafe.putObject(obj, j, Integer.valueOf(bdgVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(d8i.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(d8i.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = d8i.i(bArr, i, bdgVar);
                if (bdgVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = d8i.h(bArr, i, bdgVar);
                int i12 = bdgVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!s2i.a.c(h, h + i12, bArr)) {
                            throw hrh.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, hqh.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = d8i.g(m(i8), bArr, i, i2, bdgVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = bdgVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, hqh.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = d8i.m(bArr, i, bdgVar);
                unsafe.putObject(obj, j, bdgVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = d8i.h(bArr, i, bdgVar);
                int i13 = bdgVar.a;
                f5h w = w(i8);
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
                i11 = d8i.h(bArr, i, bdgVar);
                unsafe.putObject(obj, j, Integer.valueOf(n8i.a(bdgVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = d8i.i(bArr, i, bdgVar);
                long j3 = bdgVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = d8i.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, bdgVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = bdgVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, hqh.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.bdg r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, bdg):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, bdg bdgVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        swh swhVar;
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
        bdg bdgVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        swh swhVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        bdg bdgVar3 = bdgVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = swhVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = d8i.d(i28, bArr4, i27, bdgVar3);
                    i28 = bdgVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = swhVar2.d;
                int i34 = swhVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : swhVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = swhVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    k2i.c.m(obj4, j, Double.longBitsToDouble(d8i.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    k2i.c.n(obj4, j, Float.intBitsToFloat(d8i.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = d8i.i(bArr, i14, bdgVar2);
                                    unsafe2.putLong(obj4, j, bdgVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = d8i.h(bArr, i14, bdgVar2);
                                    unsafe2.putInt(obj4, j, bdgVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, d8i.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, d8i.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = d8i.i(bArr2, i15, bdgVar2);
                                    k2i.c.o(obj4, j, bdgVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = d8i.k(bArr2, i15, bdgVar2);
                                    } else {
                                        i21 = d8i.l(bArr2, i15, bdgVar2);
                                    }
                                    unsafe2.putObject(obj4, j, bdgVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = d8i.g(swhVar2.m(i11), bArr3, i15, i16, bdgVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, bdgVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, hqh.b(unsafe2.getObject(obj4, j), bdgVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = d8i.m(bArr3, i15, bdgVar2);
                                    unsafe2.putObject(obj4, j, bdgVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = d8i.h(bArr3, i15, bdgVar2);
                                    int i46 = bdgVar2.a;
                                    f5h w = swhVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        bdgVar3 = bdgVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        bdgVar3 = bdgVar2;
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
                                    swhVar = swhVar2;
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
                                bdgVar2 = bdgVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = d8i.h(bArr3, i15, bdgVar2);
                                    unsafe2.putInt(obj4, j, n8i.a(bdgVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    bdgVar3 = bdgVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    swhVar = swhVar2;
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
                                    int i47 = d8i.i(bArr, i15, bdgVar);
                                    int i48 = i7;
                                    long j2 = bdgVar.b;
                                    bdgVar2 = bdgVar;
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
                                    bdgVar3 = bdgVar2;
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
                                    swhVar = swhVar2;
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
                                    i21 = d8i.f(swhVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, bdgVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, bdgVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, hqh.b(unsafe3.getObject(obj4, j), bdgVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    bdgVar3 = bdgVar;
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
                                    swhVar = swhVar2;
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
                                swhVar = swhVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        bdg bdgVar4 = bdgVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                mrh mrhVar = (mrh) unsafe3.getObject(obj4, j);
                                if (!mrhVar.zza()) {
                                    int size = mrhVar.size();
                                    mrhVar = mrhVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, mrhVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                bdgVar3 = bdgVar;
                                i21 = d8i.e(swhVar2.m(i11), i8, bArr, i29, i2, mrhVar, bdgVar4);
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
                                swhVar = swhVar2;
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
                            h = swhVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, bdgVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                swhVar = swhVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                bdgVar3 = bdgVar;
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
                                    swhVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                swhVar = swhVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = swhVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, bdgVar);
                                swhVar = swhVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    bdgVar3 = bdgVar;
                                    i22 = i9;
                                    i21 = h;
                                    swhVar2 = swhVar;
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
                    bdgVar3 = bdgVar;
                    i20 = i2;
                    i22 = i9;
                    swhVar2 = swhVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = d8i.c(i8, bArr4, i10, i2, B(obj2), bdgVar);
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
                swhVar = swhVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = swhVar.h; i52 < swhVar.i; i52++) {
            int i53 = swhVar.g[i52];
            int i54 = iArr[i53];
            Object l = k2i.l(obj2, swhVar.y(i53) & 1048575);
            if (l != null && swhVar.w(i53) != null) {
                swhVar.m.getClass();
                bvh bvhVar = (bvh) l;
                if (swhVar.t(i53) != null) {
                    wte.g();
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

    public final zyh m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        zyh zyhVar = (zyh) objArr[i2];
        if (zyhVar != null) {
            return zyhVar;
        }
        zyh a = gyh.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        bvh bvhVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((bvh) object).a) {
            bvh bvhVar2 = bvh.b;
            if (bvhVar2.isEmpty()) {
                bvhVar = new bvh();
            } else {
                ?? linkedHashMap = new LinkedHashMap(bvhVar2);
                linkedHashMap.a = true;
                bvhVar = linkedHashMap;
            }
            jvh.a(bvhVar, object);
            unsafe.putObject(obj, j, bvhVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(oph ophVar, oph ophVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, ophVar2)) {
            Object l = k2i.l(ophVar, y);
            Object l2 = k2i.l(ophVar2, y);
            if (l != null && l2 != null) {
                k2i.d(y, ophVar, hqh.b(l, l2));
                u(ophVar, i);
            } else if (l2 != null) {
                k2i.d(y, ophVar, l2);
                u(ophVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (k2i.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swh.r(int, java.lang.Object):boolean");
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

    public final void u(oph ophVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        k2i.c(j, ophVar, k2i.b(j, ophVar) | (1 << (i2 >>> 20)));
    }

    public final void v(oph ophVar, oph ophVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, ophVar2)) {
            if (q(i2, i, ophVar)) {
                obj = k2i.l(ophVar, j);
            } else {
                obj = null;
            }
            Object l = k2i.l(ophVar2, j);
            if (obj != null && l != null) {
                k2i.d(j, ophVar, hqh.b(obj, l));
                k2i.c(iArr[i + 2] & 1048575, ophVar, i2);
            } else if (l != null) {
                k2i.d(j, ophVar, l);
                k2i.c(iArr[i + 2] & 1048575, ophVar, i2);
            }
        }
    }

    public final f5h w(int i) {
        return (f5h) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(oph ophVar, oph ophVar2, int i) {
        if (r(i, ophVar) == r(i, ophVar2)) {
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
        return ((oph) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        o1i o1iVar;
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
        o1i o1iVar2 = this.l;
        jvh jvhVar = this.m;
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
                if (i12 >= znh.b.a && i12 <= znh.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = fhg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = fhg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = k2i.g(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = mlh.n(i14, k2i.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = k2i.b(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = mlh.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = mlh.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = fhg.m(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = k2i.l(obj, j);
                            if (l instanceof tkh) {
                                n2 = mlh.i(i14, (tkh) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = mlh.t(i14 << 3);
                                o3 = mlh.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = hzh.a(i14, k2i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = mlh.i(i14, (tkh) k2i.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = mlh.s(i14, k2i.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = k2i.b(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = fhg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = fhg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = mlh.u(i14, k2i.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = mlh.q(i14, k2i.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = mlh.h(i14, (rfh) k2i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = hzh.C(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = hzh.z(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) k2i.l(obj, j);
                        Class cls = hzh.a;
                        if (list.size() != 0) {
                            n2 = fhg.o(i14, list.size(), hzh.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) k2i.l(obj, j);
                        Class cls2 = hzh.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = fhg.o(i14, size, hzh.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) k2i.l(obj, j);
                        Class cls3 = hzh.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = fhg.o(i14, size2, hzh.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = hzh.C(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = hzh.z(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = hzh.a;
                        int size3 = ((List) k2i.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (mlh.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = hzh.j(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = hzh.b(i14, (List) k2i.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = hzh.o(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) k2i.l(obj, j);
                        Class cls5 = hzh.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = fhg.o(i14, size4, hzh.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) k2i.l(obj, j);
                        Class cls6 = hzh.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = fhg.o(i14, size5, hzh.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = hzh.z(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = hzh.C(i14, (List) k2i.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) k2i.l(obj, j);
                        Class cls7 = hzh.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = fhg.o(i14, size6, hzh.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) k2i.l(obj, j);
                        Class cls8 = hzh.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = fhg.o(i14, size7, hzh.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = hzh.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = fhg.n(D, mlh.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = hzh.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = fhg.n(A, mlh.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = hzh.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = fhg.n(c, mlh.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = hzh.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = fhg.n(k, mlh.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = hzh.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = fhg.n(t5, mlh.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = hzh.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = fhg.n(D2, mlh.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = hzh.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = fhg.n(A2, mlh.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = hzh.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = fhg.n(size8, mlh.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = hzh.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = fhg.n(v, mlh.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = hzh.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = fhg.n(r, mlh.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = hzh.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = fhg.n(A3, mlh.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = hzh.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = fhg.n(D3, mlh.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = hzh.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = fhg.n(x, mlh.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = hzh.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = fhg.n(p, mlh.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) k2i.l(obj, j);
                        zyh m = m(i10);
                        Class cls10 = hzh.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = mlh.h(i14, (rfh) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = k2i.l(obj, j);
                        Object t6 = t(i10);
                        jvhVar.getClass();
                        jvh.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = fhg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = fhg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = fhg.m(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = k2i.l(obj, j);
                            if (l3 instanceof tkh) {
                                n2 = mlh.i(i14, (tkh) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = mlh.t(i14 << 3);
                                o3 = mlh.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = hzh.a(i14, k2i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.i(i14, (tkh) k2i.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = mlh.t(i14 << 3);
                            o3 = mlh.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = fhg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = fhg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = mlh.h(i14, (rfh) k2i.l(obj, j), m(i10));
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
            o1iVar2.getClass();
            return ((oph) obj).zzb.d() + i11;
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
                o1iVar = o1iVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                o1iVar = o1iVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = fhg.m(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = fhg.m(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = mlh.o(unsafe.getLong(obj, j2)) + mlh.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = mlh.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = mlh.p(unsafe.getInt(obj, j2)) + mlh.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = mlh.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = mlh.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = fhg.m(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof tkh) {
                            i3 = mlh.i(i22, (tkh) object);
                            i20 += i3;
                        } else {
                            t = mlh.t(i22 << 3);
                            f = mlh.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = hzh.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = mlh.i(i22, (tkh) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = mlh.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = mlh.t(i22 << 3);
                        f = mlh.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = fhg.m(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = fhg.m(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = mlh.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = mlh.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = mlh.h(i22, (rfh) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = hzh.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = hzh.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = hzh.a;
                    if (list9.size() != 0) {
                        i3 = fhg.o(i22, list9.size(), hzh.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = hzh.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = fhg.o(i22, size10, hzh.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = hzh.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = fhg.o(i22, size11, hzh.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = hzh.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = hzh.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = hzh.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (mlh.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = hzh.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = hzh.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = hzh.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = hzh.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = fhg.o(i22, size13, hzh.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = hzh.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = fhg.o(i22, size14, hzh.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = hzh.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = hzh.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = hzh.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = fhg.o(i22, size15, hzh.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = hzh.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = fhg.o(i22, size16, hzh.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = hzh.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = fhg.n(D4, mlh.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = hzh.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = fhg.n(A5, mlh.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = hzh.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = fhg.n(c2, mlh.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = hzh.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = fhg.n(k2, mlh.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = hzh.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = fhg.n(t7, mlh.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = hzh.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = fhg.n(D5, mlh.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = hzh.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = fhg.n(A6, mlh.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = hzh.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = fhg.n(size17, mlh.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = hzh.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = fhg.n(v2, mlh.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = hzh.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = fhg.n(r2, mlh.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = hzh.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = fhg.n(A7, mlh.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = hzh.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = fhg.n(D6, mlh.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = hzh.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = fhg.n(x2, mlh.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = hzh.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = fhg.n(p2, mlh.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    zyh m2 = m(i19);
                    Class cls20 = hzh.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += mlh.h(i22, (rfh) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    jvhVar.getClass();
                    jvh.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = fhg.m(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = fhg.m(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = mlh.o(A(j2, obj)) + mlh.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = mlh.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = mlh.t(i22 << 3);
                        f = mlh.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = mlh.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = mlh.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = fhg.m(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof tkh) {
                            i5 = mlh.i(i22, (tkh) object3);
                            i20 += i5;
                        } else {
                            t3 = mlh.t(i22 << 3);
                            f2 = mlh.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = hzh.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = mlh.i(i22, (tkh) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = mlh.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = mlh.t(i22 << 3);
                        f2 = mlh.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = fhg.m(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = fhg.m(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = mlh.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = mlh.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = mlh.h(i22, (rfh) unsafe.getObject(obj, j2), m(i19));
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
            o1iVar2 = o1iVar;
        }
        o1iVar2.getClass();
        return ((oph) obj).zzb.d() + i20;
    }
}
