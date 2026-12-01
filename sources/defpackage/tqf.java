package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class tqf implements brf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final rnf c;
    public final int[] d;
    public final int e;
    public final gqf f;
    public final lrf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public tqf(int[] iArr, Object[] objArr, rnf rnfVar, int[] iArr2, int i2, gqf gqfVar, lrf lrfVar, wof wofVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = gqfVar;
        this.g = lrfVar;
        this.c = rnfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof dpf) {
            return ((dpf) obj).g();
        }
        return true;
    }

    public static defpackage.tqf j(defpackage.arf r30, defpackage.gqf r31, defpackage.lrf r32, defpackage.wof r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqf.j(arf, gqf, lrf, wof):tqf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) orf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) orf.g(obj, j)).longValue();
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
            StringBuilder m = psb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(dpf dpfVar, dpf dpfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(dpfVar, dpfVar2, i2)) {
                            break;
                        } else {
                            hfc hfcVar = orf.c;
                            if (Double.doubleToLongBits(hfcVar.k(dpfVar, j)) != Double.doubleToLongBits(hfcVar.k(dpfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(dpfVar, dpfVar2, i2)) {
                            break;
                        } else {
                            hfc hfcVar2 = orf.c;
                            if (Float.floatToIntBits(hfcVar2.p(dpfVar, j)) != Float.floatToIntBits(hfcVar2.p(dpfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(dpfVar, dpfVar2, i2) && orf.f(dpfVar, j) == orf.f(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(dpfVar, dpfVar2, i2) && orf.f(dpfVar, j) == orf.f(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(dpfVar, dpfVar2, i2) && orf.f(dpfVar, j) == orf.f(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(dpfVar, dpfVar2, i2)) {
                            break;
                        } else {
                            hfc hfcVar3 = orf.c;
                            if (hfcVar3.x(dpfVar, j) != hfcVar3.x(dpfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(dpfVar, dpfVar2, i2) && crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(dpfVar, dpfVar2, i2) && crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(dpfVar, dpfVar2, i2) && crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(dpfVar, dpfVar2, i2) && orf.f(dpfVar, j) == orf.f(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(dpfVar, dpfVar2, i2) && orf.e(dpfVar, j) == orf.e(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(dpfVar, dpfVar2, i2) && orf.f(dpfVar, j) == orf.f(dpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(dpfVar, dpfVar2, i2) && crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j))) {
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
                        e = crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j));
                        break;
                    case 50:
                        e = crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j));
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
                        if (orf.e(dpfVar, j2) == orf.e(dpfVar2, j2) && crf.e(orf.g(dpfVar, j), orf.g(dpfVar2, j))) {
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
                if (dpfVar.zzc.equals(dpfVar2.zzc)) {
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
                                hfc hfcVar = orf.c;
                                hfcVar.v(obj3, j, hfcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                hfc hfcVar2 = orf.c;
                                hfcVar2.w(obj3, j, hfcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.c.a.putLong(obj3, j, orf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.c.a.putLong(obj3, j, orf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.c.a.putLong(obj3, j, orf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                hfc hfcVar3 = orf.c;
                                hfcVar3.s(obj3, j, hfcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.i(obj3, j, orf.g(obj2, j));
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
                                orf.i(obj3, j, orf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.c.a.putLong(obj3, j, orf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                orf.h(obj3, j, orf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                orf.c.a.putLong(obj3, j, orf.f(obj2, j));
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
                            Class cls = crf.a;
                            Object g = orf.g(obj, j);
                            Object g2 = orf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                nic.d();
                                return;
                            }
                            nic.d();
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
                                orf.i(obj, j, orf.g(obj2, j));
                                orf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                orf.i(obj, j, orf.g(obj2, j));
                                orf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    crf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            te6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.dpf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqf.d(dpf):int");
    }

    @Override
    public final int e(defpackage.dpf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqf.e(dpf):int");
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
                                    orf.g(obj, m & 1048575).getClass();
                                    nic.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(orf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) orf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        brf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(orf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, kge kgeVar) {
        int i2;
        tqf tqfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = tqfVar.a;
            if (i4 < iArr.length) {
                int m = tqfVar.m(i4);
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
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).f(i7, Double.doubleToRawLongBits(orf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).d(i7, Float.floatToRawIntBits(orf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            pof pofVar = (pof) kgeVar.a;
                            pofVar.j(i7 << 3);
                            if (i10 >= 0) {
                                pofVar.j(i10);
                                break;
                            } else {
                                pofVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = orf.c.x(obj, j);
                            pof pofVar2 = (pof) kgeVar.a;
                            pofVar2.j(i7 << 3);
                            pofVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((pof) kgeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((pof) kgeVar.a).c(i7, (fof) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            kgeVar.f(i7, unsafe.getObject(obj, j), tqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).c(i7, (fof) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            pof pofVar3 = (pof) kgeVar.a;
                            pofVar3.j(i7 << 3);
                            pofVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            pof pofVar4 = (pof) kgeVar.a;
                            pofVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                pofVar4.j(i12);
                                break;
                            } else {
                                pofVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            ((pof) kgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            pof pofVar5 = (pof) kgeVar.a;
                            pofVar5.j(i7 << 3);
                            pofVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((pof) kgeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (tqfVar.v(obj, i4, i6, i5, i2)) {
                            kgeVar.e(i7, unsafe.getObject(obj, j), tqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        crf.q(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        crf.u(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        crf.w(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        crf.d(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        crf.v(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        crf.t(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        crf.s(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        crf.p(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = crf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            pof pofVar6 = (pof) kgeVar.a;
                            if (list instanceof aqf) {
                                aqf aqfVar = (aqf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = aqfVar.b(i16);
                                    if (b instanceof String) {
                                        pofVar6.h(i15, (String) b);
                                    } else {
                                        pofVar6.c(i15, (fof) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    pofVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        brf o = tqfVar.o(i4);
                        Class cls2 = crf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                kgeVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = crf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            kgeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((pof) kgeVar.a).c(i20, (fof) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        crf.c(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        crf.r(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        crf.x(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        crf.y(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        crf.a(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        crf.b(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        crf.q(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        crf.u(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        crf.w(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        crf.d(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        crf.v(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        crf.t(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        crf.s(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        crf.p(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        crf.c(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        crf.r(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        crf.x(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        crf.y(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        crf.a(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        crf.b(iArr[i4], (List) unsafe.getObject(obj, j), kgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        brf o2 = tqfVar.o(i4);
                        Class cls4 = crf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                kgeVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            tqfVar.b[(i4 / 3) << 1].getClass();
                            nic.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).f(i7, Double.doubleToRawLongBits(((Double) orf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).d(i7, Float.floatToRawIntBits(((Float) orf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (tqfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            pof pofVar7 = (pof) kgeVar.a;
                            pofVar7.j(i7 << 3);
                            if (k >= 0) {
                                pofVar7.j(k);
                            } else {
                                pofVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (tqfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) orf.g(obj, j)).booleanValue();
                            pof pofVar8 = (pof) kgeVar.a;
                            pofVar8.j(i7 << 3);
                            pofVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (tqfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((pof) kgeVar.a).h(i7, (String) object2);
                            } else {
                                ((pof) kgeVar.a).c(i7, (fof) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (tqfVar.i(i7, i4, obj)) {
                            kgeVar.f(i7, unsafe.getObject(obj, j), tqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).c(i7, (fof) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (tqfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            pof pofVar9 = (pof) kgeVar.a;
                            pofVar9.j(i7 << 3);
                            pofVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (tqfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            pof pofVar10 = (pof) kgeVar.a;
                            pofVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                pofVar10.j(k3);
                            } else {
                                pofVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (tqfVar.i(i7, i4, obj)) {
                            ((pof) kgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (tqfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            pof pofVar11 = (pof) kgeVar.a;
                            pofVar11.j(i7 << 3);
                            pofVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (tqfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((pof) kgeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (tqfVar.i(i7, i4, obj)) {
                            kgeVar.e(i7, unsafe.getObject(obj, j), tqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                tqfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                tqfVar.g.getClass();
                krf krfVar = ((dpf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (orf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final brf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        brf brfVar = (brf) objArr[i3];
        if (brfVar != null) {
            return brfVar;
        }
        brf a = yqf.c.a((Class) objArr[i3 + 1]);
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
            brf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    dpf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                dpf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        u5d.f(this.a[i2], obj2);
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
            brf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    dpf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                orf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                dpf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        u5d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        orf.h(obj, j, orf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(dpf dpfVar, dpf dpfVar2, int i2) {
        if (u(i2, dpfVar) == u(i2, dpfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqf.u(int, java.lang.Object):boolean");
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
    public final dpf zzc() {
        return (dpf) ((dpf) this.c).h(4, null);
    }
}
