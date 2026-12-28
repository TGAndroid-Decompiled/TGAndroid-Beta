package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class nbh implements cdh {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final vtg e;
    public final int[] f;
    public final int g;
    public final int h;
    public final mhf i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public nbh(int[] iArr, Object[] objArr, int i, int i2, vtg vtgVar, int[] iArr2, int i3, int i4, mhf mhfVar, w9f w9fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = mhfVar;
        this.e = vtgVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof g4h) {
            return ((g4h) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ohh.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ohh.g(obj, j2)).longValue();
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
            StringBuilder n = emb.n("Field ", str, " for ", name, " not found. Known fields are ");
            n.append(arrays);
            throw new RuntimeException(n.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, vrf vrfVar) {
        int i;
        int i2;
        nbh nbhVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = nbhVar.a;
            if (i4 < iArr.length) {
                int s = nbhVar.s(i4);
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
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).h(i7, Double.doubleToRawLongBits(ohh.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).f(i7, Float.floatToRawIntBits(ohh.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            byte x = ohh.c.x(obj, j2);
                            gyg gygVar = (gyg) vrfVar.b;
                            gygVar.o(i7 << 3);
                            int i10 = gygVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    gygVar.b[i10] = x;
                                    gygVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new qm2(i10, gygVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((gyg) vrfVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((gyg) vrfVar.b).e(i7, (dxg) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            vrfVar.i(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).e(i7, (dxg) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            ((gyg) vrfVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((gyg) vrfVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((gyg) vrfVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (nbhVar.l(obj, i4, i6, i5, i)) {
                            vrfVar.g(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        qdh.q(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 19:
                        qdh.u(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 20:
                        qdh.w(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 21:
                        qdh.d(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 22:
                        qdh.v(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 23:
                        qdh.t(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 24:
                        qdh.s(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 25:
                        qdh.p(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        mhf mhfVar = qdh.a;
                        if (list != null && !list.isEmpty()) {
                            gyg gygVar2 = (gyg) vrfVar.b;
                            if (list instanceof k7h) {
                                k7h k7hVar = (k7h) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = k7hVar.zza();
                                    if (zza instanceof String) {
                                        gygVar2.l(i13, (String) zza);
                                    } else {
                                        gygVar2.e(i13, (dxg) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    gygVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        cdh v = nbhVar.v(i4);
                        mhf mhfVar2 = qdh.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                vrfVar.i(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        mhf mhfVar3 = qdh.a;
                        if (list3 != null && !list3.isEmpty()) {
                            vrfVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((gyg) vrfVar.b).e(i18, (dxg) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        qdh.c(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 30:
                        qdh.r(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 31:
                        qdh.x(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 32:
                        qdh.y(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 33:
                        qdh.a(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 34:
                        qdh.b(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, false);
                        break;
                    case 35:
                        qdh.q(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 36:
                        qdh.u(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 37:
                        qdh.w(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 38:
                        qdh.d(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 39:
                        qdh.v(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 40:
                        qdh.t(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 41:
                        qdh.s(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 42:
                        qdh.p(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 43:
                        qdh.c(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 44:
                        qdh.r(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 45:
                        qdh.x(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 46:
                        qdh.y(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 47:
                        qdh.a(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 48:
                        qdh.b(iArr[i4], (List) unsafe.getObject(obj, j2), vrfVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        cdh v2 = nbhVar.v(i4);
                        mhf mhfVar4 = qdh.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                vrfVar.g(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            nbhVar.w(i4).getClass();
                            wte.g();
                            return;
                        }
                        break;
                    case 51:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).h(i7, Double.doubleToRawLongBits(((Double) ohh.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).f(i7, Float.floatToRawIntBits(((Float) ohh.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (nbhVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) ohh.g(obj, j2)).booleanValue();
                            gyg gygVar3 = (gyg) vrfVar.b;
                            gygVar3.o(i7 << 3);
                            int i22 = gygVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                gygVar3.b[i22] = booleanValue;
                                gygVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new qm2(i22, gygVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (nbhVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((gyg) vrfVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((gyg) vrfVar.b).e(i7, (dxg) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (nbhVar.n(i7, i4, obj)) {
                            vrfVar.i(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).e(i7, (dxg) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (nbhVar.n(i7, i4, obj)) {
                            ((gyg) vrfVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (nbhVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((gyg) vrfVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (nbhVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((gyg) vrfVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (nbhVar.n(i7, i4, obj)) {
                            vrfVar.g(i7, unsafe.getObject(obj, j2), nbhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                nbhVar = this;
            } else {
                ((g4h) obj).zzc.d(vrfVar);
                return;
            }
        }
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, js6 js6Var) {
        o(obj, bArr, i, i2, 0, js6Var);
    }

    @Override
    public final boolean c(g4h g4hVar, g4h g4hVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar = ohh.c;
                            if (Double.doubleToLongBits(i5fVar.k(g4hVar, j2)) != Double.doubleToLongBits(i5fVar.k(g4hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar2 = ohh.c;
                            if (Float.floatToIntBits(i5fVar2.p(g4hVar, j2)) != Float.floatToIntBits(i5fVar2.p(g4hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(g4hVar, g4hVar2, i)) {
                            break;
                        } else {
                            i5f i5fVar3 = ohh.c;
                            if (i5fVar3.x(g4hVar, j2) != i5fVar3.x(g4hVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(g4hVar, g4hVar2, i) && ohh.e(g4hVar, j2) == ohh.e(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(g4hVar, g4hVar2, i) && ohh.f(g4hVar, j2) == ohh.f(g4hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(g4hVar, g4hVar2, i) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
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
                        e = qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2));
                        break;
                    case 50:
                        e = qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2));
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
                        if (ohh.e(g4hVar, j3) == ohh.e(g4hVar2, j3) && qdh.e(ohh.g(g4hVar, j2), ohh.g(g4hVar2, j2))) {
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
            } else if (g4hVar.zzc.equals(g4hVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.g4h r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbh.d(g4h):int");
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
                                if (r == 50 && !((t9h) ohh.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    wte.g();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(ohh.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ohh.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        cdh v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ohh.g(obj, s & 1048575))) {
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
    public final int f(defpackage.g4h r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbh.f(g4h):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            cdh v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    g4h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                g4h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i1g.e(this.a[i], obj2);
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
            cdh v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    g4h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                ohh.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                g4h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i1g.e(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        ohh.h(obj, j2, ohh.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(g4h g4hVar, g4h g4hVar2, int i) {
        if (k(i, g4hVar) == k(i, g4hVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbh.k(int, java.lang.Object):boolean");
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
        if (ohh.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.js6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nbh.o(java.lang.Object, byte[], int, int, int, js6):int");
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

    public final btg u(int i) {
        return (btg) this.b[((i / 3) << 1) + 1];
    }

    public final cdh v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        cdh cdhVar = (cdh) objArr[i2];
        if (cdhVar != null) {
            return cdhVar;
        }
        cdh a = kch.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        cdh v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        g4h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        cdh v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        g4h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final g4h zze() {
        return (g4h) ((g4h) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof g4h) {
                g4h g4hVar = (g4h) obj;
                g4hVar.l();
                g4hVar.zza = 0;
                g4hVar.j();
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
                                    fug fugVar = (fug) ((e5h) ohh.g(obj, j2));
                                    if (!fugVar.a) {
                                        break;
                                    } else {
                                        fugVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((t9h) object).a = false;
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
                    jgh jghVar = ((g4h) obj).zzc;
                    if (jghVar.e) {
                        jghVar.e = false;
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
                                i5f i5fVar = ohh.c;
                                i5fVar.v(obj3, j2, i5fVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                i5f i5fVar2 = ohh.c;
                                i5fVar2.w(obj3, j2, i5fVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                i5f i5fVar3 = ohh.c;
                                i5fVar3.s(obj3, j2, i5fVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.i(obj3, j2, ohh.g(obj2, j2));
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
                                ohh.i(obj3, j2, ohh.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ohh.h(obj3, j2, ohh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                ohh.c.a.putLong(obj3, j2, ohh.f(obj2, j2));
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
                            e5h e5hVar = (e5h) ohh.g(obj, j2);
                            e5h e5hVar2 = (e5h) ohh.g(obj2, j2);
                            int size = e5hVar.size();
                            int size2 = e5hVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((fug) e5hVar).a) {
                                    e5hVar = e5hVar.zzd(size2 + size);
                                }
                                e5hVar.addAll(e5hVar2);
                            }
                            if (size > 0) {
                                e5hVar2 = e5hVar;
                            }
                            ohh.i(obj, j2, e5hVar2);
                            break;
                        case 50:
                            mhf mhfVar = qdh.a;
                            ohh.i(obj, j2, w9f.a(ohh.g(obj, j2), ohh.g(obj2, j2)));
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
                                ohh.i(obj, j2, ohh.g(obj2, j2));
                                ohh.h(obj, iArr[i + 2] & 1048575, i3);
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
                                ohh.i(obj, j2, ohh.g(obj2, j2));
                                ohh.h(obj, iArr[i + 2] & 1048575, i3);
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
                    qdh.o(obj, obj2);
                    return;
                }
            }
        } else {
            ji6.l("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
