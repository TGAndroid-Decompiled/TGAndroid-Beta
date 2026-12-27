package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class esh implements msh {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final bph c;
    public final int[] d;
    public final int e;
    public final rrh f;
    public final wsh g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public esh(int[] iArr, Object[] objArr, bph bphVar, int[] iArr2, int i2, rrh rrhVar, wsh wshVar, hqh hqhVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = rrhVar;
        this.g = wshVar;
        this.c = bphVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof oqh) {
            return ((oqh) obj).g();
        }
        return true;
    }

    public static defpackage.esh j(defpackage.lsh r30, defpackage.rrh r31, defpackage.wsh r32, defpackage.hqh r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esh.j(lsh, rrh, wsh, hqh):esh");
    }

    public static int k(long j, Object obj) {
        return ((Integer) zsh.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) zsh.g(obj, j)).longValue();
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
            StringBuilder m = ayb.m("Field ", str, " for ", name, " not found. Known fields are ");
            m.append(arrays);
            throw new RuntimeException(m.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esh.a(java.lang.Object):void");
    }

    @Override
    public final void b(Object obj, fqh fqhVar) {
        int i2;
        esh eshVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = eshVar.a;
            if (i4 < iArr.length) {
                int m = eshVar.m(i4);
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
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).f(i7, Double.doubleToRawLongBits(zsh.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).d(i7, Float.floatToRawIntBits(zsh.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            zph zphVar = (zph) fqhVar.a;
                            zphVar.j(i7 << 3);
                            if (i10 >= 0) {
                                zphVar.j(i10);
                                break;
                            } else {
                                zphVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = zsh.c.x(obj, j);
                            zph zphVar2 = (zph) fqhVar.a;
                            zphVar2.j(i7 << 3);
                            zphVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((zph) fqhVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((zph) fqhVar.a).c(i7, (pph) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            fqhVar.b(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).c(i7, (pph) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            zph zphVar3 = (zph) fqhVar.a;
                            zphVar3.j(i7 << 3);
                            zphVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            zph zphVar4 = (zph) fqhVar.a;
                            zphVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                zphVar4.j(i12);
                                break;
                            } else {
                                zphVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            ((zph) fqhVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            zph zphVar5 = (zph) fqhVar.a;
                            zphVar5.j(i7 << 3);
                            zphVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((zph) fqhVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (eshVar.v(obj, i4, i6, i5, i2)) {
                            fqhVar.a(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        nsh.q(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        nsh.u(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        nsh.w(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        nsh.d(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        nsh.v(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        nsh.t(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        nsh.s(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        nsh.p(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = nsh.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            zph zphVar6 = (zph) fqhVar.a;
                            if (list instanceof lrh) {
                                lrh lrhVar = (lrh) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = lrhVar.b(i16);
                                    if (b instanceof String) {
                                        zphVar6.h(i15, (String) b);
                                    } else {
                                        zphVar6.c(i15, (pph) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    zphVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        msh o = eshVar.o(i4);
                        Class cls2 = nsh.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                fqhVar.b(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = nsh.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            fqhVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((zph) fqhVar.a).c(i20, (pph) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        nsh.c(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        nsh.r(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        nsh.x(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        nsh.y(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        nsh.a(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        nsh.b(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        nsh.q(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        nsh.u(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        nsh.w(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        nsh.d(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        nsh.v(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        nsh.t(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        nsh.s(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        nsh.p(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        nsh.c(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        nsh.r(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        nsh.x(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        nsh.y(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        nsh.a(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        nsh.b(iArr[i4], (List) unsafe.getObject(obj, j), fqhVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        msh o2 = eshVar.o(i4);
                        Class cls4 = nsh.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                fqhVar.a(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            eshVar.b[(i4 / 3) << 1].getClass();
                            zwd.f();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).f(i7, Double.doubleToRawLongBits(((Double) zsh.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).d(i7, Float.floatToRawIntBits(((Float) zsh.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (eshVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            zph zphVar7 = (zph) fqhVar.a;
                            zphVar7.j(i7 << 3);
                            if (k >= 0) {
                                zphVar7.j(k);
                            } else {
                                zphVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (eshVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) zsh.g(obj, j)).booleanValue();
                            zph zphVar8 = (zph) fqhVar.a;
                            zphVar8.j(i7 << 3);
                            zphVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (eshVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((zph) fqhVar.a).h(i7, (String) object2);
                            } else {
                                ((zph) fqhVar.a).c(i7, (pph) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (eshVar.i(i7, i4, obj)) {
                            fqhVar.b(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).c(i7, (pph) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (eshVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            zph zphVar9 = (zph) fqhVar.a;
                            zphVar9.j(i7 << 3);
                            zphVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (eshVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            zph zphVar10 = (zph) fqhVar.a;
                            zphVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                zphVar10.j(k3);
                            } else {
                                zphVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (eshVar.i(i7, i4, obj)) {
                            ((zph) fqhVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (eshVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            zph zphVar11 = (zph) fqhVar.a;
                            zphVar11.j(i7 << 3);
                            zphVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (eshVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((zph) fqhVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (eshVar.i(i7, i4, obj)) {
                            fqhVar.a(i7, unsafe.getObject(obj, j), eshVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                eshVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                eshVar.g.getClass();
                vsh vshVar = ((oqh) obj).zzc;
                return;
            }
        }
    }

    @Override
    public final boolean c(oqh oqhVar, oqh oqhVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar = zsh.c;
                            if (Double.doubleToLongBits(qeeVar.k(oqhVar, j)) != Double.doubleToLongBits(qeeVar.k(oqhVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar2 = zsh.c;
                            if (Float.floatToIntBits(qeeVar2.p(oqhVar, j)) != Float.floatToIntBits(qeeVar2.p(oqhVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(oqhVar, oqhVar2, i2)) {
                            break;
                        } else {
                            qee qeeVar3 = zsh.c;
                            if (qeeVar3.x(oqhVar, j) != qeeVar3.x(oqhVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(oqhVar, oqhVar2, i2) && zsh.e(oqhVar, j) == zsh.e(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(oqhVar, oqhVar2, i2) && zsh.f(oqhVar, j) == zsh.f(oqhVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(oqhVar, oqhVar2, i2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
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
                        e = nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j));
                        break;
                    case 50:
                        e = nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j));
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
                        if (zsh.e(oqhVar, j2) == zsh.e(oqhVar2, j2) && nsh.e(zsh.g(oqhVar, j), zsh.g(oqhVar2, j))) {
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
                if (oqhVar.zzc.equals(oqhVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(Object obj, Object obj2) {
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
                                qee qeeVar = zsh.c;
                                qeeVar.v(obj3, j, qeeVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                qee qeeVar2 = zsh.c;
                                qeeVar2.w(obj3, j, qeeVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                qee qeeVar3 = zsh.c;
                                qeeVar3.s(obj3, j, qeeVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.i(obj3, j, zsh.g(obj2, j));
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
                                zsh.i(obj3, j, zsh.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                zsh.h(obj3, j, zsh.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                zsh.c.a.putLong(obj3, j, zsh.f(obj2, j));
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
                            Class cls = nsh.a;
                            Object g = zsh.g(obj, j);
                            Object g2 = zsh.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                zwd.f();
                                return;
                            }
                            zwd.f();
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
                                zsh.i(obj, j, zsh.g(obj2, j));
                                zsh.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                zsh.i(obj, j, zsh.g(obj2, j));
                                zsh.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    nsh.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            po6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int e(defpackage.oqh r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esh.e(oqh):int");
    }

    @Override
    public final int f(defpackage.oqh r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esh.f(oqh):int");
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
                                    zsh.g(obj, m & 1048575).getClass();
                                    zwd.f();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).g(zsh.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) zsh.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        msh o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).g(zsh.g(obj, m & 1048575))) {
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
        if (zsh.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final msh o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        msh mshVar = (msh) objArr[i3];
        if (mshVar != null) {
            return mshVar;
        }
        msh a = jsh.c.a((Class) objArr[i3 + 1]);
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
            msh o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    oqh zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                oqh zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        yaf.e(this.a[i2], obj2);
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
            msh o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    oqh zzc = o.zzc();
                    o.d(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                zsh.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                oqh zzc2 = o.zzc();
                o.d(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.d(object2, object);
            return;
        }
        yaf.e(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        zsh.h(obj, j, zsh.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(oqh oqhVar, oqh oqhVar2, int i2) {
        if (u(i2, oqhVar) == u(i2, oqhVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esh.u(int, java.lang.Object):boolean");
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
    public final oqh zzc() {
        return (oqh) ((oqh) this.c).h(4, null);
    }
}
