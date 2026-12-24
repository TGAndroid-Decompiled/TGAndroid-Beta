package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class nzf implements vzf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final lwf c;
    public final int[] d;
    public final int e;
    public final azf f;
    public final f0g g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public nzf(int[] iArr, Object[] objArr, lwf lwfVar, int[] iArr2, int i2, azf azfVar, f0g f0gVar, qxf qxfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = azfVar;
        this.g = f0gVar;
        this.c = lwfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof xxf) {
            return ((xxf) obj).g();
        }
        return true;
    }

    public static defpackage.nzf j(defpackage.uzf r30, defpackage.azf r31, defpackage.f0g r32, defpackage.qxf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzf.j(uzf, azf, f0g, qxf):nzf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) i0g.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) i0g.g(obj, j)).longValue();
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
            StringBuilder l = m0c.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(xxf xxfVar, xxf xxfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(xxfVar, xxfVar2, i2)) {
                            break;
                        } else {
                            enc encVar = i0g.c;
                            if (Double.doubleToLongBits(encVar.k(xxfVar, j)) != Double.doubleToLongBits(encVar.k(xxfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(xxfVar, xxfVar2, i2)) {
                            break;
                        } else {
                            enc encVar2 = i0g.c;
                            if (Float.floatToIntBits(encVar2.p(xxfVar, j)) != Float.floatToIntBits(encVar2.p(xxfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(xxfVar, xxfVar2, i2) && i0g.f(xxfVar, j) == i0g.f(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(xxfVar, xxfVar2, i2) && i0g.f(xxfVar, j) == i0g.f(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(xxfVar, xxfVar2, i2) && i0g.f(xxfVar, j) == i0g.f(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(xxfVar, xxfVar2, i2)) {
                            break;
                        } else {
                            enc encVar3 = i0g.c;
                            if (encVar3.x(xxfVar, j) != encVar3.x(xxfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(xxfVar, xxfVar2, i2) && wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(xxfVar, xxfVar2, i2) && wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(xxfVar, xxfVar2, i2) && wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(xxfVar, xxfVar2, i2) && i0g.f(xxfVar, j) == i0g.f(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(xxfVar, xxfVar2, i2) && i0g.e(xxfVar, j) == i0g.e(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(xxfVar, xxfVar2, i2) && i0g.f(xxfVar, j) == i0g.f(xxfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(xxfVar, xxfVar2, i2) && wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j))) {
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
                        e = wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j));
                        break;
                    case 50:
                        e = wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j));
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
                        if (i0g.e(xxfVar, j2) == i0g.e(xxfVar2, j2) && wzf.e(i0g.g(xxfVar, j), i0g.g(xxfVar2, j))) {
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
                if (xxfVar.zzc.equals(xxfVar2.zzc)) {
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
                                enc encVar = i0g.c;
                                encVar.v(obj3, j, encVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                enc encVar2 = i0g.c;
                                encVar2.w(obj3, j, encVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.c.a.putLong(obj3, j, i0g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.c.a.putLong(obj3, j, i0g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.c.a.putLong(obj3, j, i0g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                enc encVar3 = i0g.c;
                                encVar3.s(obj3, j, encVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.i(obj3, j, i0g.g(obj2, j));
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
                                i0g.i(obj3, j, i0g.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.c.a.putLong(obj3, j, i0g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i0g.h(obj3, j, i0g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                i0g.c.a.putLong(obj3, j, i0g.f(obj2, j));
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
                            Class cls = wzf.a;
                            Object g = i0g.g(obj, j);
                            Object g2 = i0g.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                gic.e();
                                return;
                            }
                            gic.e();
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
                                i0g.i(obj, j, i0g.g(obj2, j));
                                i0g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                i0g.i(obj, j, i0g.g(obj2, j));
                                i0g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    wzf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            vi6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.xxf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzf.d(xxf):int");
    }

    @Override
    public final int e(defpackage.xxf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzf.e(xxf):int");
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
                                    i0g.g(obj, m & 1048575).getClass();
                                    gic.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(i0g.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) i0g.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        vzf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(i0g.g(obj, m & 1048575))) {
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
    public final void g(Object obj, yfe yfeVar) {
        int i2;
        nzf nzfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = nzfVar.a;
            if (i4 < iArr.length) {
                int m = nzfVar.m(i4);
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
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).f(i7, Double.doubleToRawLongBits(i0g.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).d(i7, Float.floatToRawIntBits(i0g.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            jxf jxfVar = (jxf) yfeVar.a;
                            jxfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                jxfVar.j(i10);
                                break;
                            } else {
                                jxfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = i0g.c.x(obj, j);
                            jxf jxfVar2 = (jxf) yfeVar.a;
                            jxfVar2.j(i7 << 3);
                            jxfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((jxf) yfeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((jxf) yfeVar.a).c(i7, (zwf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            yfeVar.f(i7, unsafe.getObject(obj, j), nzfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).c(i7, (zwf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            jxf jxfVar3 = (jxf) yfeVar.a;
                            jxfVar3.j(i7 << 3);
                            jxfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            jxf jxfVar4 = (jxf) yfeVar.a;
                            jxfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                jxfVar4.j(i12);
                                break;
                            } else {
                                jxfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            ((jxf) yfeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            jxf jxfVar5 = (jxf) yfeVar.a;
                            jxfVar5.j(i7 << 3);
                            jxfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((jxf) yfeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (nzfVar.v(obj, i4, i6, i5, i2)) {
                            yfeVar.d(i7, unsafe.getObject(obj, j), nzfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        wzf.q(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        wzf.u(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        wzf.w(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        wzf.d(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        wzf.v(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        wzf.t(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        wzf.s(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        wzf.p(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = wzf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            jxf jxfVar6 = (jxf) yfeVar.a;
                            if (list instanceof uyf) {
                                uyf uyfVar = (uyf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = uyfVar.b(i16);
                                    if (b instanceof String) {
                                        jxfVar6.h(i15, (String) b);
                                    } else {
                                        jxfVar6.c(i15, (zwf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    jxfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        vzf o = nzfVar.o(i4);
                        Class cls2 = wzf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                yfeVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = wzf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            yfeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((jxf) yfeVar.a).c(i20, (zwf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        wzf.c(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        wzf.r(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        wzf.x(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        wzf.y(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        wzf.a(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        wzf.b(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        wzf.q(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        wzf.u(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        wzf.w(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        wzf.d(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        wzf.v(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        wzf.t(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        wzf.s(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        wzf.p(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        wzf.c(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        wzf.r(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        wzf.x(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        wzf.y(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        wzf.a(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        wzf.b(iArr[i4], (List) unsafe.getObject(obj, j), yfeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        vzf o2 = nzfVar.o(i4);
                        Class cls4 = wzf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                yfeVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            nzfVar.b[(i4 / 3) << 1].getClass();
                            gic.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).f(i7, Double.doubleToRawLongBits(((Double) i0g.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).d(i7, Float.floatToRawIntBits(((Float) i0g.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (nzfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            jxf jxfVar7 = (jxf) yfeVar.a;
                            jxfVar7.j(i7 << 3);
                            if (k >= 0) {
                                jxfVar7.j(k);
                            } else {
                                jxfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (nzfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) i0g.g(obj, j)).booleanValue();
                            jxf jxfVar8 = (jxf) yfeVar.a;
                            jxfVar8.j(i7 << 3);
                            jxfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (nzfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((jxf) yfeVar.a).h(i7, (String) object2);
                            } else {
                                ((jxf) yfeVar.a).c(i7, (zwf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (nzfVar.i(i7, i4, obj)) {
                            yfeVar.f(i7, unsafe.getObject(obj, j), nzfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).c(i7, (zwf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (nzfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            jxf jxfVar9 = (jxf) yfeVar.a;
                            jxfVar9.j(i7 << 3);
                            jxfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (nzfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            jxf jxfVar10 = (jxf) yfeVar.a;
                            jxfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                jxfVar10.j(k3);
                            } else {
                                jxfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (nzfVar.i(i7, i4, obj)) {
                            ((jxf) yfeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (nzfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            jxf jxfVar11 = (jxf) yfeVar.a;
                            jxfVar11.j(i7 << 3);
                            jxfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (nzfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((jxf) yfeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (nzfVar.i(i7, i4, obj)) {
                            yfeVar.d(i7, unsafe.getObject(obj, j), nzfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                nzfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                nzfVar.g.getClass();
                e0g e0gVar = ((xxf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (i0g.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final vzf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        vzf vzfVar = (vzf) objArr[i3];
        if (vzfVar != null) {
            return vzfVar;
        }
        vzf a = szf.c.a((Class) objArr[i3 + 1]);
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
            vzf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    xxf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                xxf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        tsf.d(this.a[i2], obj2);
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
            vzf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    xxf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                i0g.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                xxf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        tsf.d(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        i0g.h(obj, j, i0g.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(xxf xxfVar, xxf xxfVar2, int i2) {
        if (u(i2, xxfVar) == u(i2, xxfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nzf.u(int, java.lang.Object):boolean");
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
    public final xxf zzc() {
        return (xxf) ((xxf) this.c).h(4, null);
    }
}
