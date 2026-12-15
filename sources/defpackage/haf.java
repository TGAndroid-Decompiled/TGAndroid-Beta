package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class haf implements ncf {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final gte e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final jbf j;
    public final p6f k;
    public final cff l;
    public final y8f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public haf(int[] iArr, Object[] objArr, int i, int i2, gte gteVar, boolean z, int[] iArr2, int i3, int i4, jbf jbfVar, p6f p6fVar, cff cffVar, m0f m0fVar, y8f y8fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = jbfVar;
        this.k = p6fVar;
        this.l = cffVar;
        this.e = gteVar;
        this.m = y8fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) zff.l(obj, j)).longValue();
    }

    public static gff B(Object obj) {
        d3f d3fVar = (d3f) obj;
        gff gffVar = d3fVar.zzb;
        if (gffVar == gff.f) {
            gff b = gff.b();
            d3fVar.zzb = b;
            return b;
        }
        return gffVar;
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
            km4.j(o40.l(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.haf l(defpackage.icf r33, defpackage.jbf r34, defpackage.p6f r35, defpackage.cff r36, defpackage.m0f r37, defpackage.y8f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.l(icf, jbf, p6f, cff, m0f, y8f):haf");
    }

    public static void n(int i, Object obj, vid vidVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            bze bzeVar = (bze) vidVar.b;
            bzeVar.c(i, 2);
            byte[] bArr = bzeVar.b;
            int i2 = bzeVar.d;
            try {
                int t = bze.t(str.length() * 3);
                int t2 = bze.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    bzeVar.d = i3;
                    int b = hgf.a.b(str, bArr, i3, bzeVar.e());
                    bzeVar.d = i2;
                    bzeVar.g((b - i2) - t2);
                    bzeVar.d = b;
                    return;
                }
                bzeVar.g(hgf.a(str));
                bzeVar.d = hgf.a.b(str, bArr, bzeVar.d, bzeVar.e());
                return;
            } catch (IndexOutOfBoundsException e) {
                throw new cze(e);
            } catch (pgf e2) {
                bzeVar.d = i2;
                bze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                byte[] bytes = str.getBytes(w3f.a);
                try {
                    bzeVar.g(bytes.length);
                    bzeVar.k(bytes, 0, bytes.length);
                    return;
                } catch (cze e3) {
                    throw e3;
                } catch (IndexOutOfBoundsException e4) {
                    throw new cze(e4);
                }
            }
        }
        vidVar.i(i, (iye) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) zff.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.a(java.lang.Object):boolean");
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
            Object l = zff.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((q8f) l).a = false;
                zff.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((d3f) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, mqd mqdVar) {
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
        haf hafVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        mqd mqdVar2 = mqdVar;
        if (hafVar.f) {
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
                        i22 = iif.d(i23, bArr2, i22, mqdVar2);
                        i23 = mqdVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = hafVar.d;
                    int i28 = hafVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = hafVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = hafVar.s(i25, 0);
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
                        int[] iArr = hafVar.a;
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
                                        zff.c.m(obj5, j, Double.longBitsToDouble(iif.j(i24, bArr2)));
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
                                        zff.c.n(obj5, j, Float.intBitsToFloat(iif.a(i24, bArr2)));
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
                                        i11 = iif.i(bArr2, i24, mqdVar2);
                                        unsafe.putLong(obj5, j, mqdVar2.b);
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
                                        int h = iif.h(bArr2, i24, mqdVar2);
                                        unsafe.putInt(obj5, j, mqdVar2.a);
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
                                        unsafe.putLong(obj5, j, iif.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, iif.a(i24, bArr2));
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
                                        i17 = iif.i(bArr2, i24, mqdVar2);
                                        if (mqdVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        zff.c.o(obj5, j, z);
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
                                            i17 = iif.k(bArr2, i24, mqdVar2);
                                        } else {
                                            i17 = iif.l(bArr2, i24, mqdVar2);
                                        }
                                        unsafe.putObject(obj5, j, mqdVar2.c);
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
                                        i17 = iif.g(hafVar.m(i30), bArr2, i24, i16, mqdVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = mqdVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, w3f.b(object, obj6));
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
                                        i17 = iif.m(bArr2, i24, mqdVar2);
                                        unsafe.putObject(obj5, j, mqdVar2.c);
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
                                        i17 = iif.h(bArr2, i24, mqdVar2);
                                        unsafe.putInt(obj5, j, mqdVar2.a);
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
                                        i17 = iif.h(bArr2, i24, mqdVar2);
                                        unsafe.putInt(obj5, j, ajf.a(mqdVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = iif.i(bArr2, i24, mqdVar2);
                                        long j2 = mqdVar2.b;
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
                                    a5f a5fVar = (a5f) unsafe.getObject(obj7, j);
                                    if (!a5fVar.zza()) {
                                        int size = a5fVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        a5fVar = a5fVar.zza(i14);
                                        unsafe.putObject(obj7, j, a5fVar);
                                    }
                                    i17 = iif.e(hafVar.m(i30), i33, bArr2, i24, i16, a5fVar, mqdVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    mqdVar2 = mqdVar;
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
                                    i15 = hafVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, mqdVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        mqdVar2 = mqdVar;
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
                                            hafVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = hafVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, mqdVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            hafVar = this;
                                            mqdVar2 = mqdVar;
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
                    mqdVar2 = mqdVar;
                    i17 = iif.c(i5, bArr, i7, i2, B(obj2), mqdVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    hafVar = this;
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
            j(obj5, bArr, i, i16, 0, mqdVar);
        }
    }

    @Override
    public final void d(d3f d3fVar, d3f d3fVar2) {
        d3f d3fVar3;
        d3fVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            ikc ikcVar = zff.c;
                            ikcVar.m(d3fVar3, j, ikcVar.t(j, d3fVar2));
                            u(d3fVar3, i);
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 1:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            ikc ikcVar2 = zff.c;
                            ikcVar2.n(d3fVar3, j, ikcVar2.r(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 2:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c.a.putLong(d3fVar3, j, zff.g(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 3:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c.a.putLong(d3fVar3, j, zff.g(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 4:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 5:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c.a.putLong(d3fVar3, j, zff.g(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 6:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 7:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            ikc ikcVar3 = zff.c;
                            ikcVar3.o(d3fVar3, j, ikcVar3.q(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 8:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.d(j, d3fVar3, zff.l(d3fVar2, j));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 9:
                        d3fVar3 = d3fVar;
                        p(d3fVar3, d3fVar2, i);
                        continue;
                        i += 3;
                        d3fVar = d3fVar3;
                    case 10:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.d(j, d3fVar3, zff.l(d3fVar2, j));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 11:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 12:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 13:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 14:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c.a.putLong(d3fVar3, j, zff.g(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 15:
                        d3fVar3 = d3fVar;
                        if (r(i, d3fVar2)) {
                            zff.c(j, d3fVar3, zff.b(j, d3fVar2));
                            u(d3fVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        d3fVar = d3fVar3;
                    case 16:
                        if (r(i, d3fVar2)) {
                            d3fVar3 = d3fVar;
                            zff.c.a.putLong(d3fVar3, j, zff.g(j, d3fVar2));
                            u(d3fVar3, i);
                            continue;
                            i += 3;
                            d3fVar = d3fVar3;
                        }
                        break;
                    case 17:
                        p(d3fVar, d3fVar2, i);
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
                        this.k.a(d3fVar, d3fVar2, j);
                        break;
                    case 50:
                        Class cls = vcf.a;
                        Object l = zff.l(d3fVar, j);
                        Object l2 = zff.l(d3fVar2, j);
                        this.m.getClass();
                        zff.d(j, d3fVar, y8f.a(l, l2));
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
                        if (q(i2, i, d3fVar2)) {
                            zff.d(j, d3fVar, zff.l(d3fVar2, j));
                            zff.c(iArr[i + 2] & 1048575, d3fVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(d3fVar, d3fVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, d3fVar2)) {
                            zff.d(j, d3fVar, zff.l(d3fVar2, j));
                            zff.c(iArr[i + 2] & 1048575, d3fVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(d3fVar, d3fVar2, i);
                        break;
                }
                d3fVar3 = d3fVar;
                i += 3;
                d3fVar = d3fVar3;
            } else {
                vcf.h(this.l, d3fVar, d3fVar2);
                return;
            }
        }
    }

    @Override
    public final void e(Object obj, vid vidVar) {
        int i;
        int i2;
        int i3;
        int i4;
        vidVar.getClass();
        bze bzeVar = (bze) vidVar.b;
        boolean z = this.f;
        cff cffVar = this.l;
        y8f y8fVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(zff.c.t(y & 1048575, obj));
                            bzeVar.c(i8, 1);
                            bzeVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(zff.c.r(y & 1048575, obj));
                            bzeVar.c(i8, 5);
                            bzeVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = zff.g(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = zff.g(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = zff.g(y & 1048575, obj);
                            bzeVar.c(i8, 1);
                            bzeVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 5);
                            bzeVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = zff.c.q(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, zff.l(obj, y & 1048575), vidVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            vidVar.h(i8, zff.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            vidVar.i(i8, (iye) zff.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 5);
                            bzeVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = zff.g(y & 1048575, obj);
                            bzeVar.c(i8, 1);
                            bzeVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = zff.b(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = zff.g(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            vidVar.k(i8, zff.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        vcf.g(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 19:
                        vcf.n(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 20:
                        vcf.q(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 21:
                        vcf.s(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 22:
                        vcf.B(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 23:
                        vcf.w(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 24:
                        vcf.G(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 25:
                        vcf.J(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 26:
                        vcf.e(i8, (List) zff.l(obj, y & 1048575), vidVar);
                        break;
                    case 27:
                        vcf.f(i8, (List) zff.l(obj, y & 1048575), vidVar, m(i7));
                        break;
                    case 28:
                        vcf.l(i8, (List) zff.l(obj, y & 1048575), vidVar);
                        break;
                    case 29:
                        vcf.E(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 30:
                        vcf.I(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 31:
                        vcf.H(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 32:
                        vcf.y(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 33:
                        vcf.F(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 34:
                        vcf.u(i8, (List) zff.l(obj, y & 1048575), vidVar, false);
                        break;
                    case 35:
                        vcf.g(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 36:
                        vcf.n(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 37:
                        vcf.q(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 38:
                        vcf.s(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 39:
                        vcf.B(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 40:
                        vcf.w(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 41:
                        vcf.G(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 42:
                        vcf.J(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 43:
                        vcf.E(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 44:
                        vcf.I(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 45:
                        vcf.H(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 46:
                        vcf.y(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 47:
                        vcf.F(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 48:
                        vcf.u(i8, (List) zff.l(obj, y & 1048575), vidVar, true);
                        break;
                    case 49:
                        vcf.m(i8, (List) zff.l(obj, y & 1048575), vidVar, m(i7));
                        break;
                    case 50:
                        if (zff.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            y8fVar.getClass();
                            if (t != null) {
                                nfc.e();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) zff.l(obj, y & 1048575)).doubleValue());
                            bzeVar.c(i8, 1);
                            bzeVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) zff.l(obj, y & 1048575)).floatValue());
                            bzeVar.c(i8, 5);
                            bzeVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            bzeVar.c(i8, 1);
                            bzeVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            bzeVar.c(i8, 5);
                            bzeVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) zff.l(obj, y & 1048575)).booleanValue();
                            bzeVar.c(i8, 0);
                            bzeVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, zff.l(obj, y & 1048575), vidVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            vidVar.h(i8, zff.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            vidVar.i(i8, (iye) zff.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            bzeVar.c(i8, 5);
                            bzeVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            bzeVar.c(i8, 1);
                            bzeVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            bzeVar.c(i8, 0);
                            bzeVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            vidVar.k(i8, zff.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            cffVar.getClass();
            ((d3f) obj).zzb.c(vidVar);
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
            cff cffVar2 = cffVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(zff.c.t(j, obj));
                        i3 = 1;
                        bzeVar.c(i12, 1);
                        bzeVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(zff.c.r(j, obj));
                        bzeVar.c(i12, 5);
                        bzeVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        bzeVar.c(i12, 1);
                        bzeVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 5);
                        bzeVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = zff.c.q(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), vidVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        vidVar.h(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        vidVar.i(i12, (iye) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 5);
                        bzeVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        bzeVar.c(i12, 1);
                        bzeVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        bzeVar.c(i12, 0);
                        bzeVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        vidVar.k(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    vcf.g(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 19:
                    vcf.n(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 20:
                    vcf.q(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 21:
                    vcf.s(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 22:
                    vcf.B(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 23:
                    vcf.w(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 24:
                    vcf.G(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 25:
                    vcf.J(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 26:
                    vcf.e(iArr[i9], (List) unsafe.getObject(obj, j), vidVar);
                    i3 = 1;
                    break;
                case 27:
                    vcf.f(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    vcf.l(iArr[i9], (List) unsafe.getObject(obj, j), vidVar);
                    i3 = 1;
                    break;
                case 29:
                    vcf.E(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 30:
                    vcf.I(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 31:
                    vcf.H(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 32:
                    vcf.y(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 33:
                    vcf.F(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 34:
                    vcf.u(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    vcf.g(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    vcf.n(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    vcf.q(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    vcf.s(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    vcf.B(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    vcf.w(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    vcf.G(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    vcf.J(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    vcf.E(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    vcf.I(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    vcf.H(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    vcf.y(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    vcf.F(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    vcf.u(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, true);
                    i3 = i4;
                    break;
                case 49:
                    vcf.m(iArr[i9], (List) unsafe.getObject(obj, j), vidVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        y8fVar.getClass();
                        if (t2 != null) {
                            nfc.e();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) zff.l(obj, j)).doubleValue());
                        bzeVar.c(i12, 1);
                        bzeVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) zff.l(obj, j)).floatValue());
                        bzeVar.c(i12, 5);
                        bzeVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        bzeVar.c(i12, 1);
                        bzeVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        bzeVar.c(i12, 5);
                        bzeVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) zff.l(obj, j)).booleanValue();
                        bzeVar.c(i12, 0);
                        bzeVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), vidVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        vidVar.h(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        vidVar.i(i12, (iye) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        bzeVar.c(i12, 5);
                        bzeVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        bzeVar.c(i12, i15);
                        bzeVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        bzeVar.c(i12, 0);
                        bzeVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        vidVar.k(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            cffVar = cffVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        cffVar.getClass();
        ((d3f) obj).zzb.c(vidVar);
    }

    @Override
    public final boolean f(defpackage.d3f r12, defpackage.d3f r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.f(d3f, d3f):boolean");
    }

    @Override
    public final int g(defpackage.d3f r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.g(d3f):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, mqd mqdVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(iif.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(iif.a(i10, bArr))));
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
                i11 = iif.i(bArr, i, mqdVar);
                unsafe.putObject(obj, j, Long.valueOf(mqdVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = iif.h(bArr, i, mqdVar);
                unsafe.putObject(obj, j, Integer.valueOf(mqdVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(iif.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(iif.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = iif.i(bArr, i, mqdVar);
                if (mqdVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = iif.h(bArr, i, mqdVar);
                int i12 = mqdVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!hgf.a.c(h, h + i12, bArr)) {
                            throw v4f.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, w3f.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = iif.g(m(i8), bArr, i, i2, mqdVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = mqdVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, w3f.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = iif.m(bArr, i, mqdVar);
                unsafe.putObject(obj, j, mqdVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = iif.h(bArr, i, mqdVar);
                int i13 = mqdVar.a;
                sie w = w(i8);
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
                i11 = iif.h(bArr, i, mqdVar);
                unsafe.putObject(obj, j, Integer.valueOf(ajf.a(mqdVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = iif.i(bArr, i, mqdVar);
                long j3 = mqdVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = iif.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, mqdVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = mqdVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, w3f.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.mqd r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, mqd):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, mqd mqdVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        haf hafVar;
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
        mqd mqdVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        haf hafVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        mqd mqdVar3 = mqdVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = hafVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = iif.d(i28, bArr4, i27, mqdVar3);
                    i28 = mqdVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = hafVar2.d;
                int i34 = hafVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : hafVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = hafVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    zff.c.m(obj4, j, Double.longBitsToDouble(iif.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    zff.c.n(obj4, j, Float.intBitsToFloat(iif.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = iif.i(bArr, i14, mqdVar2);
                                    unsafe2.putLong(obj4, j, mqdVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = iif.h(bArr, i14, mqdVar2);
                                    unsafe2.putInt(obj4, j, mqdVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, iif.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, iif.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = iif.i(bArr2, i15, mqdVar2);
                                    zff.c.o(obj4, j, mqdVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = iif.k(bArr2, i15, mqdVar2);
                                    } else {
                                        i21 = iif.l(bArr2, i15, mqdVar2);
                                    }
                                    unsafe2.putObject(obj4, j, mqdVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = iif.g(hafVar2.m(i11), bArr3, i15, i16, mqdVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, mqdVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, w3f.b(unsafe2.getObject(obj4, j), mqdVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = iif.m(bArr3, i15, mqdVar2);
                                    unsafe2.putObject(obj4, j, mqdVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = iif.h(bArr3, i15, mqdVar2);
                                    int i46 = mqdVar2.a;
                                    sie w = hafVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        mqdVar3 = mqdVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        mqdVar3 = mqdVar2;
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
                                    hafVar = hafVar2;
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
                                mqdVar2 = mqdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = iif.h(bArr3, i15, mqdVar2);
                                    unsafe2.putInt(obj4, j, ajf.a(mqdVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    mqdVar3 = mqdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    hafVar = hafVar2;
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
                                    int i47 = iif.i(bArr, i15, mqdVar);
                                    int i48 = i7;
                                    long j2 = mqdVar.b;
                                    mqdVar2 = mqdVar;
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
                                    mqdVar3 = mqdVar2;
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
                                    hafVar = hafVar2;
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
                                    i21 = iif.f(hafVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, mqdVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, mqdVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, w3f.b(unsafe3.getObject(obj4, j), mqdVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    mqdVar3 = mqdVar;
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
                                    hafVar = hafVar2;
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
                                hafVar = hafVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        mqd mqdVar4 = mqdVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                a5f a5fVar = (a5f) unsafe3.getObject(obj4, j);
                                if (!a5fVar.zza()) {
                                    int size = a5fVar.size();
                                    a5fVar = a5fVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, a5fVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                mqdVar3 = mqdVar;
                                i21 = iif.e(hafVar2.m(i11), i8, bArr, i29, i2, a5fVar, mqdVar4);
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
                                hafVar = hafVar2;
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
                            h = hafVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, mqdVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                hafVar = hafVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                mqdVar3 = mqdVar;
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
                                    hafVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                hafVar = hafVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = hafVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, mqdVar);
                                hafVar = hafVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    mqdVar3 = mqdVar;
                                    i22 = i9;
                                    i21 = h;
                                    hafVar2 = hafVar;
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
                    mqdVar3 = mqdVar;
                    i20 = i2;
                    i22 = i9;
                    hafVar2 = hafVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = iif.c(i8, bArr4, i10, i2, B(obj2), mqdVar);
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
                hafVar = hafVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = hafVar.h; i52 < hafVar.i; i52++) {
            int i53 = hafVar.g[i52];
            int i54 = iArr[i53];
            Object l = zff.l(obj2, hafVar.y(i53) & 1048575);
            if (l != null && hafVar.w(i53) != null) {
                hafVar.m.getClass();
                q8f q8fVar = (q8f) l;
                if (hafVar.t(i53) != null) {
                    nfc.e();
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

    public final ncf m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        ncf ncfVar = (ncf) objArr[i2];
        if (ncfVar != null) {
            return ncfVar;
        }
        ncf a = vbf.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        q8f q8fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((q8f) object).a) {
            q8f q8fVar2 = q8f.b;
            if (q8fVar2.isEmpty()) {
                q8fVar = new q8f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(q8fVar2);
                linkedHashMap.a = true;
                q8fVar = linkedHashMap;
            }
            y8f.a(q8fVar, object);
            unsafe.putObject(obj, j, q8fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(d3f d3fVar, d3f d3fVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, d3fVar2)) {
            Object l = zff.l(d3fVar, y);
            Object l2 = zff.l(d3fVar2, y);
            if (l != null && l2 != null) {
                zff.d(y, d3fVar, w3f.b(l, l2));
                u(d3fVar, i);
            } else if (l2 != null) {
                zff.d(y, d3fVar, l2);
                u(d3fVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (zff.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.haf.r(int, java.lang.Object):boolean");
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

    public final void u(d3f d3fVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        zff.c(j, d3fVar, zff.b(j, d3fVar) | (1 << (i2 >>> 20)));
    }

    public final void v(d3f d3fVar, d3f d3fVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, d3fVar2)) {
            if (q(i2, i, d3fVar)) {
                obj = zff.l(d3fVar, j);
            } else {
                obj = null;
            }
            Object l = zff.l(d3fVar2, j);
            if (obj != null && l != null) {
                zff.d(j, d3fVar, w3f.b(obj, l));
                zff.c(iArr[i + 2] & 1048575, d3fVar, i2);
            } else if (l != null) {
                zff.d(j, d3fVar, l);
                zff.c(iArr[i + 2] & 1048575, d3fVar, i2);
            }
        }
    }

    public final sie w(int i) {
        return (sie) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(d3f d3fVar, d3f d3fVar2, int i) {
        if (r(i, d3fVar) == r(i, d3fVar2)) {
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
        return ((d3f) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        cff cffVar;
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
        cff cffVar2 = this.l;
        y8f y8fVar = this.m;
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
                if (i12 >= o1f.b.a && i12 <= o1f.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = j4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = j4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = zff.g(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = bze.n(i14, zff.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = zff.b(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = bze.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = bze.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = j4c.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = zff.l(obj, j);
                            if (l instanceof iye) {
                                n2 = bze.i(i14, (iye) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = bze.t(i14 << 3);
                                o3 = bze.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = vcf.a(i14, zff.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = bze.i(i14, (iye) zff.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = bze.s(i14, zff.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = zff.b(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = j4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = j4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = bze.u(i14, zff.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = bze.q(i14, zff.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = bze.h(i14, (gte) zff.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = vcf.C(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = vcf.z(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) zff.l(obj, j);
                        Class cls = vcf.a;
                        if (list.size() != 0) {
                            n2 = j4c.C(i14, list.size(), vcf.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) zff.l(obj, j);
                        Class cls2 = vcf.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = j4c.C(i14, size, vcf.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) zff.l(obj, j);
                        Class cls3 = vcf.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = j4c.C(i14, size2, vcf.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = vcf.C(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = vcf.z(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = vcf.a;
                        int size3 = ((List) zff.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (bze.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = vcf.j(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = vcf.b(i14, (List) zff.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = vcf.o(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) zff.l(obj, j);
                        Class cls5 = vcf.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = j4c.C(i14, size4, vcf.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) zff.l(obj, j);
                        Class cls6 = vcf.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = j4c.C(i14, size5, vcf.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = vcf.z(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = vcf.C(i14, (List) zff.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) zff.l(obj, j);
                        Class cls7 = vcf.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = j4c.C(i14, size6, vcf.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) zff.l(obj, j);
                        Class cls8 = vcf.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = j4c.C(i14, size7, vcf.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = vcf.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = caf.b(D, bze.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = vcf.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = caf.b(A, bze.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = vcf.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = caf.b(c, bze.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = vcf.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = caf.b(k, bze.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = vcf.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = caf.b(t5, bze.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = vcf.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = caf.b(D2, bze.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = vcf.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = caf.b(A2, bze.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = vcf.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = caf.b(size8, bze.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = vcf.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = caf.b(v, bze.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = vcf.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = caf.b(r, bze.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = vcf.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = caf.b(A3, bze.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = vcf.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = caf.b(D3, bze.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = vcf.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = caf.b(x, bze.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = vcf.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = caf.b(p, bze.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) zff.l(obj, j);
                        ncf m = m(i10);
                        Class cls10 = vcf.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = bze.h(i14, (gte) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = zff.l(obj, j);
                        Object t6 = t(i10);
                        y8fVar.getClass();
                        y8f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = j4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = j4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = bze.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = bze.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = bze.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = j4c.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = zff.l(obj, j);
                            if (l3 instanceof iye) {
                                n2 = bze.i(i14, (iye) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = bze.t(i14 << 3);
                                o3 = bze.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = vcf.a(i14, zff.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = bze.i(i14, (iye) zff.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = bze.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = bze.t(i14 << 3);
                            o3 = bze.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = j4c.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = j4c.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = bze.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = bze.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = bze.h(i14, (gte) zff.l(obj, j), m(i10));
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
            cffVar2.getClass();
            return ((d3f) obj).zzb.d() + i11;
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
                cffVar = cffVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                cffVar = cffVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = j4c.A(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = j4c.A(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = bze.o(unsafe.getLong(obj, j2)) + bze.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = bze.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = bze.p(unsafe.getInt(obj, j2)) + bze.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = bze.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = bze.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = j4c.A(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof iye) {
                            i3 = bze.i(i22, (iye) object);
                            i20 += i3;
                        } else {
                            t = bze.t(i22 << 3);
                            f = bze.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = vcf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = bze.i(i22, (iye) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = bze.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = bze.t(i22 << 3);
                        f = bze.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = j4c.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = j4c.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = bze.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = bze.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = bze.h(i22, (gte) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = vcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = vcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = vcf.a;
                    if (list9.size() != 0) {
                        i3 = j4c.C(i22, list9.size(), vcf.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = vcf.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = j4c.C(i22, size10, vcf.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = vcf.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = j4c.C(i22, size11, vcf.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = vcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = vcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = vcf.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (bze.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = vcf.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = vcf.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = vcf.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = vcf.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = j4c.C(i22, size13, vcf.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = vcf.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = j4c.C(i22, size14, vcf.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = vcf.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = vcf.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = vcf.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = j4c.C(i22, size15, vcf.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = vcf.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = j4c.C(i22, size16, vcf.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = vcf.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = caf.b(D4, bze.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = vcf.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = caf.b(A5, bze.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = vcf.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = caf.b(c2, bze.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = vcf.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = caf.b(k2, bze.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = vcf.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = caf.b(t7, bze.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = vcf.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = caf.b(D5, bze.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = vcf.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = caf.b(A6, bze.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = vcf.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = caf.b(size17, bze.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = vcf.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = caf.b(v2, bze.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = vcf.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = caf.b(r2, bze.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = vcf.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = caf.b(A7, bze.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = vcf.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = caf.b(D6, bze.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = vcf.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = caf.b(x2, bze.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = vcf.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = caf.b(p2, bze.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    ncf m2 = m(i19);
                    Class cls20 = vcf.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += bze.h(i22, (gte) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    y8fVar.getClass();
                    y8f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = j4c.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = j4c.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = bze.o(A(j2, obj)) + bze.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = bze.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = bze.t(i22 << 3);
                        f = bze.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = bze.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = bze.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = j4c.A(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof iye) {
                            i5 = bze.i(i22, (iye) object3);
                            i20 += i5;
                        } else {
                            t3 = bze.t(i22 << 3);
                            f2 = bze.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = vcf.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = bze.i(i22, (iye) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = bze.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = bze.t(i22 << 3);
                        f2 = bze.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = j4c.A(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = j4c.A(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = bze.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = bze.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = bze.h(i22, (gte) unsafe.getObject(obj, j2), m(i19));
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
            cffVar2 = cffVar;
        }
        cffVar2.getClass();
        return ((d3f) obj).zzb.d() + i20;
    }
}
