package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class jaf implements pcf {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ite e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final lbf j;
    public final r6f k;
    public final eff l;
    public final a9f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public jaf(int[] iArr, Object[] objArr, int i, int i2, ite iteVar, boolean z, int[] iArr2, int i3, int i4, lbf lbfVar, r6f r6fVar, eff effVar, o0f o0fVar, a9f a9fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = lbfVar;
        this.k = r6fVar;
        this.l = effVar;
        this.e = iteVar;
        this.m = a9fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) bgf.l(obj, j)).longValue();
    }

    public static iff B(Object obj) {
        f3f f3fVar = (f3f) obj;
        iff iffVar = f3fVar.zzb;
        if (iffVar == iff.f) {
            iff b = iff.b();
            f3fVar.zzb = b;
            return b;
        }
        return iffVar;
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
            lm4.j(o40.l(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.jaf l(defpackage.kcf r33, defpackage.lbf r34, defpackage.r6f r35, defpackage.eff r36, defpackage.o0f r37, defpackage.a9f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.l(kcf, lbf, r6f, eff, o0f, a9f):jaf");
    }

    public static void n(int i, Object obj, xid xidVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            dze dzeVar = (dze) xidVar.b;
            dzeVar.c(i, 2);
            byte[] bArr = dzeVar.b;
            int i2 = dzeVar.d;
            try {
                int t = dze.t(str.length() * 3);
                int t2 = dze.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    dzeVar.d = i3;
                    int b = jgf.a.b(str, bArr, i3, dzeVar.e());
                    dzeVar.d = i2;
                    dzeVar.g((b - i2) - t2);
                    dzeVar.d = b;
                    return;
                }
                dzeVar.g(jgf.a(str));
                dzeVar.d = jgf.a.b(str, bArr, dzeVar.d, dzeVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new eze(e);
            } catch (rgf e2) {
                dzeVar.d = i2;
                dze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(y3f.a);
                try {
                    dzeVar.g(bytes.length);
                    dzeVar.k(bytes, 0, bytes.length);
                    return;
                } catch (eze e3) {
                    throw e3;
                } catch (IndexOutOfBoundsException e4) {
                    throw new eze(e4);
                }
            }
        }
        xidVar.i(i, (kye) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) bgf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.a(java.lang.Object):boolean");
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
            Object l = bgf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((s8f) l).a = false;
                bgf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((f3f) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, oqd oqdVar) {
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
        jaf jafVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        oqd oqdVar2 = oqdVar;
        if (jafVar.f) {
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
                        i22 = kif.d(i23, bArr2, i22, oqdVar2);
                        i23 = oqdVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = jafVar.d;
                    int i28 = jafVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = jafVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = jafVar.s(i25, 0);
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
                        int[] iArr = jafVar.a;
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
                                        bgf.c.m(obj5, j, Double.longBitsToDouble(kif.j(i24, bArr2)));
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
                                        bgf.c.n(obj5, j, Float.intBitsToFloat(kif.a(i24, bArr2)));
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
                                        i11 = kif.i(bArr2, i24, oqdVar2);
                                        unsafe.putLong(obj5, j, oqdVar2.b);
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
                                        int h = kif.h(bArr2, i24, oqdVar2);
                                        unsafe.putInt(obj5, j, oqdVar2.a);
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
                                        unsafe.putLong(obj5, j, kif.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, kif.a(i24, bArr2));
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
                                        i17 = kif.i(bArr2, i24, oqdVar2);
                                        if (oqdVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        bgf.c.o(obj5, j, z);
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
                                            i17 = kif.k(bArr2, i24, oqdVar2);
                                        } else {
                                            i17 = kif.l(bArr2, i24, oqdVar2);
                                        }
                                        unsafe.putObject(obj5, j, oqdVar2.c);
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
                                        i17 = kif.g(jafVar.m(i30), bArr2, i24, i16, oqdVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = oqdVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, y3f.b(object, obj6));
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
                                        i17 = kif.m(bArr2, i24, oqdVar2);
                                        unsafe.putObject(obj5, j, oqdVar2.c);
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
                                        i17 = kif.h(bArr2, i24, oqdVar2);
                                        unsafe.putInt(obj5, j, oqdVar2.a);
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
                                        i17 = kif.h(bArr2, i24, oqdVar2);
                                        unsafe.putInt(obj5, j, cjf.a(oqdVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = kif.i(bArr2, i24, oqdVar2);
                                        long j2 = oqdVar2.b;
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
                                    c5f c5fVar = (c5f) unsafe.getObject(obj7, j);
                                    if (!c5fVar.zza()) {
                                        int size = c5fVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        c5fVar = c5fVar.zza(i14);
                                        unsafe.putObject(obj7, j, c5fVar);
                                    }
                                    i17 = kif.e(jafVar.m(i30), i33, bArr2, i24, i16, c5fVar, oqdVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    oqdVar2 = oqdVar;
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
                                    i15 = jafVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, oqdVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        oqdVar2 = oqdVar;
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
                                            jafVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = jafVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, oqdVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            jafVar = this;
                                            oqdVar2 = oqdVar;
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
                    oqdVar2 = oqdVar;
                    i17 = kif.c(i5, bArr, i7, i2, B(obj2), oqdVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    jafVar = this;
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
            j(obj5, bArr, i, i16, 0, oqdVar);
        }
    }

    @Override
    public final void d(f3f f3fVar, f3f f3fVar2) {
        f3f f3fVar3;
        f3fVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            kkc kkcVar = bgf.c;
                            kkcVar.m(f3fVar3, j, kkcVar.t(j, f3fVar2));
                            u(f3fVar3, i);
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 1:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            kkc kkcVar2 = bgf.c;
                            kkcVar2.n(f3fVar3, j, kkcVar2.r(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 2:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c.a.putLong(f3fVar3, j, bgf.g(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 3:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c.a.putLong(f3fVar3, j, bgf.g(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 4:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 5:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c.a.putLong(f3fVar3, j, bgf.g(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 6:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 7:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            kkc kkcVar3 = bgf.c;
                            kkcVar3.o(f3fVar3, j, kkcVar3.q(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 8:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.d(j, f3fVar3, bgf.l(f3fVar2, j));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 9:
                        f3fVar3 = f3fVar;
                        p(f3fVar3, f3fVar2, i);
                        continue;
                        i += 3;
                        f3fVar = f3fVar3;
                    case 10:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.d(j, f3fVar3, bgf.l(f3fVar2, j));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 11:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 12:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 13:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 14:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c.a.putLong(f3fVar3, j, bgf.g(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 15:
                        f3fVar3 = f3fVar;
                        if (r(i, f3fVar2)) {
                            bgf.c(j, f3fVar3, bgf.b(j, f3fVar2));
                            u(f3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        f3fVar = f3fVar3;
                    case 16:
                        if (r(i, f3fVar2)) {
                            f3fVar3 = f3fVar;
                            bgf.c.a.putLong(f3fVar3, j, bgf.g(j, f3fVar2));
                            u(f3fVar3, i);
                            continue;
                            i += 3;
                            f3fVar = f3fVar3;
                        }
                        break;
                    case 17:
                        p(f3fVar, f3fVar2, i);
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
                        this.k.a(f3fVar, f3fVar2, j);
                        break;
                    case 50:
                        Class cls = xcf.a;
                        Object l = bgf.l(f3fVar, j);
                        Object l2 = bgf.l(f3fVar2, j);
                        this.m.getClass();
                        bgf.d(j, f3fVar, a9f.a(l, l2));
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
                        if (q(i2, i, f3fVar2)) {
                            bgf.d(j, f3fVar, bgf.l(f3fVar2, j));
                            bgf.c(iArr[i + 2] & 1048575, f3fVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(f3fVar, f3fVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, f3fVar2)) {
                            bgf.d(j, f3fVar, bgf.l(f3fVar2, j));
                            bgf.c(iArr[i + 2] & 1048575, f3fVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(f3fVar, f3fVar2, i);
                        break;
                }
                f3fVar3 = f3fVar;
                i += 3;
                f3fVar = f3fVar3;
            } else {
                xcf.h(this.l, f3fVar, f3fVar2);
                return;
            }
        }
    }

    @Override
    public final void e(Object obj, xid xidVar) {
        int i;
        int i2;
        int i3;
        int i4;
        xidVar.getClass();
        dze dzeVar = (dze) xidVar.b;
        boolean z = this.f;
        eff effVar = this.l;
        a9f a9fVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(bgf.c.t(y & 1048575, obj));
                            dzeVar.c(i8, 1);
                            dzeVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(bgf.c.r(y & 1048575, obj));
                            dzeVar.c(i8, 5);
                            dzeVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = bgf.g(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = bgf.g(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = bgf.g(y & 1048575, obj);
                            dzeVar.c(i8, 1);
                            dzeVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 5);
                            dzeVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = bgf.c.q(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, bgf.l(obj, y & 1048575), xidVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            xidVar.h(i8, bgf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            xidVar.i(i8, (kye) bgf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 5);
                            dzeVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = bgf.g(y & 1048575, obj);
                            dzeVar.c(i8, 1);
                            dzeVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = bgf.b(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = bgf.g(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            xidVar.k(i8, bgf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        xcf.g(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 19:
                        xcf.n(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 20:
                        xcf.q(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 21:
                        xcf.s(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 22:
                        xcf.B(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 23:
                        xcf.w(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 24:
                        xcf.G(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 25:
                        xcf.J(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 26:
                        xcf.e(i8, (List) bgf.l(obj, y & 1048575), xidVar);
                        break;
                    case 27:
                        xcf.f(i8, (List) bgf.l(obj, y & 1048575), xidVar, m(i7));
                        break;
                    case 28:
                        xcf.l(i8, (List) bgf.l(obj, y & 1048575), xidVar);
                        break;
                    case 29:
                        xcf.E(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 30:
                        xcf.I(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 31:
                        xcf.H(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 32:
                        xcf.y(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 33:
                        xcf.F(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 34:
                        xcf.u(i8, (List) bgf.l(obj, y & 1048575), xidVar, false);
                        break;
                    case 35:
                        xcf.g(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 36:
                        xcf.n(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 37:
                        xcf.q(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 38:
                        xcf.s(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 39:
                        xcf.B(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 40:
                        xcf.w(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 41:
                        xcf.G(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 42:
                        xcf.J(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 43:
                        xcf.E(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 44:
                        xcf.I(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 45:
                        xcf.H(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 46:
                        xcf.y(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 47:
                        xcf.F(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 48:
                        xcf.u(i8, (List) bgf.l(obj, y & 1048575), xidVar, true);
                        break;
                    case 49:
                        xcf.m(i8, (List) bgf.l(obj, y & 1048575), xidVar, m(i7));
                        break;
                    case 50:
                        if (bgf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            a9fVar.getClass();
                            if (t != null) {
                                pfc.e();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) bgf.l(obj, y & 1048575)).doubleValue());
                            dzeVar.c(i8, 1);
                            dzeVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) bgf.l(obj, y & 1048575)).floatValue());
                            dzeVar.c(i8, 5);
                            dzeVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            dzeVar.c(i8, 1);
                            dzeVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            dzeVar.c(i8, 5);
                            dzeVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) bgf.l(obj, y & 1048575)).booleanValue();
                            dzeVar.c(i8, 0);
                            dzeVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, bgf.l(obj, y & 1048575), xidVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            xidVar.h(i8, bgf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            xidVar.i(i8, (kye) bgf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            dzeVar.c(i8, 5);
                            dzeVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            dzeVar.c(i8, 1);
                            dzeVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            dzeVar.c(i8, 0);
                            dzeVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            xidVar.k(i8, bgf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            effVar.getClass();
            ((f3f) obj).zzb.c(xidVar);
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
            eff effVar2 = effVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(bgf.c.t(j, obj));
                        i3 = 1;
                        dzeVar.c(i12, 1);
                        dzeVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(bgf.c.r(j, obj));
                        dzeVar.c(i12, 5);
                        dzeVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        dzeVar.c(i12, 1);
                        dzeVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 5);
                        dzeVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = bgf.c.q(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), xidVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        xidVar.h(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        xidVar.i(i12, (kye) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 5);
                        dzeVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        dzeVar.c(i12, 1);
                        dzeVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        dzeVar.c(i12, 0);
                        dzeVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        xidVar.k(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    xcf.g(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 19:
                    xcf.n(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 20:
                    xcf.q(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 21:
                    xcf.s(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 22:
                    xcf.B(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 23:
                    xcf.w(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 24:
                    xcf.G(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 25:
                    xcf.J(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 26:
                    xcf.e(iArr[i9], (List) unsafe.getObject(obj, j), xidVar);
                    i3 = 1;
                    break;
                case 27:
                    xcf.f(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    xcf.l(iArr[i9], (List) unsafe.getObject(obj, j), xidVar);
                    i3 = 1;
                    break;
                case 29:
                    xcf.E(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 30:
                    xcf.I(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 31:
                    xcf.H(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 32:
                    xcf.y(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 33:
                    xcf.F(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 34:
                    xcf.u(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    xcf.g(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    xcf.n(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    xcf.q(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    xcf.s(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    xcf.B(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    xcf.w(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    xcf.G(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    xcf.J(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    xcf.E(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    xcf.I(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    xcf.H(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    xcf.y(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    xcf.F(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    xcf.u(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, true);
                    i3 = i4;
                    break;
                case 49:
                    xcf.m(iArr[i9], (List) unsafe.getObject(obj, j), xidVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        a9fVar.getClass();
                        if (t2 != null) {
                            pfc.e();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) bgf.l(obj, j)).doubleValue());
                        dzeVar.c(i12, 1);
                        dzeVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) bgf.l(obj, j)).floatValue());
                        dzeVar.c(i12, 5);
                        dzeVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        dzeVar.c(i12, 1);
                        dzeVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        dzeVar.c(i12, 5);
                        dzeVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) bgf.l(obj, j)).booleanValue();
                        dzeVar.c(i12, 0);
                        dzeVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), xidVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        xidVar.h(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        xidVar.i(i12, (kye) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        dzeVar.c(i12, 5);
                        dzeVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        dzeVar.c(i12, i15);
                        dzeVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        dzeVar.c(i12, 0);
                        dzeVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        xidVar.k(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            effVar = effVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        effVar.getClass();
        ((f3f) obj).zzb.c(xidVar);
    }

    @Override
    public final boolean f(defpackage.f3f r12, defpackage.f3f r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.f(f3f, f3f):boolean");
    }

    @Override
    public final int g(defpackage.f3f r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.g(f3f):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, oqd oqdVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(kif.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(kif.a(i10, bArr))));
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
                i11 = kif.i(bArr, i, oqdVar);
                unsafe.putObject(obj, j, Long.valueOf(oqdVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = kif.h(bArr, i, oqdVar);
                unsafe.putObject(obj, j, Integer.valueOf(oqdVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(kif.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(kif.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = kif.i(bArr, i, oqdVar);
                if (oqdVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = kif.h(bArr, i, oqdVar);
                int i12 = oqdVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!jgf.a.c(h, h + i12, bArr)) {
                            throw x4f.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, y3f.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = kif.g(m(i8), bArr, i, i2, oqdVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = oqdVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, y3f.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = kif.m(bArr, i, oqdVar);
                unsafe.putObject(obj, j, oqdVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = kif.h(bArr, i, oqdVar);
                int i13 = oqdVar.a;
                uie w = w(i8);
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
                i11 = kif.h(bArr, i, oqdVar);
                unsafe.putObject(obj, j, Integer.valueOf(cjf.a(oqdVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = kif.i(bArr, i, oqdVar);
                long j3 = oqdVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = kif.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, oqdVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = oqdVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, y3f.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.oqd r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, oqd):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, oqd oqdVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        jaf jafVar;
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
        oqd oqdVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        jaf jafVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        oqd oqdVar3 = oqdVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = jafVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = kif.d(i28, bArr4, i27, oqdVar3);
                    i28 = oqdVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = jafVar2.d;
                int i34 = jafVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : jafVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = jafVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    bgf.c.m(obj4, j, Double.longBitsToDouble(kif.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    bgf.c.n(obj4, j, Float.intBitsToFloat(kif.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = kif.i(bArr, i14, oqdVar2);
                                    unsafe2.putLong(obj4, j, oqdVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = kif.h(bArr, i14, oqdVar2);
                                    unsafe2.putInt(obj4, j, oqdVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, kif.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, kif.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = kif.i(bArr2, i15, oqdVar2);
                                    bgf.c.o(obj4, j, oqdVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = kif.k(bArr2, i15, oqdVar2);
                                    } else {
                                        i21 = kif.l(bArr2, i15, oqdVar2);
                                    }
                                    unsafe2.putObject(obj4, j, oqdVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = kif.g(jafVar2.m(i11), bArr3, i15, i16, oqdVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, oqdVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, y3f.b(unsafe2.getObject(obj4, j), oqdVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = kif.m(bArr3, i15, oqdVar2);
                                    unsafe2.putObject(obj4, j, oqdVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = kif.h(bArr3, i15, oqdVar2);
                                    int i46 = oqdVar2.a;
                                    uie w = jafVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        oqdVar3 = oqdVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        oqdVar3 = oqdVar2;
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
                                    jafVar = jafVar2;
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
                                oqdVar2 = oqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = kif.h(bArr3, i15, oqdVar2);
                                    unsafe2.putInt(obj4, j, cjf.a(oqdVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    oqdVar3 = oqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    jafVar = jafVar2;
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
                                    int i47 = kif.i(bArr, i15, oqdVar);
                                    int i48 = i7;
                                    long j2 = oqdVar.b;
                                    oqdVar2 = oqdVar;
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
                                    oqdVar3 = oqdVar2;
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
                                    jafVar = jafVar2;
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
                                    i21 = kif.f(jafVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, oqdVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, oqdVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, y3f.b(unsafe3.getObject(obj4, j), oqdVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    oqdVar3 = oqdVar;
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
                                    jafVar = jafVar2;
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
                                jafVar = jafVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        oqd oqdVar4 = oqdVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                c5f c5fVar = (c5f) unsafe3.getObject(obj4, j);
                                if (!c5fVar.zza()) {
                                    int size = c5fVar.size();
                                    c5fVar = c5fVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, c5fVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                oqdVar3 = oqdVar;
                                i21 = kif.e(jafVar2.m(i11), i8, bArr, i29, i2, c5fVar, oqdVar4);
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
                                jafVar = jafVar2;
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
                            h = jafVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, oqdVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                jafVar = jafVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                oqdVar3 = oqdVar;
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
                                    jafVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                jafVar = jafVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = jafVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, oqdVar);
                                jafVar = jafVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    oqdVar3 = oqdVar;
                                    i22 = i9;
                                    i21 = h;
                                    jafVar2 = jafVar;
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
                    oqdVar3 = oqdVar;
                    i20 = i2;
                    i22 = i9;
                    jafVar2 = jafVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = kif.c(i8, bArr4, i10, i2, B(obj2), oqdVar);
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
                jafVar = jafVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = jafVar.h; i52 < jafVar.i; i52++) {
            int i53 = jafVar.g[i52];
            int i54 = iArr[i53];
            Object l = bgf.l(obj2, jafVar.y(i53) & 1048575);
            if (l != null && jafVar.w(i53) != null) {
                jafVar.m.getClass();
                s8f s8fVar = (s8f) l;
                if (jafVar.t(i53) != null) {
                    pfc.e();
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

    public final pcf m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        pcf pcfVar = (pcf) objArr[i2];
        if (pcfVar != null) {
            return pcfVar;
        }
        pcf a = xbf.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        s8f s8fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((s8f) object).a) {
            s8f s8fVar2 = s8f.b;
            if (s8fVar2.isEmpty()) {
                s8fVar = new s8f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(s8fVar2);
                linkedHashMap.a = true;
                s8fVar = linkedHashMap;
            }
            a9f.a(s8fVar, object);
            unsafe.putObject(obj, j, s8fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(f3f f3fVar, f3f f3fVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, f3fVar2)) {
            Object l = bgf.l(f3fVar, y);
            Object l2 = bgf.l(f3fVar2, y);
            if (l != null && l2 != null) {
                bgf.d(y, f3fVar, y3f.b(l, l2));
                u(f3fVar, i);
            } else if (l2 != null) {
                bgf.d(y, f3fVar, l2);
                u(f3fVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (bgf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jaf.r(int, java.lang.Object):boolean");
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

    public final void u(f3f f3fVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        bgf.c(j, f3fVar, bgf.b(j, f3fVar) | (1 << (i2 >>> 20)));
    }

    public final void v(f3f f3fVar, f3f f3fVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, f3fVar2)) {
            if (q(i2, i, f3fVar)) {
                obj = bgf.l(f3fVar, j);
            } else {
                obj = null;
            }
            Object l = bgf.l(f3fVar2, j);
            if (obj != null && l != null) {
                bgf.d(j, f3fVar, y3f.b(obj, l));
                bgf.c(iArr[i + 2] & 1048575, f3fVar, i2);
            } else if (l != null) {
                bgf.d(j, f3fVar, l);
                bgf.c(iArr[i + 2] & 1048575, f3fVar, i2);
            }
        }
    }

    public final uie w(int i) {
        return (uie) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(f3f f3fVar, f3f f3fVar2, int i) {
        if (r(i, f3fVar) == r(i, f3fVar2)) {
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
        return ((f3f) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        eff effVar;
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
        eff effVar2 = this.l;
        a9f a9fVar = this.m;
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
                if (i12 >= q1f.b.a && i12 <= q1f.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = l4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = l4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = bgf.g(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = dze.n(i14, bgf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = bgf.b(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = dze.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = dze.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = l4c.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = bgf.l(obj, j);
                            if (l instanceof kye) {
                                n2 = dze.i(i14, (kye) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = dze.t(i14 << 3);
                                o3 = dze.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = xcf.a(i14, bgf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = dze.i(i14, (kye) bgf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = dze.s(i14, bgf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = bgf.b(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = l4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = l4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = dze.u(i14, bgf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = dze.q(i14, bgf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = dze.h(i14, (ite) bgf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = xcf.C(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = xcf.z(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) bgf.l(obj, j);
                        Class cls = xcf.a;
                        if (list.size() != 0) {
                            n2 = l4c.C(i14, list.size(), xcf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) bgf.l(obj, j);
                        Class cls2 = xcf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = l4c.C(i14, size, xcf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) bgf.l(obj, j);
                        Class cls3 = xcf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = l4c.C(i14, size2, xcf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = xcf.C(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = xcf.z(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = xcf.a;
                        int size3 = ((List) bgf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (dze.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = xcf.j(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = xcf.b(i14, (List) bgf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = xcf.o(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) bgf.l(obj, j);
                        Class cls5 = xcf.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = l4c.C(i14, size4, xcf.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) bgf.l(obj, j);
                        Class cls6 = xcf.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = l4c.C(i14, size5, xcf.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = xcf.z(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = xcf.C(i14, (List) bgf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) bgf.l(obj, j);
                        Class cls7 = xcf.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = l4c.C(i14, size6, xcf.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) bgf.l(obj, j);
                        Class cls8 = xcf.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = l4c.C(i14, size7, xcf.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = xcf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = eaf.b(D, dze.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = xcf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = eaf.b(A, dze.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = xcf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = eaf.b(c, dze.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = xcf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = eaf.b(k, dze.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = xcf.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = eaf.b(t5, dze.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = xcf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = eaf.b(D2, dze.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = xcf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = eaf.b(A2, dze.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = xcf.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = eaf.b(size8, dze.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = xcf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = eaf.b(v, dze.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = xcf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = eaf.b(r, dze.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = xcf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = eaf.b(A3, dze.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = xcf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = eaf.b(D3, dze.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = xcf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = eaf.b(x, dze.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = xcf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = eaf.b(p, dze.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) bgf.l(obj, j);
                        pcf m = m(i10);
                        Class cls10 = xcf.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = dze.h(i14, (ite) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = bgf.l(obj, j);
                        Object t6 = t(i10);
                        a9fVar.getClass();
                        a9f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = l4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = l4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = dze.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = dze.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = dze.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = l4c.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = bgf.l(obj, j);
                            if (l3 instanceof kye) {
                                n2 = dze.i(i14, (kye) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = dze.t(i14 << 3);
                                o3 = dze.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = xcf.a(i14, bgf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = dze.i(i14, (kye) bgf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = dze.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = dze.t(i14 << 3);
                            o3 = dze.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = l4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = l4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = dze.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = dze.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = dze.h(i14, (ite) bgf.l(obj, j), m(i10));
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
            effVar2.getClass();
            return ((f3f) obj).zzb.d() + i11;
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
                effVar = effVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                effVar = effVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = l4c.A(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = l4c.A(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = dze.o(unsafe.getLong(obj, j2)) + dze.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = dze.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = dze.p(unsafe.getInt(obj, j2)) + dze.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = dze.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = dze.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = l4c.A(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof kye) {
                            i3 = dze.i(i22, (kye) object);
                            i20 += i3;
                        } else {
                            t = dze.t(i22 << 3);
                            f = dze.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = xcf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = dze.i(i22, (kye) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = dze.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = dze.t(i22 << 3);
                        f = dze.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = l4c.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = l4c.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = dze.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = dze.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = dze.h(i22, (ite) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = xcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = xcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = xcf.a;
                    if (list9.size() != 0) {
                        i3 = l4c.C(i22, list9.size(), xcf.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = xcf.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = l4c.C(i22, size10, xcf.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = xcf.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = l4c.C(i22, size11, xcf.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = xcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = xcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = xcf.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (dze.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = xcf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = xcf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = xcf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = xcf.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = l4c.C(i22, size13, xcf.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = xcf.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = l4c.C(i22, size14, xcf.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = xcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = xcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = xcf.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = l4c.C(i22, size15, xcf.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = xcf.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = l4c.C(i22, size16, xcf.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = xcf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = eaf.b(D4, dze.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = xcf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = eaf.b(A5, dze.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = xcf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = eaf.b(c2, dze.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = xcf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = eaf.b(k2, dze.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = xcf.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = eaf.b(t7, dze.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = xcf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = eaf.b(D5, dze.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = xcf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = eaf.b(A6, dze.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = xcf.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = eaf.b(size17, dze.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = xcf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = eaf.b(v2, dze.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = xcf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = eaf.b(r2, dze.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = xcf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = eaf.b(A7, dze.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = xcf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = eaf.b(D6, dze.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = xcf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = eaf.b(x2, dze.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = xcf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = eaf.b(p2, dze.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    pcf m2 = m(i19);
                    Class cls20 = xcf.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += dze.h(i22, (ite) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    a9fVar.getClass();
                    a9f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = l4c.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = l4c.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = dze.o(A(j2, obj)) + dze.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = dze.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = dze.t(i22 << 3);
                        f = dze.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = dze.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = dze.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = l4c.A(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof kye) {
                            i5 = dze.i(i22, (kye) object3);
                            i20 += i5;
                        } else {
                            t3 = dze.t(i22 << 3);
                            f2 = dze.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = xcf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = dze.i(i22, (kye) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = dze.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = dze.t(i22 << 3);
                        f2 = dze.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = l4c.A(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = l4c.A(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = dze.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = dze.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = dze.h(i22, (ite) unsafe.getObject(obj, j2), m(i19));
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
            effVar2 = effVar;
        }
        effVar2.getClass();
        return ((f3f) obj).zzb.d() + i20;
    }
}
