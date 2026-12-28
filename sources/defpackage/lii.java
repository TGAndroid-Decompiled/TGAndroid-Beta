package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class lii implements tii {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final jfi c;
    public final int[] d;
    public final int e;
    public final yhi f;
    public final dji g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public lii(int[] iArr, Object[] objArr, jfi jfiVar, int[] iArr2, int i2, yhi yhiVar, dji djiVar, ogi ogiVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = yhiVar;
        this.g = djiVar;
        this.c = jfiVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof vgi) {
            return ((vgi) obj).g();
        }
        return true;
    }

    public static defpackage.lii j(defpackage.sii r30, defpackage.yhi r31, defpackage.dji r32, defpackage.ogi r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lii.j(sii, yhi, dji, ogi):lii");
    }

    public static int k(long j, Object obj) {
        return ((Integer) gji.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) gji.g(obj, j)).longValue();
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
            StringBuilder n = emb.n("Field ", str, " for ", name, " not found. Known fields are ");
            n.append(arrays);
            throw new RuntimeException(n.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lii.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(vgi vgiVar, vgi vgiVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(vgiVar, vgiVar2, i2)) {
                            break;
                        } else {
                            i5f i5fVar = gji.c;
                            if (Double.doubleToLongBits(i5fVar.k(vgiVar, j)) != Double.doubleToLongBits(i5fVar.k(vgiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(vgiVar, vgiVar2, i2)) {
                            break;
                        } else {
                            i5f i5fVar2 = gji.c;
                            if (Float.floatToIntBits(i5fVar2.p(vgiVar, j)) != Float.floatToIntBits(i5fVar2.p(vgiVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(vgiVar, vgiVar2, i2) && gji.f(vgiVar, j) == gji.f(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(vgiVar, vgiVar2, i2) && gji.f(vgiVar, j) == gji.f(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(vgiVar, vgiVar2, i2) && gji.f(vgiVar, j) == gji.f(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(vgiVar, vgiVar2, i2)) {
                            break;
                        } else {
                            i5f i5fVar3 = gji.c;
                            if (i5fVar3.x(vgiVar, j) != i5fVar3.x(vgiVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(vgiVar, vgiVar2, i2) && uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(vgiVar, vgiVar2, i2) && uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(vgiVar, vgiVar2, i2) && uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(vgiVar, vgiVar2, i2) && gji.f(vgiVar, j) == gji.f(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(vgiVar, vgiVar2, i2) && gji.e(vgiVar, j) == gji.e(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(vgiVar, vgiVar2, i2) && gji.f(vgiVar, j) == gji.f(vgiVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(vgiVar, vgiVar2, i2) && uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j))) {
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
                        e = uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j));
                        break;
                    case 50:
                        e = uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j));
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
                        if (gji.e(vgiVar, j2) == gji.e(vgiVar2, j2) && uii.e(gji.g(vgiVar, j), gji.g(vgiVar2, j))) {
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
                if (vgiVar.zzc.equals(vgiVar2.zzc)) {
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
                                i5f i5fVar = gji.c;
                                i5fVar.v(obj3, j, i5fVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i5f i5fVar2 = gji.c;
                                i5fVar2.w(obj3, j, i5fVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.c.a.putLong(obj3, j, gji.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.c.a.putLong(obj3, j, gji.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.c.a.putLong(obj3, j, gji.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                i5f i5fVar3 = gji.c;
                                i5fVar3.s(obj3, j, i5fVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.i(obj3, j, gji.g(obj2, j));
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
                                gji.i(obj3, j, gji.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.c.a.putLong(obj3, j, gji.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                gji.h(obj3, j, gji.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                gji.c.a.putLong(obj3, j, gji.f(obj2, j));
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
                            Class cls = uii.a;
                            Object g = gji.g(obj, j);
                            Object g2 = gji.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                wte.g();
                                return;
                            }
                            wte.g();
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
                                gji.i(obj, j, gji.g(obj2, j));
                                gji.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                gji.i(obj, j, gji.g(obj2, j));
                                gji.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    uii.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            ji6.l("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final void d(Object obj, vrf vrfVar) {
        int i2;
        lii liiVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = liiVar.a;
            if (i4 < iArr.length) {
                int m = liiVar.m(i4);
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
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).f(i7, Double.doubleToRawLongBits(gji.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).d(i7, Float.floatToRawIntBits(gji.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            hgi hgiVar = (hgi) vrfVar.b;
                            hgiVar.j(i7 << 3);
                            if (i10 >= 0) {
                                hgiVar.j(i10);
                                break;
                            } else {
                                hgiVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = gji.c.x(obj, j);
                            hgi hgiVar2 = (hgi) vrfVar.b;
                            hgiVar2.j(i7 << 3);
                            hgiVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((hgi) vrfVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((hgi) vrfVar.b).c(i7, (xfi) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            vrfVar.h(i7, unsafe.getObject(obj, j), liiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).c(i7, (xfi) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            hgi hgiVar3 = (hgi) vrfVar.b;
                            hgiVar3.j(i7 << 3);
                            hgiVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            hgi hgiVar4 = (hgi) vrfVar.b;
                            hgiVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                hgiVar4.j(i12);
                                break;
                            } else {
                                hgiVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            ((hgi) vrfVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            hgi hgiVar5 = (hgi) vrfVar.b;
                            hgiVar5.j(i7 << 3);
                            hgiVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((hgi) vrfVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (liiVar.v(obj, i4, i6, i5, i2)) {
                            vrfVar.e(i7, unsafe.getObject(obj, j), liiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        uii.q(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        uii.u(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        uii.w(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        uii.d(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        uii.v(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        uii.t(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        uii.s(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        uii.p(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = uii.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            hgi hgiVar6 = (hgi) vrfVar.b;
                            if (list instanceof shi) {
                                shi shiVar = (shi) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = shiVar.b(i16);
                                    if (b instanceof String) {
                                        hgiVar6.h(i15, (String) b);
                                    } else {
                                        hgiVar6.c(i15, (xfi) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    hgiVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        tii o = liiVar.o(i4);
                        Class cls2 = uii.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                vrfVar.h(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = uii.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            vrfVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((hgi) vrfVar.b).c(i20, (xfi) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        uii.c(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        uii.r(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        uii.x(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        uii.y(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        uii.a(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        uii.b(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        uii.q(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        uii.u(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        uii.w(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        uii.d(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        uii.v(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        uii.t(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        uii.s(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        uii.p(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        uii.c(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        uii.r(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        uii.x(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        uii.y(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        uii.a(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        uii.b(iArr[i4], (List) unsafe.getObject(obj, j), vrfVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        tii o2 = liiVar.o(i4);
                        Class cls4 = uii.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                vrfVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            liiVar.b[(i4 / 3) << 1].getClass();
                            wte.g();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).f(i7, Double.doubleToRawLongBits(((Double) gji.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).d(i7, Float.floatToRawIntBits(((Float) gji.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (liiVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            hgi hgiVar7 = (hgi) vrfVar.b;
                            hgiVar7.j(i7 << 3);
                            if (k >= 0) {
                                hgiVar7.j(k);
                            } else {
                                hgiVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (liiVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) gji.g(obj, j)).booleanValue();
                            hgi hgiVar8 = (hgi) vrfVar.b;
                            hgiVar8.j(i7 << 3);
                            hgiVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (liiVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((hgi) vrfVar.b).h(i7, (String) object2);
                            } else {
                                ((hgi) vrfVar.b).c(i7, (xfi) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (liiVar.i(i7, i4, obj)) {
                            vrfVar.h(i7, unsafe.getObject(obj, j), liiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).c(i7, (xfi) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (liiVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            hgi hgiVar9 = (hgi) vrfVar.b;
                            hgiVar9.j(i7 << 3);
                            hgiVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (liiVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            hgi hgiVar10 = (hgi) vrfVar.b;
                            hgiVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                hgiVar10.j(k3);
                            } else {
                                hgiVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (liiVar.i(i7, i4, obj)) {
                            ((hgi) vrfVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (liiVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            hgi hgiVar11 = (hgi) vrfVar.b;
                            hgiVar11.j(i7 << 3);
                            hgiVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (liiVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((hgi) vrfVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (liiVar.i(i7, i4, obj)) {
                            vrfVar.e(i7, unsafe.getObject(obj, j), liiVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                liiVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                liiVar.g.getClass();
                cji cjiVar = ((vgi) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.vgi r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lii.e(vgi):int");
    }

    @Override
    public final int f(defpackage.vgi r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lii.f(vgi):int");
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
                                    gji.g(obj, m & 1048575).getClass();
                                    wte.g();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(gji.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) gji.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        tii o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(gji.g(obj, m & 1048575))) {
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
        if (gji.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final tii o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        tii tiiVar = (tii) objArr[i3];
        if (tiiVar != null) {
            return tiiVar;
        }
        tii a = qii.c.a((Class) objArr[i3 + 1]);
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
            tii o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    vgi zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                vgi zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        i1g.e(this.a[i2], obj2);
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
            tii o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    vgi zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                gji.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                vgi zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        i1g.e(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        gji.h(obj, j, gji.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(vgi vgiVar, vgi vgiVar2, int i2) {
        if (u(i2, vgiVar) == u(i2, vgiVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lii.u(int, java.lang.Object):boolean");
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
    public final vgi zzc() {
        return (vgi) ((vgi) this.c).h(4, null);
    }
}
