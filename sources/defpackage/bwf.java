package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class bwf implements jwf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final zsf c;
    public final int[] d;
    public final int e;
    public final ovf f;
    public final twf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public bwf(int[] iArr, Object[] objArr, zsf zsfVar, int[] iArr2, int i2, ovf ovfVar, twf twfVar, euf eufVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = ovfVar;
        this.g = twfVar;
        this.c = zsfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof luf) {
            return ((luf) obj).g();
        }
        return true;
    }

    public static defpackage.bwf j(defpackage.iwf r30, defpackage.ovf r31, defpackage.twf r32, defpackage.euf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwf.j(iwf, ovf, twf, euf):bwf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) wwf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) wwf.g(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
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
            StringBuilder l = j4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(luf lufVar, luf lufVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(lufVar, lufVar2, i2)) {
                            break;
                        } else {
                            ikc ikcVar = wwf.c;
                            if (Double.doubleToLongBits(ikcVar.k(lufVar, j)) != Double.doubleToLongBits(ikcVar.k(lufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(lufVar, lufVar2, i2)) {
                            break;
                        } else {
                            ikc ikcVar2 = wwf.c;
                            if (Float.floatToIntBits(ikcVar2.p(lufVar, j)) != Float.floatToIntBits(ikcVar2.p(lufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(lufVar, lufVar2, i2) && wwf.f(lufVar, j) == wwf.f(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(lufVar, lufVar2, i2) && wwf.f(lufVar, j) == wwf.f(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(lufVar, lufVar2, i2) && wwf.f(lufVar, j) == wwf.f(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(lufVar, lufVar2, i2)) {
                            break;
                        } else {
                            ikc ikcVar3 = wwf.c;
                            if (ikcVar3.x(lufVar, j) != ikcVar3.x(lufVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(lufVar, lufVar2, i2) && kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(lufVar, lufVar2, i2) && kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(lufVar, lufVar2, i2) && kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(lufVar, lufVar2, i2) && wwf.f(lufVar, j) == wwf.f(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(lufVar, lufVar2, i2) && wwf.e(lufVar, j) == wwf.e(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(lufVar, lufVar2, i2) && wwf.f(lufVar, j) == wwf.f(lufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(lufVar, lufVar2, i2) && kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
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
                        e = kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j));
                        break;
                    case 50:
                        e = kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j));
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
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (wwf.e(lufVar, j2) == wwf.e(lufVar2, j2) && kwf.e(wwf.g(lufVar, j), wwf.g(lufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    default:
                        i2 += 3;
                }
                if (e) {
                    i2 += 3;
                }
            } else {
                this.g.getClass();
                if (lufVar.zzc.equals(lufVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (h(obj)) {
            obj2.getClass();
            int i2 = 0;
            while (true) {
                int[] iArr = this.a;
                if (i2 < iArr.length) {
                    int m = m(i2);
                    int i3 = m & 1048575;
                    int l = l(m);
                    int i4 = iArr[i2];
                    long j = i3;
                    switch (l) {
                        case 0:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ikc ikcVar = wwf.c;
                                ikcVar.v(obj3, j, ikcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ikc ikcVar2 = wwf.c;
                                ikcVar2.w(obj3, j, ikcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.c.a.putLong(obj3, j, wwf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.c.a.putLong(obj3, j, wwf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.c.a.putLong(obj3, j, wwf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ikc ikcVar3 = wwf.c;
                                ikcVar3.s(obj3, j, ikcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.i(obj3, j, wwf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            q(i2, obj3, obj2);
                            continue;
                            i2 += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.i(obj3, j, wwf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.c.a.putLong(obj3, j, wwf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                wwf.h(obj3, j, wwf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                wwf.c.a.putLong(obj3, j, wwf.f(obj2, j));
                                s(i2, obj3);
                                continue;
                                i2 += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            q(i2, obj, obj2);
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
                            this.f.b(j, obj, obj2);
                            break;
                        case 50:
                            Class cls = kwf.a;
                            Object g = wwf.g(obj, j);
                            Object g2 = wwf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                nfc.e();
                                return;
                            }
                            nfc.e();
                            return;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (i(i4, i2, obj2)) {
                                wwf.i(obj, j, wwf.g(obj2, j));
                                wwf.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 60:
                            r(i2, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (i(i4, i2, obj2)) {
                                wwf.i(obj, j, wwf.g(obj2, j));
                                wwf.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 68:
                            r(i2, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                } else {
                    kwf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            gi6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.luf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwf.d(luf):int");
    }

    @Override
    public final int e(defpackage.luf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwf.e(luf):int");
    }

    @Override
    public final boolean f(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.e) {
            int i8 = this.d[i6];
            int[] iArr = this.a;
            int i9 = iArr[i8];
            int m = m(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = i.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m) == 0 || v(obj, i3, i2, i4, i12)) {
                int l = l(m);
                if (l != 9 && l != 17) {
                    if (l != 27) {
                        if (l != 60 && l != 68) {
                            if (l != 49) {
                                if (l == 50) {
                                    wwf.g(obj, m & 1048575).getClass();
                                    nfc.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(wwf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) wwf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        jwf o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.f(list.get(i14))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(wwf.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void g(Object obj, rle rleVar) {
        int i2;
        bwf bwfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = bwfVar.a;
            if (i4 < iArr.length) {
                int m = bwfVar.m(i4);
                int l = l(m);
                int i7 = iArr[i4];
                Unsafe unsafe = i;
                if (l <= 17) {
                    int i8 = iArr[i4 + 2];
                    int i9 = i8 & i3;
                    if (i9 != i6) {
                        if (i9 == i3) {
                            i5 = 0;
                        } else {
                            i5 = unsafe.getInt(obj, i9);
                        }
                        i6 = i9;
                    }
                    i2 = 1 << (i8 >>> 20);
                } else {
                    i2 = 0;
                }
                long j = m & i3;
                switch (l) {
                    case 0:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).f(i7, Double.doubleToRawLongBits(wwf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).d(i7, Float.floatToRawIntBits(wwf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            xtf xtfVar = (xtf) rleVar.a;
                            xtfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                xtfVar.j(i10);
                                break;
                            } else {
                                xtfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = wwf.c.x(obj, j);
                            xtf xtfVar2 = (xtf) rleVar.a;
                            xtfVar2.j(i7 << 3);
                            xtfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((xtf) rleVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((xtf) rleVar.a).c(i7, (ntf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            rleVar.e(i7, unsafe.getObject(obj, j), bwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).c(i7, (ntf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            xtf xtfVar3 = (xtf) rleVar.a;
                            xtfVar3.j(i7 << 3);
                            xtfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            xtf xtfVar4 = (xtf) rleVar.a;
                            xtfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                xtfVar4.j(i12);
                                break;
                            } else {
                                xtfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            ((xtf) rleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            xtf xtfVar5 = (xtf) rleVar.a;
                            xtfVar5.j(i7 << 3);
                            xtfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((xtf) rleVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (bwfVar.v(obj, i4, i6, i5, i2)) {
                            rleVar.d(i7, unsafe.getObject(obj, j), bwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        kwf.q(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        kwf.u(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        kwf.w(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        kwf.d(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        kwf.v(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        kwf.t(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        kwf.s(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        kwf.p(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = kwf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            xtf xtfVar6 = (xtf) rleVar.a;
                            if (list instanceof ivf) {
                                ivf ivfVar = (ivf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = ivfVar.b(i16);
                                    if (b instanceof String) {
                                        xtfVar6.h(i15, (String) b);
                                    } else {
                                        xtfVar6.c(i15, (ntf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    xtfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        jwf o = bwfVar.o(i4);
                        Class cls2 = kwf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                rleVar.e(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = kwf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            rleVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((xtf) rleVar.a).c(i20, (ntf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        kwf.c(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        kwf.r(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        kwf.x(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        kwf.y(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        kwf.a(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        kwf.b(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        kwf.q(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        kwf.u(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        kwf.w(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        kwf.d(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        kwf.v(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        kwf.t(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        kwf.s(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        kwf.p(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        kwf.c(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        kwf.r(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        kwf.x(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        kwf.y(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        kwf.a(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        kwf.b(iArr[i4], (List) unsafe.getObject(obj, j), rleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        jwf o2 = bwfVar.o(i4);
                        Class cls4 = kwf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                rleVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            bwfVar.b[(i4 / 3) << 1].getClass();
                            nfc.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).f(i7, Double.doubleToRawLongBits(((Double) wwf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).d(i7, Float.floatToRawIntBits(((Float) wwf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (bwfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            xtf xtfVar7 = (xtf) rleVar.a;
                            xtfVar7.j(i7 << 3);
                            if (k >= 0) {
                                xtfVar7.j(k);
                            } else {
                                xtfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (bwfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) wwf.g(obj, j)).booleanValue();
                            xtf xtfVar8 = (xtf) rleVar.a;
                            xtfVar8.j(i7 << 3);
                            xtfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (bwfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((xtf) rleVar.a).h(i7, (String) object2);
                            } else {
                                ((xtf) rleVar.a).c(i7, (ntf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (bwfVar.i(i7, i4, obj)) {
                            rleVar.e(i7, unsafe.getObject(obj, j), bwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).c(i7, (ntf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (bwfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            xtf xtfVar9 = (xtf) rleVar.a;
                            xtfVar9.j(i7 << 3);
                            xtfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (bwfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            xtf xtfVar10 = (xtf) rleVar.a;
                            xtfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                xtfVar10.j(k3);
                            } else {
                                xtfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (bwfVar.i(i7, i4, obj)) {
                            ((xtf) rleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (bwfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            xtf xtfVar11 = (xtf) rleVar.a;
                            xtfVar11.j(i7 << 3);
                            xtfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (bwfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((xtf) rleVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (bwfVar.i(i7, i4, obj)) {
                            rleVar.d(i7, unsafe.getObject(obj, j), bwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                bwfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                bwfVar.g.getClass();
                swf swfVar = ((luf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (wwf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final jwf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        jwf jwfVar = (jwf) objArr[i3];
        if (jwfVar != null) {
            return jwfVar;
        }
        jwf a = gwf.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (!u(i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            jwf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    luf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                luf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        oqf.c(this.a[i2], obj2);
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (!i(i3, i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            jwf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    luf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                wwf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                luf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        oqf.c(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        wwf.h(obj, j, wwf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(luf lufVar, luf lufVar2, int i2) {
        if (u(i2, lufVar) == u(i2, lufVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bwf.u(int, java.lang.Object):boolean");
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return u(i2, obj);
        }
        if ((i4 & i5) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final luf zzc() {
        return (luf) ((luf) this.c).h(4, null);
    }
}
