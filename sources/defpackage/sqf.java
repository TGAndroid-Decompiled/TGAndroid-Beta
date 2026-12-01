package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class sqf implements arf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final qnf c;
    public final int[] d;
    public final int e;
    public final fqf f;
    public final krf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public sqf(int[] iArr, Object[] objArr, qnf qnfVar, int[] iArr2, int i2, fqf fqfVar, krf krfVar, vof vofVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = fqfVar;
        this.g = krfVar;
        this.c = qnfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof cpf) {
            return ((cpf) obj).g();
        }
        return true;
    }

    public static defpackage.sqf j(defpackage.zqf r30, defpackage.fqf r31, defpackage.krf r32, defpackage.vof r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.j(zqf, fqf, krf, vof):sqf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) nrf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) nrf.g(obj, j)).longValue();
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
            StringBuilder m = nsb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(cpf cpfVar, cpf cpfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(cpfVar, cpfVar2, i2)) {
                            break;
                        } else {
                            ffc ffcVar = nrf.c;
                            if (Double.doubleToLongBits(ffcVar.k(cpfVar, j)) != Double.doubleToLongBits(ffcVar.k(cpfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(cpfVar, cpfVar2, i2)) {
                            break;
                        } else {
                            ffc ffcVar2 = nrf.c;
                            if (Float.floatToIntBits(ffcVar2.p(cpfVar, j)) != Float.floatToIntBits(ffcVar2.p(cpfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(cpfVar, cpfVar2, i2) && nrf.f(cpfVar, j) == nrf.f(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(cpfVar, cpfVar2, i2) && nrf.f(cpfVar, j) == nrf.f(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(cpfVar, cpfVar2, i2) && nrf.f(cpfVar, j) == nrf.f(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(cpfVar, cpfVar2, i2)) {
                            break;
                        } else {
                            ffc ffcVar3 = nrf.c;
                            if (ffcVar3.x(cpfVar, j) != ffcVar3.x(cpfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(cpfVar, cpfVar2, i2) && brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(cpfVar, cpfVar2, i2) && brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(cpfVar, cpfVar2, i2) && brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(cpfVar, cpfVar2, i2) && nrf.f(cpfVar, j) == nrf.f(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(cpfVar, cpfVar2, i2) && nrf.e(cpfVar, j) == nrf.e(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(cpfVar, cpfVar2, i2) && nrf.f(cpfVar, j) == nrf.f(cpfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(cpfVar, cpfVar2, i2) && brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j))) {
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
                        e = brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j));
                        break;
                    case 50:
                        e = brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j));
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
                        if (nrf.e(cpfVar, j2) == nrf.e(cpfVar2, j2) && brf.e(nrf.g(cpfVar, j), nrf.g(cpfVar2, j))) {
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
                if (cpfVar.zzc.equals(cpfVar2.zzc)) {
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
                                ffc ffcVar = nrf.c;
                                ffcVar.v(obj3, j, ffcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ffc ffcVar2 = nrf.c;
                                ffcVar2.w(obj3, j, ffcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.c.a.putLong(obj3, j, nrf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.c.a.putLong(obj3, j, nrf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.c.a.putLong(obj3, j, nrf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ffc ffcVar3 = nrf.c;
                                ffcVar3.s(obj3, j, ffcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.i(obj3, j, nrf.g(obj2, j));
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
                                nrf.i(obj3, j, nrf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.c.a.putLong(obj3, j, nrf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                nrf.h(obj3, j, nrf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                nrf.c.a.putLong(obj3, j, nrf.f(obj2, j));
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
                            Class cls = brf.a;
                            Object g = nrf.g(obj, j);
                            Object g2 = nrf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                kic.d();
                                return;
                            }
                            kic.d();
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
                                nrf.i(obj, j, nrf.g(obj2, j));
                                nrf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                nrf.i(obj, j, nrf.g(obj2, j));
                                nrf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    brf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            ue6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.cpf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.d(cpf):int");
    }

    @Override
    public final int e(defpackage.cpf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.e(cpf):int");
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
                                    nrf.g(obj, m & 1048575).getClass();
                                    kic.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(nrf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) nrf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        arf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(nrf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, jge jgeVar) {
        int i2;
        sqf sqfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = sqfVar.a;
            if (i4 < iArr.length) {
                int m = sqfVar.m(i4);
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
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).f(i7, Double.doubleToRawLongBits(nrf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).d(i7, Float.floatToRawIntBits(nrf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            oof oofVar = (oof) jgeVar.a;
                            oofVar.j(i7 << 3);
                            if (i10 >= 0) {
                                oofVar.j(i10);
                                break;
                            } else {
                                oofVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = nrf.c.x(obj, j);
                            oof oofVar2 = (oof) jgeVar.a;
                            oofVar2.j(i7 << 3);
                            oofVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((oof) jgeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((oof) jgeVar.a).c(i7, (eof) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            jgeVar.f(i7, unsafe.getObject(obj, j), sqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).c(i7, (eof) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            oof oofVar3 = (oof) jgeVar.a;
                            oofVar3.j(i7 << 3);
                            oofVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            oof oofVar4 = (oof) jgeVar.a;
                            oofVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                oofVar4.j(i12);
                                break;
                            } else {
                                oofVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            ((oof) jgeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            oof oofVar5 = (oof) jgeVar.a;
                            oofVar5.j(i7 << 3);
                            oofVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((oof) jgeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (sqfVar.v(obj, i4, i6, i5, i2)) {
                            jgeVar.e(i7, unsafe.getObject(obj, j), sqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        brf.q(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        brf.u(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        brf.w(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        brf.d(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        brf.v(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        brf.t(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        brf.s(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        brf.p(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = brf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            oof oofVar6 = (oof) jgeVar.a;
                            if (list instanceof zpf) {
                                zpf zpfVar = (zpf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = zpfVar.b(i16);
                                    if (b instanceof String) {
                                        oofVar6.h(i15, (String) b);
                                    } else {
                                        oofVar6.c(i15, (eof) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    oofVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        arf o = sqfVar.o(i4);
                        Class cls2 = brf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                jgeVar.f(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = brf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            jgeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((oof) jgeVar.a).c(i20, (eof) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        brf.c(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        brf.r(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        brf.x(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        brf.y(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        brf.a(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        brf.b(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        brf.q(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        brf.u(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        brf.w(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        brf.d(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        brf.v(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        brf.t(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        brf.s(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        brf.p(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        brf.c(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        brf.r(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        brf.x(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        brf.y(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        brf.a(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        brf.b(iArr[i4], (List) unsafe.getObject(obj, j), jgeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        arf o2 = sqfVar.o(i4);
                        Class cls4 = brf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                jgeVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            sqfVar.b[(i4 / 3) << 1].getClass();
                            kic.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).f(i7, Double.doubleToRawLongBits(((Double) nrf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).d(i7, Float.floatToRawIntBits(((Float) nrf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (sqfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            oof oofVar7 = (oof) jgeVar.a;
                            oofVar7.j(i7 << 3);
                            if (k >= 0) {
                                oofVar7.j(k);
                            } else {
                                oofVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (sqfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) nrf.g(obj, j)).booleanValue();
                            oof oofVar8 = (oof) jgeVar.a;
                            oofVar8.j(i7 << 3);
                            oofVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (sqfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((oof) jgeVar.a).h(i7, (String) object2);
                            } else {
                                ((oof) jgeVar.a).c(i7, (eof) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (sqfVar.i(i7, i4, obj)) {
                            jgeVar.f(i7, unsafe.getObject(obj, j), sqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).c(i7, (eof) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (sqfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            oof oofVar9 = (oof) jgeVar.a;
                            oofVar9.j(i7 << 3);
                            oofVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (sqfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            oof oofVar10 = (oof) jgeVar.a;
                            oofVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                oofVar10.j(k3);
                            } else {
                                oofVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (sqfVar.i(i7, i4, obj)) {
                            ((oof) jgeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (sqfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            oof oofVar11 = (oof) jgeVar.a;
                            oofVar11.j(i7 << 3);
                            oofVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (sqfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((oof) jgeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (sqfVar.i(i7, i4, obj)) {
                            jgeVar.e(i7, unsafe.getObject(obj, j), sqfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                sqfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                sqfVar.g.getClass();
                jrf jrfVar = ((cpf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (nrf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final arf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        arf arfVar = (arf) objArr[i3];
        if (arfVar != null) {
            return arfVar;
        }
        arf a = xqf.c.a((Class) objArr[i3 + 1]);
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
            arf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    cpf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                cpf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        s5d.f(this.a[i2], obj2);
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
            arf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    cpf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                nrf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                cpf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        s5d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        nrf.h(obj, j, nrf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(cpf cpfVar, cpf cpfVar2, int i2) {
        if (u(i2, cpfVar) == u(i2, cpfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqf.u(int, java.lang.Object):boolean");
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
    public final cpf zzc() {
        return (cpf) ((cpf) this.c).h(4, null);
    }
}
