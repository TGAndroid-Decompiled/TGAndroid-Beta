package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class fwf implements nwf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final dtf c;
    public final int[] d;
    public final int e;
    public final svf f;
    public final xwf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public fwf(int[] iArr, Object[] objArr, dtf dtfVar, int[] iArr2, int i2, svf svfVar, xwf xwfVar, iuf iufVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = svfVar;
        this.g = xwfVar;
        this.c = dtfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof puf) {
            return ((puf) obj).g();
        }
        return true;
    }

    public static defpackage.fwf j(defpackage.mwf r30, defpackage.svf r31, defpackage.xwf r32, defpackage.iuf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.j(mwf, svf, xwf, iuf):fwf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) axf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) axf.g(obj, j)).longValue();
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
            StringBuilder l = n4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(puf pufVar, puf pufVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(pufVar, pufVar2, i2)) {
                            break;
                        } else {
                            mkc mkcVar = axf.c;
                            if (Double.doubleToLongBits(mkcVar.k(pufVar, j)) != Double.doubleToLongBits(mkcVar.k(pufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(pufVar, pufVar2, i2)) {
                            break;
                        } else {
                            mkc mkcVar2 = axf.c;
                            if (Float.floatToIntBits(mkcVar2.p(pufVar, j)) != Float.floatToIntBits(mkcVar2.p(pufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(pufVar, pufVar2, i2) && axf.f(pufVar, j) == axf.f(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(pufVar, pufVar2, i2) && axf.f(pufVar, j) == axf.f(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(pufVar, pufVar2, i2) && axf.f(pufVar, j) == axf.f(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(pufVar, pufVar2, i2)) {
                            break;
                        } else {
                            mkc mkcVar3 = axf.c;
                            if (mkcVar3.x(pufVar, j) != mkcVar3.x(pufVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(pufVar, pufVar2, i2) && owf.e(axf.g(pufVar, j), axf.g(pufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(pufVar, pufVar2, i2) && owf.e(axf.g(pufVar, j), axf.g(pufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(pufVar, pufVar2, i2) && owf.e(axf.g(pufVar, j), axf.g(pufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(pufVar, pufVar2, i2) && axf.f(pufVar, j) == axf.f(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(pufVar, pufVar2, i2) && axf.e(pufVar, j) == axf.e(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(pufVar, pufVar2, i2) && axf.f(pufVar, j) == axf.f(pufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(pufVar, pufVar2, i2) && owf.e(axf.g(pufVar, j), axf.g(pufVar2, j))) {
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
                        e = owf.e(axf.g(pufVar, j), axf.g(pufVar2, j));
                        break;
                    case 50:
                        e = owf.e(axf.g(pufVar, j), axf.g(pufVar2, j));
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
                        if (axf.e(pufVar, j2) == axf.e(pufVar2, j2) && owf.e(axf.g(pufVar, j), axf.g(pufVar2, j))) {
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
                if (pufVar.zzc.equals(pufVar2.zzc)) {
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
                                mkc mkcVar = axf.c;
                                mkcVar.v(obj3, j, mkcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                mkc mkcVar2 = axf.c;
                                mkcVar2.w(obj3, j, mkcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.c.a.putLong(obj3, j, axf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.c.a.putLong(obj3, j, axf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.c.a.putLong(obj3, j, axf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                mkc mkcVar3 = axf.c;
                                mkcVar3.s(obj3, j, mkcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.i(obj3, j, axf.g(obj2, j));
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
                                axf.i(obj3, j, axf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.c.a.putLong(obj3, j, axf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                axf.h(obj3, j, axf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                axf.c.a.putLong(obj3, j, axf.f(obj2, j));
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
                            Class cls = owf.a;
                            Object g = axf.g(obj, j);
                            Object g2 = axf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                rfc.e();
                                return;
                            }
                            rfc.e();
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
                                axf.i(obj, j, axf.g(obj2, j));
                                axf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                axf.i(obj, j, axf.g(obj2, j));
                                axf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    owf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            ji6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.puf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.d(puf):int");
    }

    @Override
    public final int e(defpackage.puf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.e(puf):int");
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
                                    axf.g(obj, m & 1048575).getClass();
                                    rfc.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(axf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) axf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        nwf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(axf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, vle vleVar) {
        int i2;
        fwf fwfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = fwfVar.a;
            if (i4 < iArr.length) {
                int m = fwfVar.m(i4);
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
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).f(i7, Double.doubleToRawLongBits(axf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).d(i7, Float.floatToRawIntBits(axf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            buf bufVar = (buf) vleVar.a;
                            bufVar.j(i7 << 3);
                            if (i10 >= 0) {
                                bufVar.j(i10);
                                break;
                            } else {
                                bufVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = axf.c.x(obj, j);
                            buf bufVar2 = (buf) vleVar.a;
                            bufVar2.j(i7 << 3);
                            bufVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((buf) vleVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((buf) vleVar.a).c(i7, (rtf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            vleVar.e(i7, unsafe.getObject(obj, j), fwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).c(i7, (rtf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            buf bufVar3 = (buf) vleVar.a;
                            bufVar3.j(i7 << 3);
                            bufVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            buf bufVar4 = (buf) vleVar.a;
                            bufVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                bufVar4.j(i12);
                                break;
                            } else {
                                bufVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            ((buf) vleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            buf bufVar5 = (buf) vleVar.a;
                            bufVar5.j(i7 << 3);
                            bufVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((buf) vleVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (fwfVar.v(obj, i4, i6, i5, i2)) {
                            vleVar.d(i7, unsafe.getObject(obj, j), fwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        owf.q(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        owf.u(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        owf.w(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        owf.d(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        owf.v(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        owf.t(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        owf.s(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        owf.p(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = owf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            buf bufVar6 = (buf) vleVar.a;
                            if (list instanceof mvf) {
                                mvf mvfVar = (mvf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = mvfVar.b(i16);
                                    if (b instanceof String) {
                                        bufVar6.h(i15, (String) b);
                                    } else {
                                        bufVar6.c(i15, (rtf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    bufVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        nwf o = fwfVar.o(i4);
                        Class cls2 = owf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                vleVar.e(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = owf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            vleVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((buf) vleVar.a).c(i20, (rtf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        owf.c(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        owf.r(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        owf.x(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        owf.y(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        owf.a(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        owf.b(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        owf.q(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        owf.u(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        owf.w(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        owf.d(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        owf.v(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        owf.t(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        owf.s(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        owf.p(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        owf.c(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        owf.r(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        owf.x(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        owf.y(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        owf.a(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        owf.b(iArr[i4], (List) unsafe.getObject(obj, j), vleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        nwf o2 = fwfVar.o(i4);
                        Class cls4 = owf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                vleVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            fwfVar.b[(i4 / 3) << 1].getClass();
                            rfc.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).f(i7, Double.doubleToRawLongBits(((Double) axf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).d(i7, Float.floatToRawIntBits(((Float) axf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (fwfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            buf bufVar7 = (buf) vleVar.a;
                            bufVar7.j(i7 << 3);
                            if (k >= 0) {
                                bufVar7.j(k);
                            } else {
                                bufVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (fwfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) axf.g(obj, j)).booleanValue();
                            buf bufVar8 = (buf) vleVar.a;
                            bufVar8.j(i7 << 3);
                            bufVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (fwfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((buf) vleVar.a).h(i7, (String) object2);
                            } else {
                                ((buf) vleVar.a).c(i7, (rtf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (fwfVar.i(i7, i4, obj)) {
                            vleVar.e(i7, unsafe.getObject(obj, j), fwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).c(i7, (rtf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (fwfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            buf bufVar9 = (buf) vleVar.a;
                            bufVar9.j(i7 << 3);
                            bufVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (fwfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            buf bufVar10 = (buf) vleVar.a;
                            bufVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                bufVar10.j(k3);
                            } else {
                                bufVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (fwfVar.i(i7, i4, obj)) {
                            ((buf) vleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (fwfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            buf bufVar11 = (buf) vleVar.a;
                            bufVar11.j(i7 << 3);
                            bufVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (fwfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((buf) vleVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (fwfVar.i(i7, i4, obj)) {
                            vleVar.d(i7, unsafe.getObject(obj, j), fwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                fwfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                fwfVar.g.getClass();
                wwf wwfVar = ((puf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (axf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final nwf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        nwf nwfVar = (nwf) objArr[i3];
        if (nwfVar != null) {
            return nwfVar;
        }
        nwf a = kwf.c.a((Class) objArr[i3 + 1]);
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
            nwf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    puf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                puf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        sqf.c(this.a[i2], obj2);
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
            nwf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    puf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                axf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                puf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        sqf.c(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        axf.h(obj, j, axf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(puf pufVar, puf pufVar2, int i2) {
        if (u(i2, pufVar) == u(i2, pufVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwf.u(int, java.lang.Object):boolean");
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
    public final puf zzc() {
        return (puf) ((puf) this.c).h(4, null);
    }
}
