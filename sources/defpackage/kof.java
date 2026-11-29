package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class kof implements sof {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final ilf c;
    public final int[] d;
    public final int e;
    public final xnf f;
    public final cpf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public kof(int[] iArr, Object[] objArr, ilf ilfVar, int[] iArr2, int i2, xnf xnfVar, cpf cpfVar, nmf nmfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = xnfVar;
        this.g = cpfVar;
        this.c = ilfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof umf) {
            return ((umf) obj).g();
        }
        return true;
    }

    public static defpackage.kof j(defpackage.rof r30, defpackage.xnf r31, defpackage.cpf r32, defpackage.nmf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.j(rof, xnf, cpf, nmf):kof");
    }

    public static int k(long j, Object obj) {
        return ((Integer) fpf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) fpf.g(obj, j)).longValue();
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
            StringBuilder l = yqb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(umf umfVar, umf umfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(umfVar, umfVar2, i2)) {
                            break;
                        } else {
                            edc edcVar = fpf.c;
                            if (Double.doubleToLongBits(edcVar.k(umfVar, j)) != Double.doubleToLongBits(edcVar.k(umfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(umfVar, umfVar2, i2)) {
                            break;
                        } else {
                            edc edcVar2 = fpf.c;
                            if (Float.floatToIntBits(edcVar2.p(umfVar, j)) != Float.floatToIntBits(edcVar2.p(umfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(umfVar, umfVar2, i2) && fpf.f(umfVar, j) == fpf.f(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(umfVar, umfVar2, i2) && fpf.f(umfVar, j) == fpf.f(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(umfVar, umfVar2, i2) && fpf.f(umfVar, j) == fpf.f(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(umfVar, umfVar2, i2)) {
                            break;
                        } else {
                            edc edcVar3 = fpf.c;
                            if (edcVar3.x(umfVar, j) != edcVar3.x(umfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(umfVar, umfVar2, i2) && tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(umfVar, umfVar2, i2) && tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(umfVar, umfVar2, i2) && tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(umfVar, umfVar2, i2) && fpf.f(umfVar, j) == fpf.f(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(umfVar, umfVar2, i2) && fpf.e(umfVar, j) == fpf.e(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(umfVar, umfVar2, i2) && fpf.f(umfVar, j) == fpf.f(umfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(umfVar, umfVar2, i2) && tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j))) {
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
                        e = tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j));
                        break;
                    case 50:
                        e = tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j));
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
                        if (fpf.e(umfVar, j2) == fpf.e(umfVar2, j2) && tof.e(fpf.g(umfVar, j), fpf.g(umfVar2, j))) {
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
                if (umfVar.zzc.equals(umfVar2.zzc)) {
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
                                edc edcVar = fpf.c;
                                edcVar.v(obj3, j, edcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                edc edcVar2 = fpf.c;
                                edcVar2.w(obj3, j, edcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.c.a.putLong(obj3, j, fpf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.c.a.putLong(obj3, j, fpf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.c.a.putLong(obj3, j, fpf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                edc edcVar3 = fpf.c;
                                edcVar3.s(obj3, j, edcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.i(obj3, j, fpf.g(obj2, j));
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
                                fpf.i(obj3, j, fpf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.c.a.putLong(obj3, j, fpf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                fpf.h(obj3, j, fpf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                fpf.c.a.putLong(obj3, j, fpf.f(obj2, j));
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
                            Class cls = tof.a;
                            Object g = fpf.g(obj, j);
                            Object g2 = fpf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                xjc.d();
                                return;
                            }
                            xjc.d();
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
                                fpf.i(obj, j, fpf.g(obj2, j));
                                fpf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                fpf.i(obj, j, fpf.g(obj2, j));
                                fpf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    tof.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            no5.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.umf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.d(umf):int");
    }

    @Override
    public final void e(Object obj, zee zeeVar) {
        int i2;
        kof kofVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = kofVar.a;
            if (i4 < iArr.length) {
                int m = kofVar.m(i4);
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
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).f(i7, Double.doubleToRawLongBits(fpf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).d(i7, Float.floatToRawIntBits(fpf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            gmf gmfVar = (gmf) zeeVar.a;
                            gmfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                gmfVar.j(i10);
                                break;
                            } else {
                                gmfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = fpf.c.x(obj, j);
                            gmf gmfVar2 = (gmf) zeeVar.a;
                            gmfVar2.j(i7 << 3);
                            gmfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((gmf) zeeVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((gmf) zeeVar.a).c(i7, (wlf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            zeeVar.e(i7, unsafe.getObject(obj, j), kofVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).c(i7, (wlf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            gmf gmfVar3 = (gmf) zeeVar.a;
                            gmfVar3.j(i7 << 3);
                            gmfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            gmf gmfVar4 = (gmf) zeeVar.a;
                            gmfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                gmfVar4.j(i12);
                                break;
                            } else {
                                gmfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            ((gmf) zeeVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            gmf gmfVar5 = (gmf) zeeVar.a;
                            gmfVar5.j(i7 << 3);
                            gmfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((gmf) zeeVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (kofVar.v(obj, i4, i6, i5, i2)) {
                            zeeVar.d(i7, unsafe.getObject(obj, j), kofVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        tof.q(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        tof.u(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        tof.w(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        tof.d(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        tof.v(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        tof.t(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        tof.s(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        tof.p(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = tof.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            gmf gmfVar6 = (gmf) zeeVar.a;
                            if (list instanceof rnf) {
                                rnf rnfVar = (rnf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = rnfVar.b(i16);
                                    if (b instanceof String) {
                                        gmfVar6.h(i15, (String) b);
                                    } else {
                                        gmfVar6.c(i15, (wlf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    gmfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        sof o = kofVar.o(i4);
                        Class cls2 = tof.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                zeeVar.e(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = tof.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            zeeVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((gmf) zeeVar.a).c(i20, (wlf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        tof.c(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        tof.r(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        tof.x(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        tof.y(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        tof.a(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        tof.b(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        tof.q(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        tof.u(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        tof.w(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        tof.d(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        tof.v(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        tof.t(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        tof.s(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        tof.p(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        tof.c(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        tof.r(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        tof.x(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        tof.y(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        tof.a(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        tof.b(iArr[i4], (List) unsafe.getObject(obj, j), zeeVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        sof o2 = kofVar.o(i4);
                        Class cls4 = tof.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                zeeVar.d(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            kofVar.b[(i4 / 3) << 1].getClass();
                            xjc.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).f(i7, Double.doubleToRawLongBits(((Double) fpf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).d(i7, Float.floatToRawIntBits(((Float) fpf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (kofVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            gmf gmfVar7 = (gmf) zeeVar.a;
                            gmfVar7.j(i7 << 3);
                            if (k >= 0) {
                                gmfVar7.j(k);
                            } else {
                                gmfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (kofVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) fpf.g(obj, j)).booleanValue();
                            gmf gmfVar8 = (gmf) zeeVar.a;
                            gmfVar8.j(i7 << 3);
                            gmfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (kofVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((gmf) zeeVar.a).h(i7, (String) object2);
                            } else {
                                ((gmf) zeeVar.a).c(i7, (wlf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (kofVar.i(i7, i4, obj)) {
                            zeeVar.e(i7, unsafe.getObject(obj, j), kofVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).c(i7, (wlf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (kofVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            gmf gmfVar9 = (gmf) zeeVar.a;
                            gmfVar9.j(i7 << 3);
                            gmfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (kofVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            gmf gmfVar10 = (gmf) zeeVar.a;
                            gmfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                gmfVar10.j(k3);
                            } else {
                                gmfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (kofVar.i(i7, i4, obj)) {
                            ((gmf) zeeVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (kofVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            gmf gmfVar11 = (gmf) zeeVar.a;
                            gmfVar11.j(i7 << 3);
                            gmfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (kofVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((gmf) zeeVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (kofVar.i(i7, i4, obj)) {
                            zeeVar.d(i7, unsafe.getObject(obj, j), kofVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                kofVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                kofVar.g.getClass();
                bpf bpfVar = ((umf) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final int f(defpackage.umf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.f(umf):int");
    }

    @Override
    public final boolean g(Object obj) {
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
                                    fpf.g(obj, m & 1048575).getClass();
                                    xjc.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(fpf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) fpf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        sof o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.g(list.get(i14))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(fpf.g(obj, m & 1048575))) {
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

    public final boolean i(int i2, int i3, Object obj) {
        if (fpf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final sof o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        sof sofVar = (sof) objArr[i3];
        if (sofVar != null) {
            return sofVar;
        }
        sof a = pof.c.a((Class) objArr[i3 + 1]);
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
            sof o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    umf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                umf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        w3d.f(this.a[i2], obj2);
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
            sof o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    umf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                fpf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                umf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        w3d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        fpf.h(obj, j, fpf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(umf umfVar, umf umfVar2, int i2) {
        if (u(i2, umfVar) == u(i2, umfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.u(int, java.lang.Object):boolean");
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
    public final umf zzc() {
        return (umf) ((umf) this.c).h(4, null);
    }
}
