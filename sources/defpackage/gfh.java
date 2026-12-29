package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class gfh implements wgh {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final qxg e;
    public final int[] f;
    public final int g;
    public final int h;
    public final klf i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public gfh(int[] iArr, Object[] objArr, int i, int i2, qxg qxgVar, int[] iArr2, int i3, int i4, klf klfVar, rdf rdfVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = klfVar;
        this.e = qxgVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof a8h) {
            return ((a8h) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ilh.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ilh.g(obj, j2)).longValue();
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
            StringBuilder n = mob.n("Field ", str, " for ", name, " not found. Known fields are ");
            n.append(arrays);
            throw new RuntimeException(n.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, ovf ovfVar) {
        int i;
        int i2;
        gfh gfhVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = gfhVar.a;
            if (i4 < iArr.length) {
                int s = gfhVar.s(i4);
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
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).h(i7, Double.doubleToRawLongBits(ilh.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).f(i7, Float.floatToRawIntBits(ilh.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            byte x = ilh.c.x(obj, j2);
                            a2h a2hVar = (a2h) ovfVar.b;
                            a2hVar.o(i7 << 3);
                            int i10 = a2hVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    a2hVar.b[i10] = x;
                                    a2hVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new rm2(i10, a2hVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((a2h) ovfVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((a2h) ovfVar.b).e(i7, (x0h) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ovfVar.j(i7, unsafe.getObject(obj, j2), gfhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).e(i7, (x0h) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ((a2h) ovfVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((a2h) ovfVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((a2h) ovfVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (gfhVar.l(obj, i4, i6, i5, i)) {
                            ovfVar.h(i7, unsafe.getObject(obj, j2), gfhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        khh.q(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 19:
                        khh.u(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 20:
                        khh.w(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 21:
                        khh.d(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 22:
                        khh.v(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 23:
                        khh.t(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 24:
                        khh.s(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 25:
                        khh.p(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        klf klfVar = khh.a;
                        if (list != null && !list.isEmpty()) {
                            a2h a2hVar2 = (a2h) ovfVar.b;
                            if (list instanceof ebh) {
                                ebh ebhVar = (ebh) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = ebhVar.zza();
                                    if (zza instanceof String) {
                                        a2hVar2.l(i13, (String) zza);
                                    } else {
                                        a2hVar2.e(i13, (x0h) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    a2hVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        wgh v = gfhVar.v(i4);
                        klf klfVar2 = khh.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                ovfVar.j(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        klf klfVar3 = khh.a;
                        if (list3 != null && !list3.isEmpty()) {
                            ovfVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((a2h) ovfVar.b).e(i18, (x0h) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        khh.c(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 30:
                        khh.r(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 31:
                        khh.x(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 32:
                        khh.y(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 33:
                        khh.a(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 34:
                        khh.b(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, false);
                        break;
                    case 35:
                        khh.q(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 36:
                        khh.u(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 37:
                        khh.w(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 38:
                        khh.d(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 39:
                        khh.v(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 40:
                        khh.t(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 41:
                        khh.s(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 42:
                        khh.p(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 43:
                        khh.c(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 44:
                        khh.r(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 45:
                        khh.x(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 46:
                        khh.y(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 47:
                        khh.a(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 48:
                        khh.b(iArr[i4], (List) unsafe.getObject(obj, j2), ovfVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        wgh v2 = gfhVar.v(i4);
                        klf klfVar4 = khh.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                ovfVar.h(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            gfhVar.w(i4).getClass();
                            cze.e();
                            return;
                        }
                        break;
                    case 51:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).h(i7, Double.doubleToRawLongBits(((Double) ilh.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).f(i7, Float.floatToRawIntBits(((Float) ilh.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (gfhVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) ilh.g(obj, j2)).booleanValue();
                            a2h a2hVar3 = (a2h) ovfVar.b;
                            a2hVar3.o(i7 << 3);
                            int i22 = a2hVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                a2hVar3.b[i22] = booleanValue;
                                a2hVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new rm2(i22, a2hVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (gfhVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((a2h) ovfVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((a2h) ovfVar.b).e(i7, (x0h) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (gfhVar.n(i7, i4, obj)) {
                            ovfVar.j(i7, unsafe.getObject(obj, j2), gfhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).e(i7, (x0h) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (gfhVar.n(i7, i4, obj)) {
                            ((a2h) ovfVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (gfhVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((a2h) ovfVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (gfhVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((a2h) ovfVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (gfhVar.n(i7, i4, obj)) {
                            ovfVar.h(i7, unsafe.getObject(obj, j2), gfhVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                gfhVar = this;
            } else {
                ((a8h) obj).zzc.d(ovfVar);
                return;
            }
        }
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, qt6 qt6Var) {
        o(obj, bArr, i, i2, 0, qt6Var);
    }

    @Override
    public final boolean c(a8h a8hVar, a8h a8hVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(a8hVar, a8hVar2, i)) {
                            break;
                        } else {
                            z8f z8fVar = ilh.c;
                            if (Double.doubleToLongBits(z8fVar.k(a8hVar, j2)) != Double.doubleToLongBits(z8fVar.k(a8hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(a8hVar, a8hVar2, i)) {
                            break;
                        } else {
                            z8f z8fVar2 = ilh.c;
                            if (Float.floatToIntBits(z8fVar2.p(a8hVar, j2)) != Float.floatToIntBits(z8fVar2.p(a8hVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(a8hVar, a8hVar2, i) && ilh.f(a8hVar, j2) == ilh.f(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(a8hVar, a8hVar2, i) && ilh.f(a8hVar, j2) == ilh.f(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(a8hVar, a8hVar2, i) && ilh.f(a8hVar, j2) == ilh.f(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(a8hVar, a8hVar2, i)) {
                            break;
                        } else {
                            z8f z8fVar3 = ilh.c;
                            if (z8fVar3.x(a8hVar, j2) != z8fVar3.x(a8hVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(a8hVar, a8hVar2, i) && khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(a8hVar, a8hVar2, i) && khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(a8hVar, a8hVar2, i) && khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(a8hVar, a8hVar2, i) && ilh.f(a8hVar, j2) == ilh.f(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(a8hVar, a8hVar2, i) && ilh.e(a8hVar, j2) == ilh.e(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(a8hVar, a8hVar2, i) && ilh.f(a8hVar, j2) == ilh.f(a8hVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(a8hVar, a8hVar2, i) && khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2))) {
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
                        e = khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2));
                        break;
                    case 50:
                        e = khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2));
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
                        if (ilh.e(a8hVar, j3) == ilh.e(a8hVar2, j3) && khh.e(ilh.g(a8hVar, j2), ilh.g(a8hVar2, j2))) {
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
            } else if (a8hVar.zzc.equals(a8hVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.a8h r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfh.d(a8h):int");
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
                                if (r == 50 && !((ndh) ilh.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    cze.e();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(ilh.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ilh.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        wgh v = v(i2);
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
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ilh.g(obj, s & 1048575))) {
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
    public final int f(defpackage.a8h r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfh.f(a8h):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            wgh v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    a8h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                a8h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i3g.f(this.a[i], obj2);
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
            wgh v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    a8h zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                ilh.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                a8h zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        i3g.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        ilh.h(obj, j2, ilh.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(a8h a8hVar, a8h a8hVar2, int i) {
        if (k(i, a8hVar) == k(i, a8hVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfh.k(int, java.lang.Object):boolean");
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
        if (ilh.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.qt6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfh.o(java.lang.Object, byte[], int, int, int, qt6):int");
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

    public final wwg u(int i) {
        return (wwg) this.b[((i / 3) << 1) + 1];
    }

    public final wgh v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        wgh wghVar = (wgh) objArr[i2];
        if (wghVar != null) {
            return wghVar;
        }
        wgh a = egh.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        wgh v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        a8h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        wgh v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        a8h zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final a8h zze() {
        return (a8h) ((a8h) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof a8h) {
                a8h a8hVar = (a8h) obj;
                a8hVar.l();
                a8hVar.zza = 0;
                a8hVar.j();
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
                                    ayg aygVar = (ayg) ((y8h) ilh.g(obj, j2));
                                    if (!aygVar.a) {
                                        break;
                                    } else {
                                        aygVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((ndh) object).a = false;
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
                    dkh dkhVar = ((a8h) obj).zzc;
                    if (dkhVar.e) {
                        dkhVar.e = false;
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
                                z8f z8fVar = ilh.c;
                                z8fVar.v(obj3, j2, z8fVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                z8f z8fVar2 = ilh.c;
                                z8fVar2.w(obj3, j2, z8fVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.c.a.putLong(obj3, j2, ilh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.c.a.putLong(obj3, j2, ilh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.c.a.putLong(obj3, j2, ilh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                z8f z8fVar3 = ilh.c;
                                z8fVar3.s(obj3, j2, z8fVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.i(obj3, j2, ilh.g(obj2, j2));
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
                                ilh.i(obj3, j2, ilh.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.c.a.putLong(obj3, j2, ilh.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                ilh.h(obj3, j2, ilh.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                ilh.c.a.putLong(obj3, j2, ilh.f(obj2, j2));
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
                            y8h y8hVar = (y8h) ilh.g(obj, j2);
                            y8h y8hVar2 = (y8h) ilh.g(obj2, j2);
                            int size = y8hVar.size();
                            int size2 = y8hVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((ayg) y8hVar).a) {
                                    y8hVar = y8hVar.zzd(size2 + size);
                                }
                                y8hVar.addAll(y8hVar2);
                            }
                            if (size > 0) {
                                y8hVar2 = y8hVar;
                            }
                            ilh.i(obj, j2, y8hVar2);
                            break;
                        case 50:
                            klf klfVar = khh.a;
                            ilh.i(obj, j2, rdf.a(ilh.g(obj, j2), ilh.g(obj2, j2)));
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
                                ilh.i(obj, j2, ilh.g(obj2, j2));
                                ilh.h(obj, iArr[i + 2] & 1048575, i3);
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
                                ilh.i(obj, j2, ilh.g(obj2, j2));
                                ilh.h(obj, iArr[i + 2] & 1048575, i3);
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
                    khh.o(obj, obj2);
                    return;
                }
            }
        } else {
            ej6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
