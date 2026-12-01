package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class a5f implements g7f {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zne e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final c6f j;
    public final j1f k;
    public final v9f l;
    public final s3f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public a5f(int[] iArr, Object[] objArr, int i, int i2, zne zneVar, boolean z, int[] iArr2, int i3, int i4, c6f c6fVar, j1f j1fVar, v9f v9fVar, gve gveVar, s3f s3fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = c6fVar;
        this.k = j1fVar;
        this.l = v9fVar;
        this.e = zneVar;
        this.m = s3fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) saf.l(obj, j)).longValue();
    }

    public static z9f B(Object obj) {
        xxe xxeVar = (xxe) obj;
        z9f z9fVar = xxeVar.zzb;
        if (z9fVar == z9f.f) {
            z9f b = z9f.b();
            xxeVar.zzb = b;
            return b;
        }
        return z9fVar;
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
            kk4.i(m00.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.a5f l(defpackage.b7f r33, defpackage.c6f r34, defpackage.j1f r35, defpackage.v9f r36, defpackage.gve r37, defpackage.s3f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.l(b7f, c6f, j1f, v9f, gve, s3f):a5f");
    }

    public static void n(int i, Object obj, zed zedVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            vte vteVar = (vte) zedVar.b;
            vteVar.c(i, 2);
            byte[] bArr = vteVar.b;
            int i2 = vteVar.d;
            try {
                int t = vte.t(str.length() * 3);
                int t2 = vte.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    vteVar.d = i3;
                    int b = zaf.a.b(str, bArr, i3, vteVar.e());
                    vteVar.d = i2;
                    vteVar.g((b - i2) - t2);
                    vteVar.d = b;
                    return;
                }
                vteVar.g(zaf.a(str));
                vteVar.d = zaf.a.b(str, bArr, vteVar.d, vteVar.e());
                return;
            } catch (ibf e) {
                vteVar.d = i2;
                vte.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(qye.a);
                try {
                    vteVar.g(bytes.length);
                    vteVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw new wte(e2);
                } catch (wte e3) {
                    throw e3;
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new wte(e4);
            }
        }
        zedVar.c(i, (bte) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) saf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.a(java.lang.Object):boolean");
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
            Object l = saf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((k3f) l).a = false;
                saf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((xxe) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, eld eldVar) {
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
        a5f a5fVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        eld eldVar2 = eldVar;
        if (a5fVar.f) {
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
                        i22 = vcf.d(i23, bArr2, i22, eldVar2);
                        i23 = eldVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = a5fVar.d;
                    int i28 = a5fVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = a5fVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = a5fVar.s(i25, 0);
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
                        int[] iArr = a5fVar.a;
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
                                        saf.c.m(obj5, j, Double.longBitsToDouble(vcf.j(i24, bArr2)));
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
                                        saf.c.n(obj5, j, Float.intBitsToFloat(vcf.a(i24, bArr2)));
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
                                        i11 = vcf.i(bArr2, i24, eldVar2);
                                        unsafe.putLong(obj5, j, eldVar2.b);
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
                                        int h = vcf.h(bArr2, i24, eldVar2);
                                        unsafe.putInt(obj5, j, eldVar2.a);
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
                                        unsafe.putLong(obj5, j, vcf.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, vcf.a(i24, bArr2));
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
                                        i17 = vcf.i(bArr2, i24, eldVar2);
                                        if (eldVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        saf.c.o(obj5, j, z);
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
                                            i17 = vcf.k(bArr2, i24, eldVar2);
                                        } else {
                                            i17 = vcf.l(bArr2, i24, eldVar2);
                                        }
                                        unsafe.putObject(obj5, j, eldVar2.c);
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
                                        i17 = vcf.g(a5fVar.m(i30), bArr2, i24, i16, eldVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = eldVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, qye.b(object, obj6));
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
                                        i17 = vcf.m(bArr2, i24, eldVar2);
                                        unsafe.putObject(obj5, j, eldVar2.c);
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
                                        i17 = vcf.h(bArr2, i24, eldVar2);
                                        unsafe.putInt(obj5, j, eldVar2.a);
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
                                        i17 = vcf.h(bArr2, i24, eldVar2);
                                        unsafe.putInt(obj5, j, jdf.a(eldVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = vcf.i(bArr2, i24, eldVar2);
                                        long j2 = eldVar2.b;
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
                                    uze uzeVar = (uze) unsafe.getObject(obj7, j);
                                    if (!uzeVar.zza()) {
                                        int size = uzeVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        uzeVar = uzeVar.zza(i14);
                                        unsafe.putObject(obj7, j, uzeVar);
                                    }
                                    i17 = vcf.e(a5fVar.m(i30), i33, bArr2, i24, i16, uzeVar, eldVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    eldVar2 = eldVar;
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
                                    i15 = a5fVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, eldVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        eldVar2 = eldVar;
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
                                            a5fVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = a5fVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, eldVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            a5fVar = this;
                                            eldVar2 = eldVar;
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
                    eldVar2 = eldVar;
                    i17 = vcf.c(i5, bArr, i7, i2, B(obj2), eldVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    a5fVar = this;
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
            j(obj5, bArr, i, i16, 0, eldVar);
        }
    }

    @Override
    public final void d(xxe xxeVar, xxe xxeVar2) {
        xxe xxeVar3;
        xxeVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            hfc hfcVar = saf.c;
                            hfcVar.m(xxeVar3, j, hfcVar.t(j, xxeVar2));
                            u(xxeVar3, i);
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 1:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            hfc hfcVar2 = saf.c;
                            hfcVar2.n(xxeVar3, j, hfcVar2.r(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 2:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c.a.putLong(xxeVar3, j, saf.g(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 3:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c.a.putLong(xxeVar3, j, saf.g(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 4:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 5:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c.a.putLong(xxeVar3, j, saf.g(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 6:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 7:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            hfc hfcVar3 = saf.c;
                            hfcVar3.o(xxeVar3, j, hfcVar3.q(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 8:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.d(j, xxeVar3, saf.l(xxeVar2, j));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 9:
                        xxeVar3 = xxeVar;
                        p(xxeVar3, xxeVar2, i);
                        continue;
                        i += 3;
                        xxeVar = xxeVar3;
                    case 10:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.d(j, xxeVar3, saf.l(xxeVar2, j));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 11:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 12:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 13:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 14:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c.a.putLong(xxeVar3, j, saf.g(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 15:
                        xxeVar3 = xxeVar;
                        if (r(i, xxeVar2)) {
                            saf.c(j, xxeVar3, saf.b(j, xxeVar2));
                            u(xxeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        xxeVar = xxeVar3;
                    case 16:
                        if (r(i, xxeVar2)) {
                            xxeVar3 = xxeVar;
                            saf.c.a.putLong(xxeVar3, j, saf.g(j, xxeVar2));
                            u(xxeVar3, i);
                            continue;
                            i += 3;
                            xxeVar = xxeVar3;
                        }
                        break;
                    case 17:
                        p(xxeVar, xxeVar2, i);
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
                        this.k.a(xxeVar, xxeVar2, j);
                        break;
                    case 50:
                        Class cls = o7f.a;
                        Object l = saf.l(xxeVar, j);
                        Object l2 = saf.l(xxeVar2, j);
                        this.m.getClass();
                        saf.d(j, xxeVar, s3f.a(l, l2));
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
                        if (q(i2, i, xxeVar2)) {
                            saf.d(j, xxeVar, saf.l(xxeVar2, j));
                            saf.c(iArr[i + 2] & 1048575, xxeVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(xxeVar, xxeVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, xxeVar2)) {
                            saf.d(j, xxeVar, saf.l(xxeVar2, j));
                            saf.c(iArr[i + 2] & 1048575, xxeVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(xxeVar, xxeVar2, i);
                        break;
                }
                xxeVar3 = xxeVar;
                i += 3;
                xxeVar = xxeVar3;
            } else {
                o7f.h(this.l, xxeVar, xxeVar2);
                return;
            }
        }
    }

    @Override
    public final void e(Object obj, zed zedVar) {
        int i;
        int i2;
        int i3;
        int i4;
        zedVar.getClass();
        vte vteVar = (vte) zedVar.b;
        boolean z = this.f;
        v9f v9fVar = this.l;
        s3f s3fVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(saf.c.t(y & 1048575, obj));
                            vteVar.c(i8, 1);
                            vteVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(saf.c.r(y & 1048575, obj));
                            vteVar.c(i8, 5);
                            vteVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = saf.g(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = saf.g(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = saf.g(y & 1048575, obj);
                            vteVar.c(i8, 1);
                            vteVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 5);
                            vteVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = saf.c.q(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, saf.l(obj, y & 1048575), zedVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            zedVar.b(i8, saf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            zedVar.c(i8, (bte) saf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 5);
                            vteVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = saf.g(y & 1048575, obj);
                            vteVar.c(i8, 1);
                            vteVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = saf.b(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = saf.g(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            zedVar.d(i8, saf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        o7f.g(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 19:
                        o7f.n(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 20:
                        o7f.q(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 21:
                        o7f.s(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 22:
                        o7f.B(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 23:
                        o7f.w(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 24:
                        o7f.G(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 25:
                        o7f.J(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 26:
                        o7f.e(i8, (List) saf.l(obj, y & 1048575), zedVar);
                        break;
                    case 27:
                        o7f.f(i8, (List) saf.l(obj, y & 1048575), zedVar, m(i7));
                        break;
                    case 28:
                        o7f.l(i8, (List) saf.l(obj, y & 1048575), zedVar);
                        break;
                    case 29:
                        o7f.E(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 30:
                        o7f.I(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 31:
                        o7f.H(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 32:
                        o7f.y(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 33:
                        o7f.F(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 34:
                        o7f.u(i8, (List) saf.l(obj, y & 1048575), zedVar, false);
                        break;
                    case 35:
                        o7f.g(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 36:
                        o7f.n(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 37:
                        o7f.q(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 38:
                        o7f.s(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 39:
                        o7f.B(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 40:
                        o7f.w(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 41:
                        o7f.G(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 42:
                        o7f.J(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 43:
                        o7f.E(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 44:
                        o7f.I(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 45:
                        o7f.H(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 46:
                        o7f.y(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 47:
                        o7f.F(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 48:
                        o7f.u(i8, (List) saf.l(obj, y & 1048575), zedVar, true);
                        break;
                    case 49:
                        o7f.m(i8, (List) saf.l(obj, y & 1048575), zedVar, m(i7));
                        break;
                    case 50:
                        if (saf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            s3fVar.getClass();
                            if (t != null) {
                                nic.d();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) saf.l(obj, y & 1048575)).doubleValue());
                            vteVar.c(i8, 1);
                            vteVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) saf.l(obj, y & 1048575)).floatValue());
                            vteVar.c(i8, 5);
                            vteVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            vteVar.c(i8, 1);
                            vteVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            vteVar.c(i8, 5);
                            vteVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) saf.l(obj, y & 1048575)).booleanValue();
                            vteVar.c(i8, 0);
                            vteVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, saf.l(obj, y & 1048575), zedVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            zedVar.b(i8, saf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            zedVar.c(i8, (bte) saf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            vteVar.c(i8, 5);
                            vteVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            vteVar.c(i8, 1);
                            vteVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            vteVar.c(i8, 0);
                            vteVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            zedVar.d(i8, saf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            v9fVar.getClass();
            ((xxe) obj).zzb.c(zedVar);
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
            v9f v9fVar2 = v9fVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(saf.c.t(j, obj));
                        i3 = 1;
                        vteVar.c(i12, 1);
                        vteVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(saf.c.r(j, obj));
                        vteVar.c(i12, 5);
                        vteVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        vteVar.c(i12, 1);
                        vteVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 5);
                        vteVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = saf.c.q(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), zedVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        zedVar.b(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        zedVar.c(i12, (bte) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 5);
                        vteVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        vteVar.c(i12, 1);
                        vteVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        vteVar.c(i12, 0);
                        vteVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        zedVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    o7f.g(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 19:
                    o7f.n(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 20:
                    o7f.q(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 21:
                    o7f.s(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 22:
                    o7f.B(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 23:
                    o7f.w(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 24:
                    o7f.G(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 25:
                    o7f.J(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 26:
                    o7f.e(iArr[i9], (List) unsafe.getObject(obj, j), zedVar);
                    i3 = 1;
                    break;
                case 27:
                    o7f.f(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    o7f.l(iArr[i9], (List) unsafe.getObject(obj, j), zedVar);
                    i3 = 1;
                    break;
                case 29:
                    o7f.E(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 30:
                    o7f.I(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 31:
                    o7f.H(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 32:
                    o7f.y(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 33:
                    o7f.F(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 34:
                    o7f.u(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    o7f.g(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    o7f.n(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    o7f.q(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    o7f.s(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    o7f.B(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    o7f.w(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    o7f.G(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    o7f.J(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    o7f.E(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    o7f.I(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    o7f.H(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    o7f.y(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    o7f.F(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    o7f.u(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, true);
                    i3 = i4;
                    break;
                case 49:
                    o7f.m(iArr[i9], (List) unsafe.getObject(obj, j), zedVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        s3fVar.getClass();
                        if (t2 != null) {
                            nic.d();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) saf.l(obj, j)).doubleValue());
                        vteVar.c(i12, 1);
                        vteVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) saf.l(obj, j)).floatValue());
                        vteVar.c(i12, 5);
                        vteVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        vteVar.c(i12, 1);
                        vteVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        vteVar.c(i12, 5);
                        vteVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) saf.l(obj, j)).booleanValue();
                        vteVar.c(i12, 0);
                        vteVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), zedVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        zedVar.b(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        zedVar.c(i12, (bte) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        vteVar.c(i12, 5);
                        vteVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        vteVar.c(i12, i15);
                        vteVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        vteVar.c(i12, 0);
                        vteVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        zedVar.d(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            v9fVar = v9fVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        v9fVar.getClass();
        ((xxe) obj).zzb.c(zedVar);
    }

    @Override
    public final boolean f(defpackage.xxe r12, defpackage.xxe r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.f(xxe, xxe):boolean");
    }

    @Override
    public final int g(defpackage.xxe r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.g(xxe):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, eld eldVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(vcf.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(vcf.a(i10, bArr))));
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
                i11 = vcf.i(bArr, i, eldVar);
                unsafe.putObject(obj, j, Long.valueOf(eldVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = vcf.h(bArr, i, eldVar);
                unsafe.putObject(obj, j, Integer.valueOf(eldVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(vcf.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(vcf.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = vcf.i(bArr, i, eldVar);
                if (eldVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = vcf.h(bArr, i, eldVar);
                int i12 = eldVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!zaf.a.c(h, h + i12, bArr)) {
                            throw pze.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, qye.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = vcf.g(m(i8), bArr, i, i2, eldVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = eldVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, qye.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = vcf.m(bArr, i, eldVar);
                unsafe.putObject(obj, j, eldVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = vcf.h(bArr, i, eldVar);
                int i13 = eldVar.a;
                lde w = w(i8);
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
                i11 = vcf.h(bArr, i, eldVar);
                unsafe.putObject(obj, j, Integer.valueOf(jdf.a(eldVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = vcf.i(bArr, i, eldVar);
                long j3 = eldVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = vcf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, eldVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = eldVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, qye.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.eld r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, eld):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, eld eldVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        a5f a5fVar;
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
        eld eldVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        a5f a5fVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        eld eldVar3 = eldVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = a5fVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = vcf.d(i28, bArr4, i27, eldVar3);
                    i28 = eldVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = a5fVar2.d;
                int i34 = a5fVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : a5fVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = a5fVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    saf.c.m(obj4, j, Double.longBitsToDouble(vcf.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    saf.c.n(obj4, j, Float.intBitsToFloat(vcf.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = vcf.i(bArr, i14, eldVar2);
                                    unsafe2.putLong(obj4, j, eldVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = vcf.h(bArr, i14, eldVar2);
                                    unsafe2.putInt(obj4, j, eldVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, vcf.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, vcf.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = vcf.i(bArr2, i15, eldVar2);
                                    saf.c.o(obj4, j, eldVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = vcf.k(bArr2, i15, eldVar2);
                                    } else {
                                        i21 = vcf.l(bArr2, i15, eldVar2);
                                    }
                                    unsafe2.putObject(obj4, j, eldVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = vcf.g(a5fVar2.m(i11), bArr3, i15, i16, eldVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, eldVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, qye.b(unsafe2.getObject(obj4, j), eldVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = vcf.m(bArr3, i15, eldVar2);
                                    unsafe2.putObject(obj4, j, eldVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = vcf.h(bArr3, i15, eldVar2);
                                    int i46 = eldVar2.a;
                                    lde w = a5fVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        eldVar3 = eldVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        eldVar3 = eldVar2;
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
                                    a5fVar = a5fVar2;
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
                                eldVar2 = eldVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = vcf.h(bArr3, i15, eldVar2);
                                    unsafe2.putInt(obj4, j, jdf.a(eldVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    eldVar3 = eldVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    a5fVar = a5fVar2;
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
                                    int i47 = vcf.i(bArr, i15, eldVar);
                                    int i48 = i7;
                                    long j2 = eldVar.b;
                                    eldVar2 = eldVar;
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
                                    eldVar3 = eldVar2;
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
                                    a5fVar = a5fVar2;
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
                                    i21 = vcf.f(a5fVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, eldVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, eldVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, qye.b(unsafe3.getObject(obj4, j), eldVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    eldVar3 = eldVar;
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
                                    a5fVar = a5fVar2;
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
                                a5fVar = a5fVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        eld eldVar4 = eldVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                uze uzeVar = (uze) unsafe3.getObject(obj4, j);
                                if (!uzeVar.zza()) {
                                    int size = uzeVar.size();
                                    uzeVar = uzeVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, uzeVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                eldVar3 = eldVar;
                                i21 = vcf.e(a5fVar2.m(i11), i8, bArr, i29, i2, uzeVar, eldVar4);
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
                                a5fVar = a5fVar2;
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
                            h = a5fVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, eldVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                a5fVar = a5fVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                eldVar3 = eldVar;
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
                                    a5fVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                a5fVar = a5fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = a5fVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, eldVar);
                                a5fVar = a5fVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    eldVar3 = eldVar;
                                    i22 = i9;
                                    i21 = h;
                                    a5fVar2 = a5fVar;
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
                    eldVar3 = eldVar;
                    i20 = i2;
                    i22 = i9;
                    a5fVar2 = a5fVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = vcf.c(i8, bArr4, i10, i2, B(obj2), eldVar);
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
                a5fVar = a5fVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = a5fVar.h; i52 < a5fVar.i; i52++) {
            int i53 = a5fVar.g[i52];
            int i54 = iArr[i53];
            Object l = saf.l(obj2, a5fVar.y(i53) & 1048575);
            if (l != null && a5fVar.w(i53) != null) {
                a5fVar.m.getClass();
                k3f k3fVar = (k3f) l;
                if (a5fVar.t(i53) != null) {
                    nic.d();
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

    public final g7f m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        g7f g7fVar = (g7f) objArr[i2];
        if (g7fVar != null) {
            return g7fVar;
        }
        g7f a = o6f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        k3f k3fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((k3f) object).a) {
            k3f k3fVar2 = k3f.b;
            if (k3fVar2.isEmpty()) {
                k3fVar = new k3f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(k3fVar2);
                linkedHashMap.a = true;
                k3fVar = linkedHashMap;
            }
            s3f.a(k3fVar, object);
            unsafe.putObject(obj, j, k3fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(xxe xxeVar, xxe xxeVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, xxeVar2)) {
            Object l = saf.l(xxeVar, y);
            Object l2 = saf.l(xxeVar2, y);
            if (l != null && l2 != null) {
                saf.d(y, xxeVar, qye.b(l, l2));
                u(xxeVar, i);
            } else if (l2 != null) {
                saf.d(y, xxeVar, l2);
                u(xxeVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (saf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.r(int, java.lang.Object):boolean");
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

    public final void u(xxe xxeVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        saf.c(j, xxeVar, saf.b(j, xxeVar) | (1 << (i2 >>> 20)));
    }

    public final void v(xxe xxeVar, xxe xxeVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, xxeVar2)) {
            if (q(i2, i, xxeVar)) {
                obj = saf.l(xxeVar, j);
            } else {
                obj = null;
            }
            Object l = saf.l(xxeVar2, j);
            if (obj != null && l != null) {
                saf.d(j, xxeVar, qye.b(obj, l));
                saf.c(iArr[i + 2] & 1048575, xxeVar, i2);
            } else if (l != null) {
                saf.d(j, xxeVar, l);
                saf.c(iArr[i + 2] & 1048575, xxeVar, i2);
            }
        }
    }

    public final lde w(int i) {
        return (lde) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(xxe xxeVar, xxe xxeVar2, int i) {
        if (r(i, xxeVar) == r(i, xxeVar2)) {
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
        return ((xxe) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        v9f v9fVar;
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
        v9f v9fVar2 = this.l;
        s3f s3fVar = this.m;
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
                if (i12 >= iwe.b.a && i12 <= iwe.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = ute.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = ute.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = saf.g(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = vte.n(i14, saf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = saf.b(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = vte.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = vte.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = ute.a(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = saf.l(obj, j);
                            if (l instanceof bte) {
                                n2 = vte.i(i14, (bte) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = vte.t(i14 << 3);
                                o3 = vte.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = o7f.a(i14, saf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = vte.i(i14, (bte) saf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = vte.s(i14, saf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = saf.b(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = ute.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = ute.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = vte.u(i14, saf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = vte.q(i14, saf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = vte.h(i14, (zne) saf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = o7f.C(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = o7f.z(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) saf.l(obj, j);
                        Class cls = o7f.a;
                        if (list.size() != 0) {
                            n2 = ute.d(i14, list.size(), o7f.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) saf.l(obj, j);
                        Class cls2 = o7f.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = ute.d(i14, size, o7f.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) saf.l(obj, j);
                        Class cls3 = o7f.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = ute.d(i14, size2, o7f.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = o7f.C(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = o7f.z(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = o7f.a;
                        int size3 = ((List) saf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (vte.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = o7f.j(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = o7f.b(i14, (List) saf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = o7f.o(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) saf.l(obj, j);
                        Class cls5 = o7f.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = ute.d(i14, size4, o7f.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) saf.l(obj, j);
                        Class cls6 = o7f.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = ute.d(i14, size5, o7f.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = o7f.z(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = o7f.C(i14, (List) saf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) saf.l(obj, j);
                        Class cls7 = o7f.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = ute.d(i14, size6, o7f.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) saf.l(obj, j);
                        Class cls8 = o7f.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = ute.d(i14, size7, o7f.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = o7f.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = ute.b(D, vte.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = o7f.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = ute.b(A, vte.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = o7f.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = ute.b(c, vte.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = o7f.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = ute.b(k, vte.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = o7f.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = ute.b(t5, vte.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = o7f.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = ute.b(D2, vte.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = o7f.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = ute.b(A2, vte.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = o7f.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = ute.b(size8, vte.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = o7f.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = ute.b(v, vte.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = o7f.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = ute.b(r, vte.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = o7f.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = ute.b(A3, vte.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = o7f.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = ute.b(D3, vte.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = o7f.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = ute.b(x, vte.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = o7f.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = ute.b(p, vte.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) saf.l(obj, j);
                        g7f m = m(i10);
                        Class cls10 = o7f.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = vte.h(i14, (zne) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = saf.l(obj, j);
                        Object t6 = t(i10);
                        s3fVar.getClass();
                        s3f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = ute.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = ute.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = vte.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = vte.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = vte.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = ute.a(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = saf.l(obj, j);
                            if (l3 instanceof bte) {
                                n2 = vte.i(i14, (bte) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = vte.t(i14 << 3);
                                o3 = vte.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = o7f.a(i14, saf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = vte.i(i14, (bte) saf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = vte.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = vte.t(i14 << 3);
                            o3 = vte.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = ute.a(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = ute.a(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = vte.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = vte.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = vte.h(i14, (zne) saf.l(obj, j), m(i10));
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
            v9fVar2.getClass();
            return ((xxe) obj).zzb.d() + i11;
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
                v9fVar = v9fVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                v9fVar = v9fVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ute.a(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ute.a(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = vte.o(unsafe.getLong(obj, j2)) + vte.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = vte.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = vte.p(unsafe.getInt(obj, j2)) + vte.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = vte.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = vte.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = ute.a(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof bte) {
                            i3 = vte.i(i22, (bte) object);
                            i20 += i3;
                        } else {
                            t = vte.t(i22 << 3);
                            f = vte.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = o7f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = vte.i(i22, (bte) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = vte.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = vte.t(i22 << 3);
                        f = vte.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = ute.a(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = ute.a(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = vte.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = vte.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = vte.h(i22, (zne) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = o7f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = o7f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = o7f.a;
                    if (list9.size() != 0) {
                        i3 = ute.d(i22, list9.size(), o7f.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = o7f.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = ute.d(i22, size10, o7f.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = o7f.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = ute.d(i22, size11, o7f.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = o7f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = o7f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = o7f.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (vte.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = o7f.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = o7f.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = o7f.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = o7f.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = ute.d(i22, size13, o7f.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = o7f.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = ute.d(i22, size14, o7f.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = o7f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = o7f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = o7f.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = ute.d(i22, size15, o7f.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = o7f.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = ute.d(i22, size16, o7f.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = o7f.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = ute.b(D4, vte.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = o7f.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = ute.b(A5, vte.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = o7f.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = ute.b(c2, vte.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = o7f.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = ute.b(k2, vte.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = o7f.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = ute.b(t7, vte.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = o7f.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = ute.b(D5, vte.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = o7f.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = ute.b(A6, vte.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = o7f.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = ute.b(size17, vte.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = o7f.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = ute.b(v2, vte.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = o7f.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = ute.b(r2, vte.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = o7f.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = ute.b(A7, vte.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = o7f.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = ute.b(D6, vte.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = o7f.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = ute.b(x2, vte.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = o7f.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = ute.b(p2, vte.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    g7f m2 = m(i19);
                    Class cls20 = o7f.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += vte.h(i22, (zne) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    s3fVar.getClass();
                    s3f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = ute.a(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = ute.a(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = vte.o(A(j2, obj)) + vte.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = vte.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = vte.t(i22 << 3);
                        f = vte.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = vte.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = vte.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = ute.a(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof bte) {
                            i5 = vte.i(i22, (bte) object3);
                            i20 += i5;
                        } else {
                            t3 = vte.t(i22 << 3);
                            f2 = vte.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = o7f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = vte.i(i22, (bte) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = vte.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = vte.t(i22 << 3);
                        f2 = vte.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = ute.a(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = ute.a(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = vte.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = vte.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = vte.h(i22, (zne) unsafe.getObject(obj, j2), m(i19));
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
            v9fVar2 = v9fVar;
        }
        v9fVar2.getClass();
        return ((xxe) obj).zzb.d() + i20;
    }
}
