package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class f2f implements l4f {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ele e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final h3f j;
    public final nye k;
    public final a7f l;
    public final w0f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public f2f(int[] iArr, Object[] objArr, int i, int i2, ele eleVar, boolean z, int[] iArr2, int i3, int i4, h3f h3fVar, nye nyeVar, a7f a7fVar, kse kseVar, w0f w0fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = h3fVar;
        this.k = nyeVar;
        this.l = a7fVar;
        this.e = eleVar;
        this.m = w0fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) x7f.l(obj, j)).longValue();
    }

    public static e7f B(Object obj) {
        bve bveVar = (bve) obj;
        e7f e7fVar = bveVar.zzb;
        if (e7fVar == e7f.f) {
            e7f b = e7f.b();
            bveVar.zzb = b;
            return b;
        }
        return e7fVar;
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
            uj4.l(b00.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.f2f l(defpackage.g4f r33, defpackage.h3f r34, defpackage.nye r35, defpackage.a7f r36, defpackage.kse r37, defpackage.w0f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.l(g4f, h3f, nye, a7f, kse, w0f):f2f");
    }

    public static void n(int i, Object obj, dcd dcdVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            zqe zqeVar = (zqe) dcdVar.b;
            zqeVar.c(i, 2);
            byte[] bArr = zqeVar.b;
            int i2 = zqeVar.d;
            try {
                int t = zqe.t(str.length() * 3);
                int t2 = zqe.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    zqeVar.d = i3;
                    int b = e8f.a.b(str, bArr, i3, zqeVar.e());
                    zqeVar.d = i2;
                    zqeVar.g((b - i2) - t2);
                    zqeVar.d = b;
                    return;
                }
                zqeVar.g(e8f.a(str));
                zqeVar.d = e8f.a.b(str, bArr, zqeVar.d, zqeVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new are(e);
            } catch (n8f e2) {
                zqeVar.d = i2;
                zqe.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(uve.a);
                try {
                    zqeVar.g(bytes.length);
                    zqeVar.k(bytes, 0, bytes.length);
                    return;
                } catch (are e3) {
                    throw e3;
                } catch (IndexOutOfBoundsException e4) {
                    throw new are(e4);
                }
            }
        }
        dcdVar.b(i, (gqe) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) x7f.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.a(java.lang.Object):boolean");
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
            Object l = x7f.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((o0f) l).a = false;
                x7f.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((bve) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, iid iidVar) {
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
        f2f f2fVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        iid iidVar2 = iidVar;
        if (f2fVar.f) {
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
                        i22 = y9f.d(i23, bArr2, i22, iidVar2);
                        i23 = iidVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = f2fVar.d;
                    int i28 = f2fVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = f2fVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = f2fVar.s(i25, 0);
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
                        int[] iArr = f2fVar.a;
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
                                        x7f.c.m(obj5, j, Double.longBitsToDouble(y9f.j(i24, bArr2)));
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
                                        x7f.c.n(obj5, j, Float.intBitsToFloat(y9f.a(i24, bArr2)));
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
                                        i11 = y9f.i(bArr2, i24, iidVar2);
                                        unsafe.putLong(obj5, j, iidVar2.b);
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
                                        int h = y9f.h(bArr2, i24, iidVar2);
                                        unsafe.putInt(obj5, j, iidVar2.a);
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
                                        unsafe.putLong(obj5, j, y9f.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, y9f.a(i24, bArr2));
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
                                        i17 = y9f.i(bArr2, i24, iidVar2);
                                        if (iidVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        x7f.c.o(obj5, j, z);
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
                                            i17 = y9f.k(bArr2, i24, iidVar2);
                                        } else {
                                            i17 = y9f.l(bArr2, i24, iidVar2);
                                        }
                                        unsafe.putObject(obj5, j, iidVar2.c);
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
                                        i17 = y9f.g(f2fVar.m(i30), bArr2, i24, i16, iidVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = iidVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, uve.b(object, obj6));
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
                                        i17 = y9f.m(bArr2, i24, iidVar2);
                                        unsafe.putObject(obj5, j, iidVar2.c);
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
                                        i17 = y9f.h(bArr2, i24, iidVar2);
                                        unsafe.putInt(obj5, j, iidVar2.a);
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
                                        i17 = y9f.h(bArr2, i24, iidVar2);
                                        unsafe.putInt(obj5, j, faf.a(iidVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = y9f.i(bArr2, i24, iidVar2);
                                        long j2 = iidVar2.b;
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
                                    ywe yweVar = (ywe) unsafe.getObject(obj7, j);
                                    if (!yweVar.zza()) {
                                        int size = yweVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        yweVar = yweVar.zza(i14);
                                        unsafe.putObject(obj7, j, yweVar);
                                    }
                                    i17 = y9f.e(f2fVar.m(i30), i33, bArr2, i24, i16, yweVar, iidVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    iidVar2 = iidVar;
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
                                    i15 = f2fVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, iidVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        iidVar2 = iidVar;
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
                                            f2fVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = f2fVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, iidVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            f2fVar = this;
                                            iidVar2 = iidVar;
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
                    iidVar2 = iidVar;
                    i17 = y9f.c(i5, bArr, i7, i2, B(obj2), iidVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    f2fVar = this;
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
            j(obj5, bArr, i, i16, 0, iidVar);
        }
    }

    @Override
    public final void d(bve bveVar, bve bveVar2) {
        bve bveVar3;
        bveVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            tcc tccVar = x7f.c;
                            tccVar.m(bveVar3, j, tccVar.t(j, bveVar2));
                            u(bveVar3, i);
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 1:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            tcc tccVar2 = x7f.c;
                            tccVar2.n(bveVar3, j, tccVar2.r(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 2:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c.a.putLong(bveVar3, j, x7f.g(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 3:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c.a.putLong(bveVar3, j, x7f.g(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 4:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 5:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c.a.putLong(bveVar3, j, x7f.g(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 6:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 7:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            tcc tccVar3 = x7f.c;
                            tccVar3.o(bveVar3, j, tccVar3.q(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 8:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.d(j, bveVar3, x7f.l(bveVar2, j));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 9:
                        bveVar3 = bveVar;
                        p(bveVar3, bveVar2, i);
                        continue;
                        i += 3;
                        bveVar = bveVar3;
                    case 10:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.d(j, bveVar3, x7f.l(bveVar2, j));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 11:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 12:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 13:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 14:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c.a.putLong(bveVar3, j, x7f.g(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 15:
                        bveVar3 = bveVar;
                        if (r(i, bveVar2)) {
                            x7f.c(j, bveVar3, x7f.b(j, bveVar2));
                            u(bveVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        bveVar = bveVar3;
                    case 16:
                        if (r(i, bveVar2)) {
                            bveVar3 = bveVar;
                            x7f.c.a.putLong(bveVar3, j, x7f.g(j, bveVar2));
                            u(bveVar3, i);
                            continue;
                            i += 3;
                            bveVar = bveVar3;
                        }
                        break;
                    case 17:
                        p(bveVar, bveVar2, i);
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
                        this.k.a(bveVar, bveVar2, j);
                        break;
                    case 50:
                        Class cls = t4f.a;
                        Object l = x7f.l(bveVar, j);
                        Object l2 = x7f.l(bveVar2, j);
                        this.m.getClass();
                        x7f.d(j, bveVar, w0f.a(l, l2));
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
                        if (q(i2, i, bveVar2)) {
                            x7f.d(j, bveVar, x7f.l(bveVar2, j));
                            x7f.c(iArr[i + 2] & 1048575, bveVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(bveVar, bveVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, bveVar2)) {
                            x7f.d(j, bveVar, x7f.l(bveVar2, j));
                            x7f.c(iArr[i + 2] & 1048575, bveVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(bveVar, bveVar2, i);
                        break;
                }
                bveVar3 = bveVar;
                i += 3;
                bveVar = bveVar3;
            } else {
                t4f.h(this.l, bveVar, bveVar2);
                return;
            }
        }
    }

    @Override
    public final void e(Object obj, dcd dcdVar) {
        int i;
        int i2;
        int i3;
        int i4;
        dcdVar.getClass();
        zqe zqeVar = (zqe) dcdVar.b;
        boolean z = this.f;
        a7f a7fVar = this.l;
        w0f w0fVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(x7f.c.t(y & 1048575, obj));
                            zqeVar.c(i8, 1);
                            zqeVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(x7f.c.r(y & 1048575, obj));
                            zqeVar.c(i8, 5);
                            zqeVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = x7f.g(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = x7f.g(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = x7f.g(y & 1048575, obj);
                            zqeVar.c(i8, 1);
                            zqeVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 5);
                            zqeVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = x7f.c.q(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, x7f.l(obj, y & 1048575), dcdVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            dcdVar.a(i8, x7f.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            dcdVar.b(i8, (gqe) x7f.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 5);
                            zqeVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = x7f.g(y & 1048575, obj);
                            zqeVar.c(i8, 1);
                            zqeVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = x7f.b(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = x7f.g(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            dcdVar.c(i8, x7f.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        t4f.g(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 19:
                        t4f.n(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 20:
                        t4f.q(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 21:
                        t4f.s(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 22:
                        t4f.B(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 23:
                        t4f.w(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 24:
                        t4f.G(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 25:
                        t4f.J(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 26:
                        t4f.e(i8, (List) x7f.l(obj, y & 1048575), dcdVar);
                        break;
                    case 27:
                        t4f.f(i8, (List) x7f.l(obj, y & 1048575), dcdVar, m(i7));
                        break;
                    case 28:
                        t4f.l(i8, (List) x7f.l(obj, y & 1048575), dcdVar);
                        break;
                    case 29:
                        t4f.E(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 30:
                        t4f.I(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 31:
                        t4f.H(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 32:
                        t4f.y(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 33:
                        t4f.F(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 34:
                        t4f.u(i8, (List) x7f.l(obj, y & 1048575), dcdVar, false);
                        break;
                    case 35:
                        t4f.g(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 36:
                        t4f.n(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 37:
                        t4f.q(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 38:
                        t4f.s(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 39:
                        t4f.B(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 40:
                        t4f.w(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 41:
                        t4f.G(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 42:
                        t4f.J(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 43:
                        t4f.E(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 44:
                        t4f.I(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 45:
                        t4f.H(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 46:
                        t4f.y(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 47:
                        t4f.F(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 48:
                        t4f.u(i8, (List) x7f.l(obj, y & 1048575), dcdVar, true);
                        break;
                    case 49:
                        t4f.m(i8, (List) x7f.l(obj, y & 1048575), dcdVar, m(i7));
                        break;
                    case 50:
                        if (x7f.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            w0fVar.getClass();
                            if (t != null) {
                                wtb.o();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) x7f.l(obj, y & 1048575)).doubleValue());
                            zqeVar.c(i8, 1);
                            zqeVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) x7f.l(obj, y & 1048575)).floatValue());
                            zqeVar.c(i8, 5);
                            zqeVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            zqeVar.c(i8, 1);
                            zqeVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            zqeVar.c(i8, 5);
                            zqeVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) x7f.l(obj, y & 1048575)).booleanValue();
                            zqeVar.c(i8, 0);
                            zqeVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, x7f.l(obj, y & 1048575), dcdVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            dcdVar.a(i8, x7f.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            dcdVar.b(i8, (gqe) x7f.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            zqeVar.c(i8, 5);
                            zqeVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            zqeVar.c(i8, 1);
                            zqeVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            zqeVar.c(i8, 0);
                            zqeVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            dcdVar.c(i8, x7f.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            a7fVar.getClass();
            ((bve) obj).zzb.c(dcdVar);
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
            a7f a7fVar2 = a7fVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(x7f.c.t(j, obj));
                        i3 = 1;
                        zqeVar.c(i12, 1);
                        zqeVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(x7f.c.r(j, obj));
                        zqeVar.c(i12, 5);
                        zqeVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        zqeVar.c(i12, 1);
                        zqeVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 5);
                        zqeVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = x7f.c.q(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), dcdVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        dcdVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        dcdVar.b(i12, (gqe) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 5);
                        zqeVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        zqeVar.c(i12, 1);
                        zqeVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        zqeVar.c(i12, 0);
                        zqeVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        dcdVar.c(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    t4f.g(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 19:
                    t4f.n(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 20:
                    t4f.q(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 21:
                    t4f.s(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 22:
                    t4f.B(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 23:
                    t4f.w(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 24:
                    t4f.G(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 25:
                    t4f.J(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 26:
                    t4f.e(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar);
                    i3 = 1;
                    break;
                case 27:
                    t4f.f(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    t4f.l(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar);
                    i3 = 1;
                    break;
                case 29:
                    t4f.E(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 30:
                    t4f.I(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 31:
                    t4f.H(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 32:
                    t4f.y(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 33:
                    t4f.F(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 34:
                    t4f.u(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    t4f.g(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    t4f.n(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    t4f.q(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    t4f.s(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    t4f.B(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    t4f.w(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    t4f.G(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    t4f.J(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    t4f.E(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    t4f.I(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    t4f.H(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    t4f.y(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    t4f.F(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    t4f.u(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, true);
                    i3 = i4;
                    break;
                case 49:
                    t4f.m(iArr[i9], (List) unsafe.getObject(obj, j), dcdVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        w0fVar.getClass();
                        if (t2 != null) {
                            wtb.o();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) x7f.l(obj, j)).doubleValue());
                        zqeVar.c(i12, 1);
                        zqeVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) x7f.l(obj, j)).floatValue());
                        zqeVar.c(i12, 5);
                        zqeVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        zqeVar.c(i12, 1);
                        zqeVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        zqeVar.c(i12, 5);
                        zqeVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) x7f.l(obj, j)).booleanValue();
                        zqeVar.c(i12, 0);
                        zqeVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), dcdVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        dcdVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        dcdVar.b(i12, (gqe) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        zqeVar.c(i12, 5);
                        zqeVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        zqeVar.c(i12, i15);
                        zqeVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        zqeVar.c(i12, 0);
                        zqeVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        dcdVar.c(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            a7fVar = a7fVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        a7fVar.getClass();
        ((bve) obj).zzb.c(dcdVar);
    }

    @Override
    public final boolean f(defpackage.bve r12, defpackage.bve r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.f(bve, bve):boolean");
    }

    @Override
    public final int g(defpackage.bve r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.g(bve):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, iid iidVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(y9f.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(y9f.a(i10, bArr))));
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
                i11 = y9f.i(bArr, i, iidVar);
                unsafe.putObject(obj, j, Long.valueOf(iidVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = y9f.h(bArr, i, iidVar);
                unsafe.putObject(obj, j, Integer.valueOf(iidVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(y9f.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(y9f.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = y9f.i(bArr, i, iidVar);
                if (iidVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = y9f.h(bArr, i, iidVar);
                int i12 = iidVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!e8f.a.c(h, h + i12, bArr)) {
                            throw twe.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, uve.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = y9f.g(m(i8), bArr, i, i2, iidVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = iidVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, uve.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = y9f.m(bArr, i, iidVar);
                unsafe.putObject(obj, j, iidVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = y9f.h(bArr, i, iidVar);
                int i13 = iidVar.a;
                oae w = w(i8);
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
                i11 = y9f.h(bArr, i, iidVar);
                unsafe.putObject(obj, j, Integer.valueOf(faf.a(iidVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = y9f.i(bArr, i, iidVar);
                long j3 = iidVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = y9f.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, iidVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = iidVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, uve.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.iid r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, iid):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, iid iidVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        f2f f2fVar;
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
        iid iidVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        f2f f2fVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        iid iidVar3 = iidVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = f2fVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = y9f.d(i28, bArr4, i27, iidVar3);
                    i28 = iidVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = f2fVar2.d;
                int i34 = f2fVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : f2fVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = f2fVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    x7f.c.m(obj4, j, Double.longBitsToDouble(y9f.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    x7f.c.n(obj4, j, Float.intBitsToFloat(y9f.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = y9f.i(bArr, i14, iidVar2);
                                    unsafe2.putLong(obj4, j, iidVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = y9f.h(bArr, i14, iidVar2);
                                    unsafe2.putInt(obj4, j, iidVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, y9f.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, y9f.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = y9f.i(bArr2, i15, iidVar2);
                                    x7f.c.o(obj4, j, iidVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = y9f.k(bArr2, i15, iidVar2);
                                    } else {
                                        i21 = y9f.l(bArr2, i15, iidVar2);
                                    }
                                    unsafe2.putObject(obj4, j, iidVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = y9f.g(f2fVar2.m(i11), bArr3, i15, i16, iidVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, iidVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, uve.b(unsafe2.getObject(obj4, j), iidVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = y9f.m(bArr3, i15, iidVar2);
                                    unsafe2.putObject(obj4, j, iidVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = y9f.h(bArr3, i15, iidVar2);
                                    int i46 = iidVar2.a;
                                    oae w = f2fVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        iidVar3 = iidVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        iidVar3 = iidVar2;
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
                                    f2fVar = f2fVar2;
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
                                iidVar2 = iidVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = y9f.h(bArr3, i15, iidVar2);
                                    unsafe2.putInt(obj4, j, faf.a(iidVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    iidVar3 = iidVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    f2fVar = f2fVar2;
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
                                    int i47 = y9f.i(bArr, i15, iidVar);
                                    int i48 = i7;
                                    long j2 = iidVar.b;
                                    iidVar2 = iidVar;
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
                                    iidVar3 = iidVar2;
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
                                    f2fVar = f2fVar2;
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
                                    i21 = y9f.f(f2fVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, iidVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, iidVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, uve.b(unsafe3.getObject(obj4, j), iidVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    iidVar3 = iidVar;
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
                                    f2fVar = f2fVar2;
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
                                f2fVar = f2fVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        iid iidVar4 = iidVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                ywe yweVar = (ywe) unsafe3.getObject(obj4, j);
                                if (!yweVar.zza()) {
                                    int size = yweVar.size();
                                    yweVar = yweVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, yweVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                iidVar3 = iidVar;
                                i21 = y9f.e(f2fVar2.m(i11), i8, bArr, i29, i2, yweVar, iidVar4);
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
                                f2fVar = f2fVar2;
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
                            h = f2fVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, iidVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                f2fVar = f2fVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                iidVar3 = iidVar;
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
                                    f2fVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                f2fVar = f2fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = f2fVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, iidVar);
                                f2fVar = f2fVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    iidVar3 = iidVar;
                                    i22 = i9;
                                    i21 = h;
                                    f2fVar2 = f2fVar;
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
                    iidVar3 = iidVar;
                    i20 = i2;
                    i22 = i9;
                    f2fVar2 = f2fVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = y9f.c(i8, bArr4, i10, i2, B(obj2), iidVar);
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
                f2fVar = f2fVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = f2fVar.h; i52 < f2fVar.i; i52++) {
            int i53 = f2fVar.g[i52];
            int i54 = iArr[i53];
            Object l = x7f.l(obj2, f2fVar.y(i53) & 1048575);
            if (l != null && f2fVar.w(i53) != null) {
                f2fVar.m.getClass();
                o0f o0fVar = (o0f) l;
                if (f2fVar.t(i53) != null) {
                    wtb.o();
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

    public final l4f m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        l4f l4fVar = (l4f) objArr[i2];
        if (l4fVar != null) {
            return l4fVar;
        }
        l4f a = t3f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        o0f o0fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((o0f) object).a) {
            o0f o0fVar2 = o0f.b;
            if (o0fVar2.isEmpty()) {
                o0fVar = new o0f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(o0fVar2);
                linkedHashMap.a = true;
                o0fVar = linkedHashMap;
            }
            w0f.a(o0fVar, object);
            unsafe.putObject(obj, j, o0fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(bve bveVar, bve bveVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, bveVar2)) {
            Object l = x7f.l(bveVar, y);
            Object l2 = x7f.l(bveVar2, y);
            if (l != null && l2 != null) {
                x7f.d(y, bveVar, uve.b(l, l2));
                u(bveVar, i);
            } else if (l2 != null) {
                x7f.d(y, bveVar, l2);
                u(bveVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (x7f.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2f.r(int, java.lang.Object):boolean");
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

    public final void u(bve bveVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        x7f.c(j, bveVar, x7f.b(j, bveVar) | (1 << (i2 >>> 20)));
    }

    public final void v(bve bveVar, bve bveVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, bveVar2)) {
            if (q(i2, i, bveVar)) {
                obj = x7f.l(bveVar, j);
            } else {
                obj = null;
            }
            Object l = x7f.l(bveVar2, j);
            if (obj != null && l != null) {
                x7f.d(j, bveVar, uve.b(obj, l));
                x7f.c(iArr[i + 2] & 1048575, bveVar, i2);
            } else if (l != null) {
                x7f.d(j, bveVar, l);
                x7f.c(iArr[i + 2] & 1048575, bveVar, i2);
            }
        }
    }

    public final oae w(int i) {
        return (oae) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(bve bveVar, bve bveVar2, int i) {
        if (r(i, bveVar) == r(i, bveVar2)) {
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
        return ((bve) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        a7f a7fVar;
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
        a7f a7fVar2 = this.l;
        w0f w0fVar = this.m;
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
                if (i12 >= mte.b.a && i12 <= mte.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = mqb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = mqb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = x7f.g(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = zqe.n(i14, x7f.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = x7f.b(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = zqe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = zqe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = mqb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = x7f.l(obj, j);
                            if (l instanceof gqe) {
                                n2 = zqe.i(i14, (gqe) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = zqe.t(i14 << 3);
                                o3 = zqe.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = t4f.a(i14, x7f.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = zqe.i(i14, (gqe) x7f.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = zqe.s(i14, x7f.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = x7f.b(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = mqb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = mqb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = zqe.u(i14, x7f.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = zqe.q(i14, x7f.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = zqe.h(i14, (ele) x7f.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = t4f.C(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = t4f.z(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) x7f.l(obj, j);
                        Class cls = t4f.a;
                        if (list.size() != 0) {
                            n2 = a2f.a(i14, list.size(), t4f.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) x7f.l(obj, j);
                        Class cls2 = t4f.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = a2f.a(i14, size, t4f.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) x7f.l(obj, j);
                        Class cls3 = t4f.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = a2f.a(i14, size2, t4f.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = t4f.C(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = t4f.z(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = t4f.a;
                        int size3 = ((List) x7f.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (zqe.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = t4f.j(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = t4f.b(i14, (List) x7f.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = t4f.o(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) x7f.l(obj, j);
                        Class cls5 = t4f.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = a2f.a(i14, size4, t4f.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) x7f.l(obj, j);
                        Class cls6 = t4f.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = a2f.a(i14, size5, t4f.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = t4f.z(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = t4f.C(i14, (List) x7f.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) x7f.l(obj, j);
                        Class cls7 = t4f.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = a2f.a(i14, size6, t4f.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) x7f.l(obj, j);
                        Class cls8 = t4f.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = a2f.a(i14, size7, t4f.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = t4f.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = a2f.b(D, zqe.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = t4f.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = a2f.b(A, zqe.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = t4f.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = a2f.b(c, zqe.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = t4f.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = a2f.b(k, zqe.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = t4f.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = a2f.b(t5, zqe.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = t4f.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = a2f.b(D2, zqe.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = t4f.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = a2f.b(A2, zqe.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = t4f.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = a2f.b(size8, zqe.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = t4f.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = a2f.b(v, zqe.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = t4f.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = a2f.b(r, zqe.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = t4f.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = a2f.b(A3, zqe.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = t4f.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = a2f.b(D3, zqe.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = t4f.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = a2f.b(x, zqe.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = t4f.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = a2f.b(p, zqe.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) x7f.l(obj, j);
                        l4f m = m(i10);
                        Class cls10 = t4f.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = zqe.h(i14, (ele) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = x7f.l(obj, j);
                        Object t6 = t(i10);
                        w0fVar.getClass();
                        w0f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = mqb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = mqb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = mqb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = x7f.l(obj, j);
                            if (l3 instanceof gqe) {
                                n2 = zqe.i(i14, (gqe) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = zqe.t(i14 << 3);
                                o3 = zqe.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = t4f.a(i14, x7f.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.i(i14, (gqe) x7f.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = zqe.t(i14 << 3);
                            o3 = zqe.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = mqb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = mqb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = zqe.h(i14, (ele) x7f.l(obj, j), m(i10));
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
            a7fVar2.getClass();
            return ((bve) obj).zzb.d() + i11;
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
                a7fVar = a7fVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                a7fVar = a7fVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = mqb.A(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = mqb.A(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zqe.o(unsafe.getLong(obj, j2)) + zqe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zqe.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zqe.p(unsafe.getInt(obj, j2)) + zqe.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zqe.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = zqe.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = mqb.A(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof gqe) {
                            i3 = zqe.i(i22, (gqe) object);
                            i20 += i3;
                        } else {
                            t = zqe.t(i22 << 3);
                            f = zqe.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = t4f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = zqe.i(i22, (gqe) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = zqe.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = zqe.t(i22 << 3);
                        f = zqe.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = mqb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = mqb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = zqe.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = zqe.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = zqe.h(i22, (ele) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = t4f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = t4f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = t4f.a;
                    if (list9.size() != 0) {
                        i3 = a2f.a(i22, list9.size(), t4f.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = t4f.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = a2f.a(i22, size10, t4f.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = t4f.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = a2f.a(i22, size11, t4f.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = t4f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = t4f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = t4f.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (zqe.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = t4f.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = t4f.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = t4f.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = t4f.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = a2f.a(i22, size13, t4f.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = t4f.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = a2f.a(i22, size14, t4f.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = t4f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = t4f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = t4f.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = a2f.a(i22, size15, t4f.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = t4f.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = a2f.a(i22, size16, t4f.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = t4f.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = a2f.b(D4, zqe.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = t4f.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = a2f.b(A5, zqe.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = t4f.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = a2f.b(c2, zqe.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = t4f.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = a2f.b(k2, zqe.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = t4f.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = a2f.b(t7, zqe.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = t4f.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = a2f.b(D5, zqe.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = t4f.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = a2f.b(A6, zqe.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = t4f.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = a2f.b(size17, zqe.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = t4f.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = a2f.b(v2, zqe.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = t4f.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = a2f.b(r2, zqe.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = t4f.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = a2f.b(A7, zqe.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = t4f.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = a2f.b(D6, zqe.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = t4f.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = a2f.b(x2, zqe.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = t4f.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = a2f.b(p2, zqe.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    l4f m2 = m(i19);
                    Class cls20 = t4f.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += zqe.h(i22, (ele) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    w0fVar.getClass();
                    w0f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = mqb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = mqb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = zqe.o(A(j2, obj)) + zqe.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = zqe.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = zqe.t(i22 << 3);
                        f = zqe.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = zqe.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = zqe.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = mqb.A(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof gqe) {
                            i5 = zqe.i(i22, (gqe) object3);
                            i20 += i5;
                        } else {
                            t3 = zqe.t(i22 << 3);
                            f2 = zqe.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = t4f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = zqe.i(i22, (gqe) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = zqe.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = zqe.t(i22 << 3);
                        f2 = zqe.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = mqb.A(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = mqb.A(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = zqe.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = zqe.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = zqe.h(i22, (ele) unsafe.getObject(obj, j2), m(i19));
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
            a7fVar2 = a7fVar;
        }
        a7fVar2.getClass();
        return ((bve) obj).zzb.d() + i20;
    }
}
