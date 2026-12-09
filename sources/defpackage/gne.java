package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class gne implements woe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final o5e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final wjd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public gne(int[] iArr, Object[] objArr, int i, int i2, o5e o5eVar, int[] iArr2, int i3, int i4, wjd wjdVar, fqd fqdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = wjdVar;
        this.e = o5eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof yfe) {
            return ((yfe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ite.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ite.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder l = kwb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, mr6 mr6Var) {
        o(obj, bArr, i, i2, 0, mr6Var);
    }

    @Override
    public final void b(Object obj, ehd ehdVar) {
        int i;
        int i2;
        gne gneVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = gneVar.a;
            if (i4 < iArr.length) {
                int s = gneVar.s(i4);
                int r = r(s);
                int i7 = iArr[i4];
                Unsafe unsafe = k;
                if (r <= 17) {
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
                    i = 1 << (i8 >>> 20);
                } else {
                    i = 0;
                }
                long j2 = s & i3;
                switch (r) {
                    case 0:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).h(i7, Double.doubleToRawLongBits(ite.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).f(i7, Float.floatToRawIntBits(ite.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            byte x = ite.c.x(obj, j2);
                            y9e y9eVar = (y9e) ehdVar.b;
                            y9eVar.o(i7 << 3);
                            int i10 = y9eVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    y9eVar.b[i10] = x;
                                    y9eVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new wm2(i10, y9eVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((y9e) ehdVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((y9e) ehdVar.b).e(i7, (v8e) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ehdVar.h(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).e(i7, (v8e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ((y9e) ehdVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((y9e) ehdVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((y9e) ehdVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (gneVar.l(obj, i4, i6, i5, i)) {
                            ehdVar.e(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        kpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 19:
                        kpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 20:
                        kpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 21:
                        kpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 22:
                        kpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 23:
                        kpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 24:
                        kpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 25:
                        kpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        wjd wjdVar = kpe.a;
                        if (list != null && !list.isEmpty()) {
                            y9e y9eVar2 = (y9e) ehdVar.b;
                            if (list instanceof cje) {
                                cje cjeVar = (cje) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = cjeVar.zza();
                                    if (zza instanceof String) {
                                        y9eVar2.l(i13, (String) zza);
                                    } else {
                                        y9eVar2.e(i13, (v8e) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    y9eVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        woe v = gneVar.v(i4);
                        wjd wjdVar2 = kpe.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                ehdVar.h(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        wjd wjdVar3 = kpe.a;
                        if (list3 != null && !list3.isEmpty()) {
                            ehdVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((y9e) ehdVar.b).e(i18, (v8e) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        kpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 30:
                        kpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 31:
                        kpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 32:
                        kpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 33:
                        kpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 34:
                        kpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, false);
                        break;
                    case 35:
                        kpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 36:
                        kpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 37:
                        kpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 38:
                        kpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 39:
                        kpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 40:
                        kpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 41:
                        kpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 42:
                        kpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 43:
                        kpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 44:
                        kpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 45:
                        kpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 46:
                        kpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 47:
                        kpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 48:
                        kpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), ehdVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        woe v2 = gneVar.v(i4);
                        wjd wjdVar4 = kpe.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                ehdVar.e(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            gneVar.w(i4).getClass();
                            ffc.d();
                            return;
                        }
                        break;
                    case 51:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).h(i7, Double.doubleToRawLongBits(((Double) ite.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).f(i7, Float.floatToRawIntBits(((Float) ite.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (gneVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) ite.g(obj, j2)).booleanValue();
                            y9e y9eVar3 = (y9e) ehdVar.b;
                            y9eVar3.o(i7 << 3);
                            int i22 = y9eVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                y9eVar3.b[i22] = booleanValue;
                                y9eVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new wm2(i22, y9eVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (gneVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((y9e) ehdVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((y9e) ehdVar.b).e(i7, (v8e) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (gneVar.n(i7, i4, obj)) {
                            ehdVar.h(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).e(i7, (v8e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (gneVar.n(i7, i4, obj)) {
                            ((y9e) ehdVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (gneVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((y9e) ehdVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (gneVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((y9e) ehdVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (gneVar.n(i7, i4, obj)) {
                            ehdVar.e(i7, unsafe.getObject(obj, j2), gneVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                gneVar = this;
            } else {
                ((yfe) obj).zzc.d(ehdVar);
                return;
            }
        }
    }

    @Override
    public final boolean c(yfe yfeVar, yfe yfeVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar = ite.c;
                            if (Double.doubleToLongBits(sicVar.k(yfeVar, j2)) != Double.doubleToLongBits(sicVar.k(yfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar2 = ite.c;
                            if (Float.floatToIntBits(sicVar2.p(yfeVar, j2)) != Float.floatToIntBits(sicVar2.p(yfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(yfeVar, yfeVar2, i)) {
                            break;
                        } else {
                            sic sicVar3 = ite.c;
                            if (sicVar3.x(yfeVar, j2) != sicVar3.x(yfeVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(yfeVar, yfeVar2, i) && ite.e(yfeVar, j2) == ite.e(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(yfeVar, yfeVar2, i) && ite.f(yfeVar, j2) == ite.f(yfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(yfeVar, yfeVar2, i) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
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
                        e = kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2));
                        break;
                    case 50:
                        e = kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2));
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
                        long j3 = iArr[i + 2] & 1048575;
                        if (ite.e(yfeVar, j3) == ite.e(yfeVar2, j3) && kpe.e(ite.g(yfeVar, j2), ite.g(yfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (yfeVar.zzc.equals(yfeVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.yfe r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gne.d(yfe):int");
    }

    @Override
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r != 9 && r != 17) {
                    if (r != 27) {
                        if (r != 60 && r != 68) {
                            if (r != 49) {
                                if (r == 50 && !((mle) ite.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    ffc.d();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(ite.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ite.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        woe v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.e(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ite.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f(defpackage.yfe r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gne.f(yfe):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            woe v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    yfe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                yfe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        c9d.f(this.a[i], obj2);
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!n(i2, i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            woe v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    yfe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                ite.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                yfe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        c9d.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        ite.h(obj, j2, ite.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(yfe yfeVar, yfe yfeVar2, int i) {
        if (k(i, yfeVar) == k(i, yfeVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gne.k(int, java.lang.Object):boolean");
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return k(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean n(int i, int i2, Object obj) {
        if (ite.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.mr6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gne.o(java.lang.Object, byte[], int, int, int, mr6):int");
    }

    public final int q(int i, int i2) {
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

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final u4e u(int i) {
        return (u4e) this.b[((i / 3) << 1) + 1];
    }

    public final woe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        woe woeVar = (woe) objArr[i2];
        if (woeVar != null) {
            return woeVar;
        }
        woe a = eoe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        woe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        yfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        woe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        yfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final yfe zze() {
        return (yfe) ((yfe) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof yfe) {
                yfe yfeVar = (yfe) obj;
                yfeVar.l();
                yfeVar.zza = 0;
                yfeVar.j();
            }
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = 1048575 & s;
                    int r = r(s);
                    long j2 = i2;
                    Unsafe unsafe = k;
                    if (r != 9) {
                        if (r != 60 && r != 68) {
                            switch (r) {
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
                                    y5e y5eVar = (y5e) ((wge) ite.g(obj, j2));
                                    if (!y5eVar.a) {
                                        break;
                                    } else {
                                        y5eVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((mle) object).a = false;
                                        unsafe.putObject(obj, j2, object);
                                        break;
                                    }
                            }
                        } else if (n(iArr[i], i, obj)) {
                            v(i).zzf(unsafe.getObject(obj, j2));
                        }
                        i += 3;
                    }
                    if (k(i, obj)) {
                        v(i).zzf(unsafe.getObject(obj, j2));
                    }
                    i += 3;
                } else {
                    this.i.getClass();
                    dse dseVar = ((yfe) obj).zzc;
                    if (dseVar.e) {
                        dseVar.e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (m(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = s & 1048575;
                    int r = r(s);
                    int i3 = iArr[i];
                    long j2 = i2;
                    switch (r) {
                        case 0:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                sic sicVar = ite.c;
                                sicVar.v(obj3, j2, sicVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                sic sicVar2 = ite.c;
                                sicVar2.w(obj3, j2, sicVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                sic sicVar3 = ite.c;
                                sicVar3.s(obj3, j2, sicVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.i(obj3, j2, ite.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            g(i, obj3, obj2);
                            continue;
                            i += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.i(obj3, j2, ite.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ite.h(obj3, j2, ite.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                ite.c.a.putLong(obj3, j2, ite.f(obj2, j2));
                                i(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            g(i, obj, obj2);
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
                            wge wgeVar = (wge) ite.g(obj, j2);
                            wge wgeVar2 = (wge) ite.g(obj2, j2);
                            int size = wgeVar.size();
                            int size2 = wgeVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((y5e) wgeVar).a) {
                                    wgeVar = wgeVar.zzd(size2 + size);
                                }
                                wgeVar.addAll(wgeVar2);
                            }
                            if (size > 0) {
                                wgeVar2 = wgeVar;
                            }
                            ite.i(obj, j2, wgeVar2);
                            break;
                        case 50:
                            wjd wjdVar = kpe.a;
                            ite.i(obj, j2, fqd.a(ite.g(obj, j2), ite.g(obj2, j2)));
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
                            if (n(i3, i, obj2)) {
                                ite.i(obj, j2, ite.g(obj2, j2));
                                ite.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 60:
                            h(i, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (n(i3, i, obj2)) {
                                ite.i(obj, j2, ite.g(obj2, j2));
                                ite.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 68:
                            h(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    kpe.o(obj, obj2);
                    return;
                }
            }
        } else {
            jh6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
