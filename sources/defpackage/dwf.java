package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class dwf implements lwf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final btf c;
    public final int[] d;
    public final int e;
    public final qvf f;
    public final vwf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public dwf(int[] iArr, Object[] objArr, btf btfVar, int[] iArr2, int i2, qvf qvfVar, vwf vwfVar, guf gufVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = qvfVar;
        this.g = vwfVar;
        this.c = btfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof nuf) {
            return ((nuf) obj).g();
        }
        return true;
    }

    public static defpackage.dwf j(defpackage.kwf r30, defpackage.qvf r31, defpackage.vwf r32, defpackage.guf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwf.j(kwf, qvf, vwf, guf):dwf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) ywf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) ywf.g(obj, j)).longValue();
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
            StringBuilder l = l4c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(nuf nufVar, nuf nufVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(nufVar, nufVar2, i2)) {
                            break;
                        } else {
                            kkc kkcVar = ywf.c;
                            if (Double.doubleToLongBits(kkcVar.k(nufVar, j)) != Double.doubleToLongBits(kkcVar.k(nufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(nufVar, nufVar2, i2)) {
                            break;
                        } else {
                            kkc kkcVar2 = ywf.c;
                            if (Float.floatToIntBits(kkcVar2.p(nufVar, j)) != Float.floatToIntBits(kkcVar2.p(nufVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(nufVar, nufVar2, i2) && ywf.f(nufVar, j) == ywf.f(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(nufVar, nufVar2, i2) && ywf.f(nufVar, j) == ywf.f(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(nufVar, nufVar2, i2) && ywf.f(nufVar, j) == ywf.f(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(nufVar, nufVar2, i2)) {
                            break;
                        } else {
                            kkc kkcVar3 = ywf.c;
                            if (kkcVar3.x(nufVar, j) != kkcVar3.x(nufVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(nufVar, nufVar2, i2) && mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(nufVar, nufVar2, i2) && mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(nufVar, nufVar2, i2) && mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(nufVar, nufVar2, i2) && ywf.f(nufVar, j) == ywf.f(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(nufVar, nufVar2, i2) && ywf.e(nufVar, j) == ywf.e(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(nufVar, nufVar2, i2) && ywf.f(nufVar, j) == ywf.f(nufVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(nufVar, nufVar2, i2) && mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j))) {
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
                        e = mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j));
                        break;
                    case 50:
                        e = mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j));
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
                        if (ywf.e(nufVar, j2) == ywf.e(nufVar2, j2) && mwf.e(ywf.g(nufVar, j), ywf.g(nufVar2, j))) {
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
                if (nufVar.zzc.equals(nufVar2.zzc)) {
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
                                kkc kkcVar = ywf.c;
                                kkcVar.v(obj3, j, kkcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                kkc kkcVar2 = ywf.c;
                                kkcVar2.w(obj3, j, kkcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.c.a.putLong(obj3, j, ywf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.c.a.putLong(obj3, j, ywf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.c.a.putLong(obj3, j, ywf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                kkc kkcVar3 = ywf.c;
                                kkcVar3.s(obj3, j, kkcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.i(obj3, j, ywf.g(obj2, j));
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
                                ywf.i(obj3, j, ywf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.c.a.putLong(obj3, j, ywf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ywf.h(obj3, j, ywf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                ywf.c.a.putLong(obj3, j, ywf.f(obj2, j));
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
                            Class cls = mwf.a;
                            Object g = ywf.g(obj, j);
                            Object g2 = ywf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                pfc.e();
                                return;
                            }
                            pfc.e();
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
                                ywf.i(obj, j, ywf.g(obj2, j));
                                ywf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                ywf.i(obj, j, ywf.g(obj2, j));
                                ywf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    mwf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            hi6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.nuf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwf.d(nuf):int");
    }

    @Override
    public final int e(defpackage.nuf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwf.e(nuf):int");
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
                                    ywf.g(obj, m & 1048575).getClass();
                                    pfc.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(ywf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) ywf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        lwf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(ywf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, tle tleVar) {
        int i2;
        dwf dwfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = dwfVar.a;
            if (i4 < iArr.length) {
                int m = dwfVar.m(i4);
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
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).f(i7, Double.doubleToRawLongBits(ywf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).d(i7, Float.floatToRawIntBits(ywf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            ztf ztfVar = (ztf) tleVar.a;
                            ztfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                ztfVar.j(i10);
                                break;
                            } else {
                                ztfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = ywf.c.x(obj, j);
                            ztf ztfVar2 = (ztf) tleVar.a;
                            ztfVar2.j(i7 << 3);
                            ztfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((ztf) tleVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((ztf) tleVar.a).c(i7, (ptf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            tleVar.e(i7, unsafe.getObject(obj, j), dwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).c(i7, (ptf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            ztf ztfVar3 = (ztf) tleVar.a;
                            ztfVar3.j(i7 << 3);
                            ztfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            ztf ztfVar4 = (ztf) tleVar.a;
                            ztfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                ztfVar4.j(i12);
                                break;
                            } else {
                                ztfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            ((ztf) tleVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            ztf ztfVar5 = (ztf) tleVar.a;
                            ztfVar5.j(i7 << 3);
                            ztfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((ztf) tleVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (dwfVar.v(obj, i4, i6, i5, i2)) {
                            tleVar.d(i7, unsafe.getObject(obj, j), dwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        mwf.q(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        mwf.u(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        mwf.w(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        mwf.d(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        mwf.v(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        mwf.t(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        mwf.s(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        mwf.p(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = mwf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            ztf ztfVar6 = (ztf) tleVar.a;
                            if (list instanceof kvf) {
                                kvf kvfVar = (kvf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = kvfVar.b(i16);
                                    if (b instanceof String) {
                                        ztfVar6.h(i15, (String) b);
                                    } else {
                                        ztfVar6.c(i15, (ptf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    ztfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        lwf o = dwfVar.o(i4);
                        Class cls2 = mwf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                tleVar.e(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = mwf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            tleVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((ztf) tleVar.a).c(i20, (ptf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        mwf.c(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        mwf.r(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        mwf.x(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        mwf.y(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        mwf.a(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        mwf.b(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        mwf.q(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        mwf.u(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        mwf.w(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        mwf.d(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        mwf.v(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        mwf.t(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        mwf.s(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        mwf.p(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        mwf.c(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        mwf.r(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        mwf.x(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        mwf.y(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        mwf.a(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        mwf.b(iArr[i4], (List) unsafe.getObject(obj, j), tleVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        lwf o2 = dwfVar.o(i4);
                        Class cls4 = mwf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                tleVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            dwfVar.b[(i4 / 3) << 1].getClass();
                            pfc.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).f(i7, Double.doubleToRawLongBits(((Double) ywf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).d(i7, Float.floatToRawIntBits(((Float) ywf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (dwfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            ztf ztfVar7 = (ztf) tleVar.a;
                            ztfVar7.j(i7 << 3);
                            if (k >= 0) {
                                ztfVar7.j(k);
                            } else {
                                ztfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (dwfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) ywf.g(obj, j)).booleanValue();
                            ztf ztfVar8 = (ztf) tleVar.a;
                            ztfVar8.j(i7 << 3);
                            ztfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (dwfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((ztf) tleVar.a).h(i7, (String) object2);
                            } else {
                                ((ztf) tleVar.a).c(i7, (ptf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (dwfVar.i(i7, i4, obj)) {
                            tleVar.e(i7, unsafe.getObject(obj, j), dwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).c(i7, (ptf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (dwfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            ztf ztfVar9 = (ztf) tleVar.a;
                            ztfVar9.j(i7 << 3);
                            ztfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (dwfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            ztf ztfVar10 = (ztf) tleVar.a;
                            ztfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                ztfVar10.j(k3);
                            } else {
                                ztfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (dwfVar.i(i7, i4, obj)) {
                            ((ztf) tleVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (dwfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            ztf ztfVar11 = (ztf) tleVar.a;
                            ztfVar11.j(i7 << 3);
                            ztfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (dwfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((ztf) tleVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (dwfVar.i(i7, i4, obj)) {
                            tleVar.d(i7, unsafe.getObject(obj, j), dwfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                dwfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                dwfVar.g.getClass();
                uwf uwfVar = ((nuf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (ywf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final lwf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        lwf lwfVar = (lwf) objArr[i3];
        if (lwfVar != null) {
            return lwfVar;
        }
        lwf a = iwf.c.a((Class) objArr[i3 + 1]);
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
            lwf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    nuf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                nuf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        qqf.c(this.a[i2], obj2);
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
            lwf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    nuf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                ywf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                nuf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        qqf.c(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        ywf.h(obj, j, ywf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(nuf nufVar, nuf nufVar2, int i2) {
        if (u(i2, nufVar) == u(i2, nufVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwf.u(int, java.lang.Object):boolean");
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
    public final nuf zzc() {
        return (nuf) ((nuf) this.c).h(4, null);
    }
}
