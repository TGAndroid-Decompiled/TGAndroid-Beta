package defpackage;

import android.graphics.RectF;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class hsi implements ar2, lca, q9f, tl1, um0, SuccessContinuation, m74, q25, lq6, ac2, ocg, w19, f50 {
    public static hsi b;
    public final byte a;
    public static final hsi c = new hsi((byte) 1);
    public static final hsi d = new hsi((byte) 2);
    public static final hsi e = new hsi((byte) 3);
    public static final hsi f = new hsi((byte) 4);
    public static final hsi h = new hsi((byte) 5);
    public static final hsi n = new hsi((byte) 6);
    public static final hsi r = new hsi((byte) 7);
    public static final hsi s = new hsi((byte) 8);
    public static final hsi w = new hsi((byte) 9);
    public static final hsi x = new hsi((byte) 10);
    public static final hsi y = new hsi((byte) 11);
    public static final hsi H = new hsi((byte) 12);

    public hsi(byte b2) {
        this.a = b2;
    }

    public static synchronized void b1() {
        synchronized (hsi.class) {
            if (b == null) {
                b = new hsi((byte) 0);
            }
        }
    }

    @Override
    public final k74 A0(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final e I() {
        return null;
    }

    @Override
    public final int I0() {
        return 1;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean T0(wl1 wl1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean V0(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final byte[] Z(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final int a0() {
        return 0;
    }

    @Override
    public final Object apply(Object obj) {
        ghi ghiVar = (ghi) obj;
        try {
            int i = ghiVar.i();
            byte[] bArr = new byte[i];
            mri mriVar = new mri(i, bArr);
            yti a = vti.c.a(ghi.class);
            w6b w6bVar = mriVar.a;
            if (w6bVar == null) {
                w6bVar = new w6b(mriVar);
            }
            a.d(ghiVar, w6bVar);
            if (i - mriVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            v8f.h(zo6.o("Serializing ", ghiVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final long b() {
        return 0L;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final Map d(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final l74 e() {
        throw new IllegalStateException();
    }

    @Override
    public final long f() {
        throw new NoSuchElementException();
    }

    @Override
    public final int f1() {
        return 0;
    }

    @Override
    public final Object g() {
        return new in7(true);
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final Object mo4get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(xr8.a, new jc0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(xr8.c, new jc0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(fy9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(xr8.b, new jc0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= xr8.values().length) {
                            return new ic0(obj, hashMap);
                        }
                        une.b("Not all priorities have been configured");
                        return null;
                    }
                    scg.i("Null flags");
                    return null;
                }
                scg.i("Null flags");
                return null;
            }
            scg.i("Null flags");
            return null;
        }
        scg.i("Null flags");
        return null;
    }

    @Override
    public final void h(Object obj, nff nffVar) {
        mx4 a;
        Map a2 = ((in7) obj).a();
        kp8 n2 = mp8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((hp8) entry.getKey()).a;
            if (value instanceof Boolean) {
                pp8 v = rp8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((rp8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                pp8 v2 = rp8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((rp8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                pp8 v3 = rp8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((rp8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                pp8 v4 = rp8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((rp8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                pp8 v5 = rp8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((rp8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                pp8 v6 = rp8.v();
                v6.c();
                ((rp8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                pp8 v7 = rp8.v();
                np8 o = op8.o();
                o.c();
                ((op8) o.b).l((Set) value);
                v7.c();
                ((rp8) v7.b).D((op8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                pp8 v8 = rp8.v();
                byte[] bArr = (byte[]) value;
                v61 h2 = v61.h(0, bArr.length, bArr);
                v8.c();
                ((rp8) v8.b).x(h2);
                a = v8.a();
            } else {
                une.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((mp8) n2.b).m().put(str, (rp8) a);
        }
        mp8 mp8Var = (mp8) n2.a();
        int a3 = mp8Var.a(null);
        Logger logger = fl2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        fl2 fl2Var = new fl2(nffVar, a3);
        mp8Var.b(fl2Var);
        if (fl2Var.d > 0) {
            fl2Var.j();
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final Object l0(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            mp8 o = mp8.o(fileInputStream);
            in7 in7Var = new in7(false);
            ip8[] ip8VarArr = (ip8[]) Arrays.copyOf(new ip8[0], 0);
            in7Var.b();
            if (ip8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    rp8 rp8Var = (rp8) entry.getValue();
                    str.getClass();
                    rp8Var.getClass();
                    int u = rp8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = jp8.a[qp8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            in7Var.d(new hp8(str), Boolean.valueOf(rp8Var.l()));
                            break;
                        case 2:
                            in7Var.d(new hp8(str), Float.valueOf(rp8Var.p()));
                            break;
                        case 3:
                            in7Var.d(new hp8(str), Double.valueOf(rp8Var.o()));
                            break;
                        case 4:
                            in7Var.d(new hp8(str), Integer.valueOf(rp8Var.q()));
                            break;
                        case 5:
                            in7Var.d(new hp8(str), Long.valueOf(rp8Var.r()));
                            break;
                        case 6:
                            hp8 hp8Var = new hp8(str);
                            String s2 = rp8Var.s();
                            s2.getClass();
                            in7Var.d(hp8Var, s2);
                            break;
                        case 7:
                            hp8 hp8Var2 = new hp8(str);
                            fv5 n2 = rp8Var.t().n();
                            n2.getClass();
                            in7Var.d(hp8Var2, zl2.m(n2));
                            break;
                        case 8:
                            hp8 hp8Var3 = new hp8(str);
                            v61 m = rp8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = gv5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            in7Var.d(hp8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new in7(new LinkedHashMap(in7Var.a()), true);
            }
            ip8 ip8Var = ip8VarArr[0];
            throw null;
        } catch (sv5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void n0(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 1:
                Object l = hm2Var.l(new k59(lff.class, Executor.class));
                l.getClass();
                return new v64((Executor) l);
            case 2:
            default:
                return new x0h((w6h) hm2Var.b(w6h.class), (w64) hm2Var.b(w64.class));
            case 3:
                return new x6h((xj7) hm2Var.b(xj7.class));
        }
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final au4 r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final byte[] v() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final int v1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final il0 x(String str, ug0 ug0Var, EnumMap enumMap) {
        x54 x54Var;
        int i;
        if (!str.isEmpty()) {
            if (ug0Var == ug0.d) {
                q44 q44Var = q44.a;
                if (enumMap.containsKey(q44Var)) {
                    x54Var = x54.valueOf(enumMap.get(q44Var).toString());
                } else {
                    x54Var = x54.L;
                }
                q44 q44Var2 = q44.c;
                if (enumMap.containsKey(q44Var2)) {
                    i = Integer.parseInt(enumMap.get(q44Var2).toString());
                    if (i < 0) {
                        qf6.j(loa.k(i, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i = 4;
                }
                b01 b01Var = (b01) t44.b(str, x54Var, enumMap).f;
                if (b01Var != null) {
                    if (i >= 0) {
                        int i2 = b01Var.b;
                        int i3 = b01Var.c;
                        long j = i << 1;
                        long j2 = i2 + j;
                        long j3 = i3 + j;
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            int i4 = (int) j2;
                            int i5 = (int) j3;
                            int max = Math.max(0, i4);
                            int max2 = Math.max(0, i5);
                            int min = Math.min(max / i4, max2 / i5);
                            int i6 = (max - (i2 * min)) / 2;
                            int i7 = (max2 - (i3 * min)) / 2;
                            il0 il0Var = new il0(max, max2);
                            int i8 = 0;
                            while (i8 < i3) {
                                int i9 = i6;
                                int i10 = 0;
                                while (i10 < i2) {
                                    if (b01Var.d(i10, i8) == 1) {
                                        il0Var.e(i9, i7, min, min);
                                    }
                                    i10++;
                                    i9 += min;
                                }
                                i8++;
                                i7 += min;
                            }
                            return il0Var;
                        }
                        qf6.j(loa.k(i, "Quiet zone too large: "));
                        return null;
                    }
                    qf6.j(loa.k(i, "Negative quiet zone is not allowed: "));
                    return null;
                }
                une.a();
                return null;
            }
            qf6.i(ug0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        qf6.j("Found empty contents");
        return null;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final long z() {
        throw new NoSuchElementException();
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void E(t25 t25Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J0(wl1 wl1Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void T(byte[] bArr) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void V(b93 b93Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void g0(long j) {
    }

    @Override
    public final void h0(kxb kxbVar) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k(wl1 wl1Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void o0(wl1 wl1Var) {
    }

    @Override
    public final void p(wl1 wl1Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void z0(wl1 wl1Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void K0(byte[] bArr, sl8 sl8Var) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l(wl1 wl1Var, String str) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
