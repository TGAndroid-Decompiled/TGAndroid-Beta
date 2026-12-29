package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class l0i implements s2i {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ljh e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final o1i j;
    public final uwh k;
    public final h5i l;
    public final czh m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public l0i(int[] iArr, Object[] objArr, int i, int i2, ljh ljhVar, boolean z, int[] iArr2, int i3, int i4, o1i o1iVar, uwh uwhVar, h5i h5iVar, rqh rqhVar, czh czhVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = o1iVar;
        this.k = uwhVar;
        this.l = h5iVar;
        this.e = ljhVar;
        this.m = czhVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) d6i.l(obj, j)).longValue();
    }

    public static k5i B(Object obj) {
        ith ithVar = (ith) obj;
        k5i k5iVar = ithVar.zzb;
        if (k5iVar == k5i.f) {
            k5i b = k5i.b();
            ithVar.zzb = b;
            return b;
        }
        return k5iVar;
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
            gn4.h(h50.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.l0i l(defpackage.n2i r33, defpackage.o1i r34, defpackage.uwh r35, defpackage.h5i r36, defpackage.rqh r37, defpackage.czh r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.l(n2i, o1i, uwh, h5i, rqh, czh):l0i");
    }

    public static void n(int i, Object obj, whe wheVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            gph gphVar = (gph) wheVar.b;
            gphVar.c(i, 2);
            byte[] bArr = gphVar.b;
            int i2 = gphVar.d;
            try {
                int t = gph.t(str.length() * 3);
                int t2 = gph.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    gphVar.d = i3;
                    int b = l6i.a.b(str, bArr, i3, gphVar.e());
                    gphVar.d = i2;
                    gphVar.g((b - i2) - t2);
                    gphVar.d = b;
                    return;
                }
                gphVar.g(l6i.a(str));
                gphVar.d = l6i.a.b(str, bArr, gphVar.d, gphVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new hph(e);
            } catch (u6i e2) {
                gphVar.d = i2;
                gph.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(buh.a);
                try {
                    gphVar.g(bytes.length);
                    gphVar.k(bytes, 0, bytes.length);
                    return;
                } catch (hph e3) {
                    throw e3;
                } catch (IndexOutOfBoundsException e4) {
                    throw new hph(e4);
                }
            }
        }
        wheVar.i(i, (noh) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) d6i.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.a(java.lang.Object):boolean");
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
            Object l = d6i.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((uyh) l).a = false;
                d6i.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((ith) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, vgg vggVar) {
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
        l0i l0iVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        vgg vggVar2 = vggVar;
        if (l0iVar.f) {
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
                        i22 = ubi.d(i23, bArr2, i22, vggVar2);
                        i23 = vggVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = l0iVar.d;
                    int i28 = l0iVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = l0iVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = l0iVar.s(i25, 0);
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
                        int[] iArr = l0iVar.a;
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
                                        d6i.c.m(obj5, j, Double.longBitsToDouble(ubi.j(i24, bArr2)));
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
                                        d6i.c.n(obj5, j, Float.intBitsToFloat(ubi.a(i24, bArr2)));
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
                                        i11 = ubi.i(bArr2, i24, vggVar2);
                                        unsafe.putLong(obj5, j, vggVar2.b);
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
                                        int h = ubi.h(bArr2, i24, vggVar2);
                                        unsafe.putInt(obj5, j, vggVar2.a);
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
                                        unsafe.putLong(obj5, j, ubi.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, ubi.a(i24, bArr2));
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
                                        i17 = ubi.i(bArr2, i24, vggVar2);
                                        if (vggVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        d6i.c.o(obj5, j, z);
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
                                            i17 = ubi.k(bArr2, i24, vggVar2);
                                        } else {
                                            i17 = ubi.l(bArr2, i24, vggVar2);
                                        }
                                        unsafe.putObject(obj5, j, vggVar2.c);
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
                                        i17 = ubi.g(l0iVar.m(i30), bArr2, i24, i16, vggVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = vggVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, buh.b(object, obj6));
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
                                        i17 = ubi.m(bArr2, i24, vggVar2);
                                        unsafe.putObject(obj5, j, vggVar2.c);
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
                                        i17 = ubi.h(bArr2, i24, vggVar2);
                                        unsafe.putInt(obj5, j, vggVar2.a);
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
                                        i17 = ubi.h(bArr2, i24, vggVar2);
                                        unsafe.putInt(obj5, j, fci.a(vggVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = ubi.i(bArr2, i24, vggVar2);
                                        long j2 = vggVar2.b;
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
                                    fvh fvhVar = (fvh) unsafe.getObject(obj7, j);
                                    if (!fvhVar.zza()) {
                                        int size = fvhVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        fvhVar = fvhVar.zza(i14);
                                        unsafe.putObject(obj7, j, fvhVar);
                                    }
                                    i17 = ubi.e(l0iVar.m(i30), i33, bArr2, i24, i16, fvhVar, vggVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    vggVar2 = vggVar;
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
                                    i15 = l0iVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, vggVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        vggVar2 = vggVar;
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
                                            l0iVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = l0iVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, vggVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            l0iVar = this;
                                            vggVar2 = vggVar;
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
                    vggVar2 = vggVar;
                    i17 = ubi.c(i5, bArr, i7, i2, B(obj2), vggVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    l0iVar = this;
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
            j(obj5, bArr, i, i16, 0, vggVar);
        }
    }

    @Override
    public final void d(Object obj, whe wheVar) {
        int i;
        int i2;
        int i3;
        int i4;
        wheVar.getClass();
        gph gphVar = (gph) wheVar.b;
        boolean z = this.f;
        h5i h5iVar = this.l;
        czh czhVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(d6i.c.t(y & 1048575, obj));
                            gphVar.c(i8, 1);
                            gphVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(d6i.c.r(y & 1048575, obj));
                            gphVar.c(i8, 5);
                            gphVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = d6i.g(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = d6i.g(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = d6i.g(y & 1048575, obj);
                            gphVar.c(i8, 1);
                            gphVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 5);
                            gphVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = d6i.c.q(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, d6i.l(obj, y & 1048575), wheVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            wheVar.f(i8, d6i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            wheVar.i(i8, (noh) d6i.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 5);
                            gphVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = d6i.g(y & 1048575, obj);
                            gphVar.c(i8, 1);
                            gphVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = d6i.b(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = d6i.g(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            wheVar.l(i8, d6i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        a3i.g(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 19:
                        a3i.n(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 20:
                        a3i.q(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 21:
                        a3i.s(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 22:
                        a3i.B(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 23:
                        a3i.w(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 24:
                        a3i.G(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 25:
                        a3i.J(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 26:
                        a3i.e(i8, (List) d6i.l(obj, y & 1048575), wheVar);
                        break;
                    case 27:
                        a3i.f(i8, (List) d6i.l(obj, y & 1048575), wheVar, m(i7));
                        break;
                    case 28:
                        a3i.l(i8, (List) d6i.l(obj, y & 1048575), wheVar);
                        break;
                    case 29:
                        a3i.E(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 30:
                        a3i.I(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 31:
                        a3i.H(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 32:
                        a3i.y(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 33:
                        a3i.F(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 34:
                        a3i.u(i8, (List) d6i.l(obj, y & 1048575), wheVar, false);
                        break;
                    case 35:
                        a3i.g(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 36:
                        a3i.n(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 37:
                        a3i.q(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 38:
                        a3i.s(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 39:
                        a3i.B(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 40:
                        a3i.w(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 41:
                        a3i.G(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 42:
                        a3i.J(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 43:
                        a3i.E(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 44:
                        a3i.I(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 45:
                        a3i.H(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 46:
                        a3i.y(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 47:
                        a3i.F(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 48:
                        a3i.u(i8, (List) d6i.l(obj, y & 1048575), wheVar, true);
                        break;
                    case 49:
                        a3i.m(i8, (List) d6i.l(obj, y & 1048575), wheVar, m(i7));
                        break;
                    case 50:
                        if (d6i.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            czhVar.getClass();
                            if (t != null) {
                                cze.e();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) d6i.l(obj, y & 1048575)).doubleValue());
                            gphVar.c(i8, 1);
                            gphVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) d6i.l(obj, y & 1048575)).floatValue());
                            gphVar.c(i8, 5);
                            gphVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            gphVar.c(i8, 1);
                            gphVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            gphVar.c(i8, 5);
                            gphVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) d6i.l(obj, y & 1048575)).booleanValue();
                            gphVar.c(i8, 0);
                            gphVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, d6i.l(obj, y & 1048575), wheVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            wheVar.f(i8, d6i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            wheVar.i(i8, (noh) d6i.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            gphVar.c(i8, 5);
                            gphVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            gphVar.c(i8, 1);
                            gphVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            gphVar.c(i8, 0);
                            gphVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            wheVar.l(i8, d6i.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            h5iVar.getClass();
            ((ith) obj).zzb.c(wheVar);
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
            h5i h5iVar2 = h5iVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(d6i.c.t(j, obj));
                        i3 = 1;
                        gphVar.c(i12, 1);
                        gphVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(d6i.c.r(j, obj));
                        gphVar.c(i12, 5);
                        gphVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        gphVar.c(i12, 1);
                        gphVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 5);
                        gphVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = d6i.c.q(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), wheVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        wheVar.f(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        wheVar.i(i12, (noh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 5);
                        gphVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        gphVar.c(i12, 1);
                        gphVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        gphVar.c(i12, 0);
                        gphVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        wheVar.l(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    a3i.g(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 19:
                    a3i.n(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 20:
                    a3i.q(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 21:
                    a3i.s(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 22:
                    a3i.B(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 23:
                    a3i.w(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 24:
                    a3i.G(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 25:
                    a3i.J(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 26:
                    a3i.e(iArr[i9], (List) unsafe.getObject(obj, j), wheVar);
                    i3 = 1;
                    break;
                case 27:
                    a3i.f(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    a3i.l(iArr[i9], (List) unsafe.getObject(obj, j), wheVar);
                    i3 = 1;
                    break;
                case 29:
                    a3i.E(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 30:
                    a3i.I(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 31:
                    a3i.H(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 32:
                    a3i.y(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 33:
                    a3i.F(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 34:
                    a3i.u(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    a3i.g(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    a3i.n(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    a3i.q(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    a3i.s(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    a3i.B(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    a3i.w(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    a3i.G(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    a3i.J(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    a3i.E(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    a3i.I(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    a3i.H(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    a3i.y(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    a3i.F(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    a3i.u(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, true);
                    i3 = i4;
                    break;
                case 49:
                    a3i.m(iArr[i9], (List) unsafe.getObject(obj, j), wheVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        czhVar.getClass();
                        if (t2 != null) {
                            cze.e();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) d6i.l(obj, j)).doubleValue());
                        gphVar.c(i12, 1);
                        gphVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) d6i.l(obj, j)).floatValue());
                        gphVar.c(i12, 5);
                        gphVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        gphVar.c(i12, 1);
                        gphVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        gphVar.c(i12, 5);
                        gphVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) d6i.l(obj, j)).booleanValue();
                        gphVar.c(i12, 0);
                        gphVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), wheVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        wheVar.f(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        wheVar.i(i12, (noh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        gphVar.c(i12, 5);
                        gphVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        gphVar.c(i12, i15);
                        gphVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        gphVar.c(i12, 0);
                        gphVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        wheVar.l(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            h5iVar = h5iVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        h5iVar.getClass();
        ((ith) obj).zzb.c(wheVar);
    }

    @Override
    public final boolean e(defpackage.ith r12, defpackage.ith r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.e(ith, ith):boolean");
    }

    @Override
    public final void f(ith ithVar, ith ithVar2) {
        ith ithVar3;
        ithVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            z8f z8fVar = d6i.c;
                            z8fVar.m(ithVar3, j, z8fVar.t(j, ithVar2));
                            u(ithVar3, i);
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 1:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            z8f z8fVar2 = d6i.c;
                            z8fVar2.n(ithVar3, j, z8fVar2.r(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 2:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c.a.putLong(ithVar3, j, d6i.g(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 3:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c.a.putLong(ithVar3, j, d6i.g(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 4:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 5:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c.a.putLong(ithVar3, j, d6i.g(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 6:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 7:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            z8f z8fVar3 = d6i.c;
                            z8fVar3.o(ithVar3, j, z8fVar3.q(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 8:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.d(j, ithVar3, d6i.l(ithVar2, j));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 9:
                        ithVar3 = ithVar;
                        p(ithVar3, ithVar2, i);
                        continue;
                        i += 3;
                        ithVar = ithVar3;
                    case 10:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.d(j, ithVar3, d6i.l(ithVar2, j));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 11:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 12:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 13:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 14:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c.a.putLong(ithVar3, j, d6i.g(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 15:
                        ithVar3 = ithVar;
                        if (r(i, ithVar2)) {
                            d6i.c(j, ithVar3, d6i.b(j, ithVar2));
                            u(ithVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        ithVar = ithVar3;
                    case 16:
                        if (r(i, ithVar2)) {
                            ithVar3 = ithVar;
                            d6i.c.a.putLong(ithVar3, j, d6i.g(j, ithVar2));
                            u(ithVar3, i);
                            continue;
                            i += 3;
                            ithVar = ithVar3;
                        }
                        break;
                    case 17:
                        p(ithVar, ithVar2, i);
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
                        this.k.a(ithVar, ithVar2, j);
                        break;
                    case 50:
                        Class cls = a3i.a;
                        Object l = d6i.l(ithVar, j);
                        Object l2 = d6i.l(ithVar2, j);
                        this.m.getClass();
                        d6i.d(j, ithVar, czh.a(l, l2));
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
                        if (q(i2, i, ithVar2)) {
                            d6i.d(j, ithVar, d6i.l(ithVar2, j));
                            d6i.c(iArr[i + 2] & 1048575, ithVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(ithVar, ithVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, ithVar2)) {
                            d6i.d(j, ithVar, d6i.l(ithVar2, j));
                            d6i.c(iArr[i + 2] & 1048575, ithVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(ithVar, ithVar2, i);
                        break;
                }
                ithVar3 = ithVar;
                i += 3;
                ithVar = ithVar3;
            } else {
                a3i.h(this.l, ithVar, ithVar2);
                return;
            }
        }
    }

    @Override
    public final int g(defpackage.ith r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.g(ith):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, vgg vggVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(ubi.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(ubi.a(i10, bArr))));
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
                i11 = ubi.i(bArr, i, vggVar);
                unsafe.putObject(obj, j, Long.valueOf(vggVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = ubi.h(bArr, i, vggVar);
                unsafe.putObject(obj, j, Integer.valueOf(vggVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(ubi.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(ubi.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = ubi.i(bArr, i, vggVar);
                if (vggVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = ubi.h(bArr, i, vggVar);
                int i12 = vggVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!l6i.a.c(h, h + i12, bArr)) {
                            throw bvh.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, buh.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = ubi.g(m(i8), bArr, i, i2, vggVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = vggVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, buh.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = ubi.m(bArr, i, vggVar);
                unsafe.putObject(obj, j, vggVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = ubi.h(bArr, i, vggVar);
                int i13 = vggVar.a;
                z8h w = w(i8);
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
                i11 = ubi.h(bArr, i, vggVar);
                unsafe.putObject(obj, j, Integer.valueOf(fci.a(vggVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = ubi.i(bArr, i, vggVar);
                long j3 = vggVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = ubi.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, vggVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = vggVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, buh.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.vgg r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, vgg):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, vgg vggVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        l0i l0iVar;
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
        vgg vggVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        l0i l0iVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        vgg vggVar3 = vggVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = l0iVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = ubi.d(i28, bArr4, i27, vggVar3);
                    i28 = vggVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = l0iVar2.d;
                int i34 = l0iVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : l0iVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = l0iVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    d6i.c.m(obj4, j, Double.longBitsToDouble(ubi.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    d6i.c.n(obj4, j, Float.intBitsToFloat(ubi.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = ubi.i(bArr, i14, vggVar2);
                                    unsafe2.putLong(obj4, j, vggVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = ubi.h(bArr, i14, vggVar2);
                                    unsafe2.putInt(obj4, j, vggVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, ubi.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, ubi.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = ubi.i(bArr2, i15, vggVar2);
                                    d6i.c.o(obj4, j, vggVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = ubi.k(bArr2, i15, vggVar2);
                                    } else {
                                        i21 = ubi.l(bArr2, i15, vggVar2);
                                    }
                                    unsafe2.putObject(obj4, j, vggVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = ubi.g(l0iVar2.m(i11), bArr3, i15, i16, vggVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, vggVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, buh.b(unsafe2.getObject(obj4, j), vggVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = ubi.m(bArr3, i15, vggVar2);
                                    unsafe2.putObject(obj4, j, vggVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = ubi.h(bArr3, i15, vggVar2);
                                    int i46 = vggVar2.a;
                                    z8h w = l0iVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        vggVar3 = vggVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        vggVar3 = vggVar2;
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
                                    l0iVar = l0iVar2;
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
                                vggVar2 = vggVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = ubi.h(bArr3, i15, vggVar2);
                                    unsafe2.putInt(obj4, j, fci.a(vggVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    vggVar3 = vggVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    l0iVar = l0iVar2;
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
                                    int i47 = ubi.i(bArr, i15, vggVar);
                                    int i48 = i7;
                                    long j2 = vggVar.b;
                                    vggVar2 = vggVar;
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
                                    vggVar3 = vggVar2;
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
                                    l0iVar = l0iVar2;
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
                                    i21 = ubi.f(l0iVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, vggVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, vggVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, buh.b(unsafe3.getObject(obj4, j), vggVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    vggVar3 = vggVar;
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
                                    l0iVar = l0iVar2;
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
                                l0iVar = l0iVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        vgg vggVar4 = vggVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                fvh fvhVar = (fvh) unsafe3.getObject(obj4, j);
                                if (!fvhVar.zza()) {
                                    int size = fvhVar.size();
                                    fvhVar = fvhVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, fvhVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                vggVar3 = vggVar;
                                i21 = ubi.e(l0iVar2.m(i11), i8, bArr, i29, i2, fvhVar, vggVar4);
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
                                l0iVar = l0iVar2;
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
                            h = l0iVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, vggVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                l0iVar = l0iVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                vggVar3 = vggVar;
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
                                    l0iVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                l0iVar = l0iVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = l0iVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, vggVar);
                                l0iVar = l0iVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    vggVar3 = vggVar;
                                    i22 = i9;
                                    i21 = h;
                                    l0iVar2 = l0iVar;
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
                    vggVar3 = vggVar;
                    i20 = i2;
                    i22 = i9;
                    l0iVar2 = l0iVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = ubi.c(i8, bArr4, i10, i2, B(obj2), vggVar);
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
                l0iVar = l0iVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = l0iVar.h; i52 < l0iVar.i; i52++) {
            int i53 = l0iVar.g[i52];
            int i54 = iArr[i53];
            Object l = d6i.l(obj2, l0iVar.y(i53) & 1048575);
            if (l != null && l0iVar.w(i53) != null) {
                l0iVar.m.getClass();
                uyh uyhVar = (uyh) l;
                if (l0iVar.t(i53) != null) {
                    cze.e();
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

    public final s2i m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        s2i s2iVar = (s2i) objArr[i2];
        if (s2iVar != null) {
            return s2iVar;
        }
        s2i a = z1i.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        uyh uyhVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((uyh) object).a) {
            uyh uyhVar2 = uyh.b;
            if (uyhVar2.isEmpty()) {
                uyhVar = new uyh();
            } else {
                ?? linkedHashMap = new LinkedHashMap(uyhVar2);
                linkedHashMap.a = true;
                uyhVar = linkedHashMap;
            }
            czh.a(uyhVar, object);
            unsafe.putObject(obj, j, uyhVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(ith ithVar, ith ithVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, ithVar2)) {
            Object l = d6i.l(ithVar, y);
            Object l2 = d6i.l(ithVar2, y);
            if (l != null && l2 != null) {
                d6i.d(y, ithVar, buh.b(l, l2));
                u(ithVar, i);
            } else if (l2 != null) {
                d6i.d(y, ithVar, l2);
                u(ithVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (d6i.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0i.r(int, java.lang.Object):boolean");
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

    public final void u(ith ithVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        d6i.c(j, ithVar, d6i.b(j, ithVar) | (1 << (i2 >>> 20)));
    }

    public final void v(ith ithVar, ith ithVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, ithVar2)) {
            if (q(i2, i, ithVar)) {
                obj = d6i.l(ithVar, j);
            } else {
                obj = null;
            }
            Object l = d6i.l(ithVar2, j);
            if (obj != null && l != null) {
                d6i.d(j, ithVar, buh.b(obj, l));
                d6i.c(iArr[i + 2] & 1048575, ithVar, i2);
            } else if (l != null) {
                d6i.d(j, ithVar, l);
                d6i.c(iArr[i + 2] & 1048575, ithVar, i2);
            }
        }
    }

    public final z8h w(int i) {
        return (z8h) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(ith ithVar, ith ithVar2, int i) {
        if (r(i, ithVar) == r(i, ithVar2)) {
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
        return ((ith) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        h5i h5iVar;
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
        h5i h5iVar2 = this.l;
        czh czhVar = this.m;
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
                if (i12 >= trh.b.a && i12 <= trh.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = zkg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = zkg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = d6i.g(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = gph.n(i14, d6i.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = d6i.b(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = gph.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = gph.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = zkg.m(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = d6i.l(obj, j);
                            if (l instanceof noh) {
                                n2 = gph.i(i14, (noh) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = gph.t(i14 << 3);
                                o3 = gph.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = a3i.a(i14, d6i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = gph.i(i14, (noh) d6i.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = gph.s(i14, d6i.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = d6i.b(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = zkg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = zkg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = gph.u(i14, d6i.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = gph.q(i14, d6i.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = gph.h(i14, (ljh) d6i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = a3i.C(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = a3i.z(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) d6i.l(obj, j);
                        Class cls = a3i.a;
                        if (list.size() != 0) {
                            n2 = zkg.o(i14, list.size(), a3i.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) d6i.l(obj, j);
                        Class cls2 = a3i.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = zkg.o(i14, size, a3i.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) d6i.l(obj, j);
                        Class cls3 = a3i.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = zkg.o(i14, size2, a3i.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = a3i.C(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = a3i.z(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = a3i.a;
                        int size3 = ((List) d6i.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (gph.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = a3i.j(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = a3i.b(i14, (List) d6i.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = a3i.o(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) d6i.l(obj, j);
                        Class cls5 = a3i.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = zkg.o(i14, size4, a3i.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) d6i.l(obj, j);
                        Class cls6 = a3i.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = zkg.o(i14, size5, a3i.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = a3i.z(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = a3i.C(i14, (List) d6i.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) d6i.l(obj, j);
                        Class cls7 = a3i.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = zkg.o(i14, size6, a3i.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) d6i.l(obj, j);
                        Class cls8 = a3i.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = zkg.o(i14, size7, a3i.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = a3i.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = zkg.n(D, gph.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = a3i.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = zkg.n(A, gph.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = a3i.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = zkg.n(c, gph.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = a3i.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = zkg.n(k, gph.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = a3i.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = zkg.n(t5, gph.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = a3i.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = zkg.n(D2, gph.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = a3i.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = zkg.n(A2, gph.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = a3i.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = zkg.n(size8, gph.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = a3i.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = zkg.n(v, gph.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = a3i.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = zkg.n(r, gph.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = a3i.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = zkg.n(A3, gph.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = a3i.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = zkg.n(D3, gph.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = a3i.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = zkg.n(x, gph.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = a3i.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = zkg.n(p, gph.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) d6i.l(obj, j);
                        s2i m = m(i10);
                        Class cls10 = a3i.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = gph.h(i14, (ljh) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = d6i.l(obj, j);
                        Object t6 = t(i10);
                        czhVar.getClass();
                        czh.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = zkg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = zkg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = gph.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = gph.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = gph.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = zkg.m(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = d6i.l(obj, j);
                            if (l3 instanceof noh) {
                                n2 = gph.i(i14, (noh) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = gph.t(i14 << 3);
                                o3 = gph.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = a3i.a(i14, d6i.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = gph.i(i14, (noh) d6i.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = gph.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = gph.t(i14 << 3);
                            o3 = gph.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = zkg.m(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = zkg.m(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = gph.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = gph.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = gph.h(i14, (ljh) d6i.l(obj, j), m(i10));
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
            h5iVar2.getClass();
            return ((ith) obj).zzb.d() + i11;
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
                h5iVar = h5iVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                h5iVar = h5iVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = zkg.m(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = zkg.m(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = gph.o(unsafe.getLong(obj, j2)) + gph.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = gph.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = gph.p(unsafe.getInt(obj, j2)) + gph.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = gph.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = gph.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = zkg.m(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof noh) {
                            i3 = gph.i(i22, (noh) object);
                            i20 += i3;
                        } else {
                            t = gph.t(i22 << 3);
                            f = gph.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = a3i.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = gph.i(i22, (noh) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = gph.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = gph.t(i22 << 3);
                        f = gph.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = zkg.m(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = zkg.m(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = gph.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = gph.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = gph.h(i22, (ljh) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = a3i.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = a3i.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = a3i.a;
                    if (list9.size() != 0) {
                        i3 = zkg.o(i22, list9.size(), a3i.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = a3i.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = zkg.o(i22, size10, a3i.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = a3i.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = zkg.o(i22, size11, a3i.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = a3i.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = a3i.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = a3i.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (gph.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = a3i.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = a3i.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = a3i.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = a3i.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = zkg.o(i22, size13, a3i.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = a3i.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = zkg.o(i22, size14, a3i.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = a3i.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = a3i.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = a3i.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = zkg.o(i22, size15, a3i.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = a3i.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = zkg.o(i22, size16, a3i.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = a3i.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = zkg.n(D4, gph.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = a3i.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = zkg.n(A5, gph.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = a3i.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = zkg.n(c2, gph.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = a3i.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = zkg.n(k2, gph.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = a3i.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = zkg.n(t7, gph.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = a3i.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = zkg.n(D5, gph.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = a3i.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = zkg.n(A6, gph.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = a3i.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = zkg.n(size17, gph.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = a3i.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = zkg.n(v2, gph.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = a3i.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = zkg.n(r2, gph.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = a3i.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = zkg.n(A7, gph.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = a3i.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = zkg.n(D6, gph.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = a3i.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = zkg.n(x2, gph.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = a3i.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = zkg.n(p2, gph.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    s2i m2 = m(i19);
                    Class cls20 = a3i.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += gph.h(i22, (ljh) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    czhVar.getClass();
                    czh.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = zkg.m(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = zkg.m(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = gph.o(A(j2, obj)) + gph.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = gph.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = gph.t(i22 << 3);
                        f = gph.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = gph.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = gph.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = zkg.m(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof noh) {
                            i5 = gph.i(i22, (noh) object3);
                            i20 += i5;
                        } else {
                            t3 = gph.t(i22 << 3);
                            f2 = gph.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = a3i.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = gph.i(i22, (noh) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = gph.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = gph.t(i22 << 3);
                        f2 = gph.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = zkg.m(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = zkg.m(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = gph.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = gph.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = gph.h(i22, (ljh) unsafe.getObject(obj, j2), m(i19));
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
            h5iVar2 = h5iVar;
        }
        h5iVar2.getClass();
        return ((ith) obj).zzb.d() + i20;
    }
}
