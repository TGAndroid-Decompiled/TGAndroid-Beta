package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class vmh implements koh {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final e5h e;
    public final int[] f;
    public final int g;
    public final int h;
    public final ntf i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public vmh(int[] iArr, Object[] objArr, int i, int i2, e5h e5hVar, int[] iArr2, int i3, int i4, ntf ntfVar, ulf ulfVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = ntfVar;
        this.e = e5hVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ofh) {
            return ((ofh) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) wsh.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) wsh.g(obj, j2)).longValue();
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
            StringBuilder o = loa.o("Field ", str, " for ", name, " not found. Known fields are ");
            o.append(arrays);
            throw new RuntimeException(o.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, vp6 vp6Var) {
        o(obj, bArr, i, i2, 0, vp6Var);
    }

    @Override
    public final void b(Object obj, w6b w6bVar) {
        int i;
        int i2;
        vmh vmhVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = vmhVar.a;
            if (i4 < iArr.length) {
                int s = vmhVar.s(i4);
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
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).h(i7, Double.doubleToRawLongBits(wsh.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).f(i7, Float.floatToRawIntBits(wsh.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            byte x = wsh.c.x(obj, j2);
                            o9h o9hVar = (o9h) w6bVar.b;
                            o9hVar.o(i7 << 3);
                            int i10 = o9hVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    o9hVar.b[i10] = x;
                                    o9hVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new el2(i10, o9hVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((o9h) w6bVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((o9h) w6bVar.b).e(i7, (l8h) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            w6bVar.C(i7, unsafe.getObject(obj, j2), vmhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).e(i7, (l8h) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            ((o9h) w6bVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((o9h) w6bVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((o9h) w6bVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (vmhVar.l(obj, i4, i6, i5, i)) {
                            w6bVar.l(i7, unsafe.getObject(obj, j2), vmhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        yoh.q(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 19:
                        yoh.u(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 20:
                        yoh.w(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 21:
                        yoh.d(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 22:
                        yoh.v(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 23:
                        yoh.t(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 24:
                        yoh.s(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 25:
                        yoh.p(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        ntf ntfVar = yoh.a;
                        if (list != null && !list.isEmpty()) {
                            o9h o9hVar2 = (o9h) w6bVar.b;
                            if (list instanceof sih) {
                                sih sihVar = (sih) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = sihVar.zza();
                                    if (zza instanceof String) {
                                        o9hVar2.l(i13, (String) zza);
                                    } else {
                                        o9hVar2.e(i13, (l8h) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    o9hVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        koh v = vmhVar.v(i4);
                        ntf ntfVar2 = yoh.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                w6bVar.C(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        ntf ntfVar3 = yoh.a;
                        if (list3 != null && !list3.isEmpty()) {
                            w6bVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((o9h) w6bVar.b).e(i18, (l8h) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        yoh.c(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 30:
                        yoh.r(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 31:
                        yoh.x(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 32:
                        yoh.y(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 33:
                        yoh.a(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 34:
                        yoh.b(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, false);
                        break;
                    case 35:
                        yoh.q(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 36:
                        yoh.u(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 37:
                        yoh.w(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 38:
                        yoh.d(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 39:
                        yoh.v(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 40:
                        yoh.t(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 41:
                        yoh.s(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 42:
                        yoh.p(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 43:
                        yoh.c(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 44:
                        yoh.r(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 45:
                        yoh.x(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 46:
                        yoh.y(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 47:
                        yoh.a(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 48:
                        yoh.b(iArr[i4], (List) unsafe.getObject(obj, j2), w6bVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        koh v2 = vmhVar.v(i4);
                        ntf ntfVar4 = yoh.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                w6bVar.l(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            vmhVar.w(i4).getClass();
                            v8f.e();
                            return;
                        }
                        break;
                    case 51:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).h(i7, Double.doubleToRawLongBits(((Double) wsh.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).f(i7, Float.floatToRawIntBits(((Float) wsh.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (vmhVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) wsh.g(obj, j2)).booleanValue();
                            o9h o9hVar3 = (o9h) w6bVar.b;
                            o9hVar3.o(i7 << 3);
                            int i22 = o9hVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                o9hVar3.b[i22] = booleanValue;
                                o9hVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new el2(i22, o9hVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (vmhVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((o9h) w6bVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((o9h) w6bVar.b).e(i7, (l8h) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (vmhVar.n(i7, i4, obj)) {
                            w6bVar.C(i7, unsafe.getObject(obj, j2), vmhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).e(i7, (l8h) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (vmhVar.n(i7, i4, obj)) {
                            ((o9h) w6bVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (vmhVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((o9h) w6bVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (vmhVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((o9h) w6bVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (vmhVar.n(i7, i4, obj)) {
                            w6bVar.l(i7, unsafe.getObject(obj, j2), vmhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                vmhVar = this;
            } else {
                ((ofh) obj).zzc.d(w6bVar);
                return;
            }
        }
    }

    @Override
    public final boolean c(ofh ofhVar, ofh ofhVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(ofhVar, ofhVar2, i)) {
                            break;
                        } else {
                            dhf dhfVar = wsh.c;
                            if (Double.doubleToLongBits(dhfVar.k(ofhVar, j2)) != Double.doubleToLongBits(dhfVar.k(ofhVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(ofhVar, ofhVar2, i)) {
                            break;
                        } else {
                            dhf dhfVar2 = wsh.c;
                            if (Float.floatToIntBits(dhfVar2.p(ofhVar, j2)) != Float.floatToIntBits(dhfVar2.p(ofhVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(ofhVar, ofhVar2, i) && wsh.f(ofhVar, j2) == wsh.f(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(ofhVar, ofhVar2, i) && wsh.f(ofhVar, j2) == wsh.f(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(ofhVar, ofhVar2, i) && wsh.f(ofhVar, j2) == wsh.f(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(ofhVar, ofhVar2, i)) {
                            break;
                        } else {
                            dhf dhfVar3 = wsh.c;
                            if (dhfVar3.x(ofhVar, j2) != dhfVar3.x(ofhVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(ofhVar, ofhVar2, i) && yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(ofhVar, ofhVar2, i) && yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(ofhVar, ofhVar2, i) && yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(ofhVar, ofhVar2, i) && wsh.f(ofhVar, j2) == wsh.f(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(ofhVar, ofhVar2, i) && wsh.e(ofhVar, j2) == wsh.e(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(ofhVar, ofhVar2, i) && wsh.f(ofhVar, j2) == wsh.f(ofhVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(ofhVar, ofhVar2, i) && yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2))) {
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
                        e = yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2));
                        break;
                    case 50:
                        e = yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2));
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
                        if (wsh.e(ofhVar, j3) == wsh.e(ofhVar2, j3) && yoh.e(wsh.g(ofhVar, j2), wsh.g(ofhVar2, j2))) {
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
            } else if (ofhVar.zzc.equals(ofhVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.ofh r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vmh.d(ofh):int");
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
                                if (r == 50 && !((blh) wsh.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    v8f.e();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(wsh.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) wsh.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        koh v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(wsh.g(obj, s & 1048575))) {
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
    public final int f(defpackage.ofh r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vmh.f(ofh):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            koh v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    ofh zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                ofh zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        scg.e(this.a[i], obj2);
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
            koh v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    ofh zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                wsh.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                ofh zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        scg.e(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        wsh.h(obj, j2, wsh.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(ofh ofhVar, ofh ofhVar2, int i) {
        if (k(i, ofhVar) == k(i, ofhVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vmh.k(int, java.lang.Object):boolean");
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
        if (wsh.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.vp6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vmh.o(java.lang.Object, byte[], int, int, int, vp6):int");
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

    public final k4h u(int i) {
        return (k4h) this.b[((i / 3) << 1) + 1];
    }

    public final koh v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        koh kohVar = (koh) objArr[i2];
        if (kohVar != null) {
            return kohVar;
        }
        koh a = tnh.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        koh v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        ofh zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        koh v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        ofh zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final ofh zze() {
        return (ofh) ((ofh) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof ofh) {
                ofh ofhVar = (ofh) obj;
                ofhVar.l();
                ofhVar.zza = 0;
                ofhVar.j();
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
                                    o5h o5hVar = (o5h) ((mgh) wsh.g(obj, j2));
                                    if (!o5hVar.a) {
                                        break;
                                    } else {
                                        o5hVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((blh) object).a = false;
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
                    rrh rrhVar = ((ofh) obj).zzc;
                    if (rrhVar.e) {
                        rrhVar.e = false;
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
                                dhf dhfVar = wsh.c;
                                dhfVar.v(obj3, j2, dhfVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                dhf dhfVar2 = wsh.c;
                                dhfVar2.w(obj3, j2, dhfVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.c.a.putLong(obj3, j2, wsh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.c.a.putLong(obj3, j2, wsh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.c.a.putLong(obj3, j2, wsh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                dhf dhfVar3 = wsh.c;
                                dhfVar3.s(obj3, j2, dhfVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.i(obj3, j2, wsh.g(obj2, j2));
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
                                wsh.i(obj3, j2, wsh.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.c.a.putLong(obj3, j2, wsh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                wsh.h(obj3, j2, wsh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                wsh.c.a.putLong(obj3, j2, wsh.f(obj2, j2));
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
                            mgh mghVar = (mgh) wsh.g(obj, j2);
                            mgh mghVar2 = (mgh) wsh.g(obj2, j2);
                            int size = mghVar.size();
                            int size2 = mghVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((o5h) mghVar).a) {
                                    mghVar = mghVar.zzd(size2 + size);
                                }
                                mghVar.addAll(mghVar2);
                            }
                            if (size > 0) {
                                mghVar2 = mghVar;
                            }
                            wsh.i(obj, j2, mghVar2);
                            break;
                        case 50:
                            ntf ntfVar = yoh.a;
                            wsh.i(obj, j2, ulf.a(wsh.g(obj, j2), wsh.g(obj2, j2)));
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
                                wsh.i(obj, j2, wsh.g(obj2, j2));
                                wsh.h(obj, iArr[i + 2] & 1048575, i3);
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
                                wsh.i(obj, j2, wsh.g(obj2, j2));
                                wsh.h(obj, iArr[i + 2] & 1048575, i3);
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
                    yoh.o(obj, obj2);
                    return;
                }
            }
        } else {
            qf6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
