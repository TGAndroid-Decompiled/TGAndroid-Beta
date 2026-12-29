package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class fmi implements nmi {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final dji c;
    public final int[] d;
    public final int e;
    public final sli f;
    public final xmi g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public fmi(int[] iArr, Object[] objArr, dji djiVar, int[] iArr2, int i2, sli sliVar, xmi xmiVar, iki ikiVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = sliVar;
        this.g = xmiVar;
        this.c = djiVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof pki) {
            return ((pki) obj).g();
        }
        return true;
    }

    public static defpackage.fmi j(defpackage.mmi r30, defpackage.sli r31, defpackage.xmi r32, defpackage.iki r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmi.j(mmi, sli, xmi, iki):fmi");
    }

    public static int k(long j, Object obj) {
        return ((Integer) ani.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) ani.g(obj, j)).longValue();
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
            StringBuilder n = mob.n("Field ", str, " for ", name, " not found. Known fields are ");
            n.append(arrays);
            throw new RuntimeException(n.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmi.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(pki pkiVar, pki pkiVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(pkiVar, pkiVar2, i2)) {
                            break;
                        } else {
                            z8f z8fVar = ani.c;
                            if (Double.doubleToLongBits(z8fVar.k(pkiVar, j)) != Double.doubleToLongBits(z8fVar.k(pkiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(pkiVar, pkiVar2, i2)) {
                            break;
                        } else {
                            z8f z8fVar2 = ani.c;
                            if (Float.floatToIntBits(z8fVar2.p(pkiVar, j)) != Float.floatToIntBits(z8fVar2.p(pkiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(pkiVar, pkiVar2, i2) && ani.f(pkiVar, j) == ani.f(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(pkiVar, pkiVar2, i2) && ani.f(pkiVar, j) == ani.f(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(pkiVar, pkiVar2, i2) && ani.f(pkiVar, j) == ani.f(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(pkiVar, pkiVar2, i2)) {
                            break;
                        } else {
                            z8f z8fVar3 = ani.c;
                            if (z8fVar3.x(pkiVar, j) != z8fVar3.x(pkiVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(pkiVar, pkiVar2, i2) && omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(pkiVar, pkiVar2, i2) && omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(pkiVar, pkiVar2, i2) && omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(pkiVar, pkiVar2, i2) && ani.f(pkiVar, j) == ani.f(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(pkiVar, pkiVar2, i2) && ani.e(pkiVar, j) == ani.e(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(pkiVar, pkiVar2, i2) && ani.f(pkiVar, j) == ani.f(pkiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(pkiVar, pkiVar2, i2) && omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j))) {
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
                        e = omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j));
                        break;
                    case 50:
                        e = omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j));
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
                        if (ani.e(pkiVar, j2) == ani.e(pkiVar2, j2) && omi.e(ani.g(pkiVar, j), ani.g(pkiVar2, j))) {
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
                if (pkiVar.zzc.equals(pkiVar2.zzc)) {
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
                                z8f z8fVar = ani.c;
                                z8fVar.v(obj3, j, z8fVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                z8f z8fVar2 = ani.c;
                                z8fVar2.w(obj3, j, z8fVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.c.a.putLong(obj3, j, ani.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.c.a.putLong(obj3, j, ani.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.c.a.putLong(obj3, j, ani.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                z8f z8fVar3 = ani.c;
                                z8fVar3.s(obj3, j, z8fVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.i(obj3, j, ani.g(obj2, j));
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
                                ani.i(obj3, j, ani.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.c.a.putLong(obj3, j, ani.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                ani.h(obj3, j, ani.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                ani.c.a.putLong(obj3, j, ani.f(obj2, j));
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
                            Class cls = omi.a;
                            Object g = ani.g(obj, j);
                            Object g2 = ani.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                cze.e();
                                return;
                            }
                            cze.e();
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
                                ani.i(obj, j, ani.g(obj2, j));
                                ani.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                ani.i(obj, j, ani.g(obj2, j));
                                ani.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    omi.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            ej6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final void d(Object obj, ovf ovfVar) {
        int i2;
        fmi fmiVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = fmiVar.a;
            if (i4 < iArr.length) {
                int m = fmiVar.m(i4);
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
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).f(i7, Double.doubleToRawLongBits(ani.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).d(i7, Float.floatToRawIntBits(ani.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            bki bkiVar = (bki) ovfVar.b;
                            bkiVar.j(i7 << 3);
                            if (i10 >= 0) {
                                bkiVar.j(i10);
                                break;
                            } else {
                                bkiVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = ani.c.x(obj, j);
                            bki bkiVar2 = (bki) ovfVar.b;
                            bkiVar2.j(i7 << 3);
                            bkiVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((bki) ovfVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((bki) ovfVar.b).c(i7, (rji) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ovfVar.i(i7, unsafe.getObject(obj, j), fmiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).c(i7, (rji) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            bki bkiVar3 = (bki) ovfVar.b;
                            bkiVar3.j(i7 << 3);
                            bkiVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            bki bkiVar4 = (bki) ovfVar.b;
                            bkiVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                bkiVar4.j(i12);
                                break;
                            } else {
                                bkiVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ((bki) ovfVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            bki bkiVar5 = (bki) ovfVar.b;
                            bkiVar5.j(i7 << 3);
                            bkiVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((bki) ovfVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (fmiVar.v(obj, i4, i6, i5, i2)) {
                            ovfVar.g(i7, unsafe.getObject(obj, j), fmiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        omi.q(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        omi.u(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        omi.w(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        omi.d(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        omi.v(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        omi.t(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        omi.s(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        omi.p(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = omi.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            bki bkiVar6 = (bki) ovfVar.b;
                            if (list instanceof mli) {
                                mli mliVar = (mli) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = mliVar.b(i16);
                                    if (b instanceof String) {
                                        bkiVar6.h(i15, (String) b);
                                    } else {
                                        bkiVar6.c(i15, (rji) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    bkiVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        nmi o = fmiVar.o(i4);
                        Class cls2 = omi.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                ovfVar.i(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = omi.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            ovfVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((bki) ovfVar.b).c(i20, (rji) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        omi.c(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        omi.r(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        omi.x(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        omi.y(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        omi.a(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        omi.b(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        omi.q(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        omi.u(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        omi.w(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        omi.d(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        omi.v(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        omi.t(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        omi.s(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        omi.p(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        omi.c(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        omi.r(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        omi.x(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        omi.y(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        omi.a(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        omi.b(iArr[i4], (List) unsafe.getObject(obj, j), ovfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        nmi o2 = fmiVar.o(i4);
                        Class cls4 = omi.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                ovfVar.g(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            fmiVar.b[(i4 / 3) << 1].getClass();
                            cze.e();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).f(i7, Double.doubleToRawLongBits(((Double) ani.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).d(i7, Float.floatToRawIntBits(((Float) ani.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (fmiVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            bki bkiVar7 = (bki) ovfVar.b;
                            bkiVar7.j(i7 << 3);
                            if (k >= 0) {
                                bkiVar7.j(k);
                            } else {
                                bkiVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (fmiVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) ani.g(obj, j)).booleanValue();
                            bki bkiVar8 = (bki) ovfVar.b;
                            bkiVar8.j(i7 << 3);
                            bkiVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (fmiVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((bki) ovfVar.b).h(i7, (String) object2);
                            } else {
                                ((bki) ovfVar.b).c(i7, (rji) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (fmiVar.i(i7, i4, obj)) {
                            ovfVar.i(i7, unsafe.getObject(obj, j), fmiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).c(i7, (rji) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (fmiVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            bki bkiVar9 = (bki) ovfVar.b;
                            bkiVar9.j(i7 << 3);
                            bkiVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (fmiVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            bki bkiVar10 = (bki) ovfVar.b;
                            bkiVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                bkiVar10.j(k3);
                            } else {
                                bkiVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (fmiVar.i(i7, i4, obj)) {
                            ((bki) ovfVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (fmiVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            bki bkiVar11 = (bki) ovfVar.b;
                            bkiVar11.j(i7 << 3);
                            bkiVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (fmiVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((bki) ovfVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (fmiVar.i(i7, i4, obj)) {
                            ovfVar.g(i7, unsafe.getObject(obj, j), fmiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                fmiVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                fmiVar.g.getClass();
                wmi wmiVar = ((pki) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.pki r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmi.e(pki):int");
    }

    @Override
    public final int f(defpackage.pki r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmi.f(pki):int");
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
                                    ani.g(obj, m & 1048575).getClass();
                                    cze.e();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(ani.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) ani.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        nmi o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(ani.g(obj, m & 1048575))) {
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
        if (ani.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final nmi o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        nmi nmiVar = (nmi) objArr[i3];
        if (nmiVar != null) {
            return nmiVar;
        }
        nmi a = kmi.c.a((Class) objArr[i3 + 1]);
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
            nmi o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    pki zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                pki zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        i3g.f(this.a[i2], obj2);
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
            nmi o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    pki zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                ani.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                pki zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        i3g.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        ani.h(obj, j, ani.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(pki pkiVar, pki pkiVar2, int i2) {
        if (u(i2, pkiVar) == u(i2, pkiVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fmi.u(int, java.lang.Object):boolean");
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
    public final pki zzc() {
        return (pki) ((pki) this.c).h(4, null);
    }
}
