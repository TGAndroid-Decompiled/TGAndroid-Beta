package defpackage;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class chi implements ps2, yga, dye, lm1, an0, SuccessContinuation, m94, j55, pt6, yb4, hd2, t2a, a08 {
    public static chi I;
    public static chi b;
    public final byte a;
    public static final chi c = new chi((byte) 1);
    public static final chi d = new chi((byte) 2);
    public static final chi e = new chi((byte) 3);
    public static final chi f = new chi((byte) 4);
    public static final chi h = new chi((byte) 5);
    public static final chi n = new chi((byte) 6);
    public static final chi r = new chi((byte) 7);
    public static final chi s = new chi((byte) 8);
    public static final chi w = new chi((byte) 9);
    public static final chi x = new chi((byte) 10);
    public static final chi y = new chi((byte) 11);
    public static final chi H = new chi((byte) 12);

    public chi(byte b2) {
        this.a = b2;
    }

    public static synchronized void A2() {
        synchronized (chi.class) {
            if (b == null) {
                b = new chi((byte) 0);
            }
        }
    }

    public static String h1() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | 112);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static String z2(wo5 wo5Var) {
        String str = wo5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) wo5Var.a().get("alt");
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
            return "￼";
        } else if ("iframe".equals(str)) {
            return " ";
        } else {
            return null;
        }
    }

    @Override
    public final k94 A0(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final e B() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void B0(ob2 ob2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        byte b2 = this.a;
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final void D(om1 om1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final int F0() {
        return 1;
    }

    @Override
    public final void G(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0(om1 om1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean K0(om1 om1Var, float f2, float f3) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final void M(om1 om1Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final int M1() {
        return 0;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final boolean N0(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final f7a U() {
        return new pe0(-9223372036854775807L);
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final void V(long j) {
        byte b2 = this.a;
    }

    @Override
    public final void W(xzb xzbVar) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final axe X0(int i, int i2) {
        return new es3();
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final long a() {
        byte b2 = this.a;
        return 0L;
    }

    @Override
    public final byte[] a0(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        b6i b6iVar = (b6i) obj;
        try {
            int i = b6iVar.i();
            byte[] bArr = new byte[i];
            hgi hgiVar = new hgi(i, bArr);
            tii a = qii.c.a(b6i.class);
            vrf vrfVar = hgiVar.a;
            if (vrfVar == null) {
                vrfVar = new vrf(hgiVar);
            }
            a.d(b6iVar, vrfVar);
            if (i - hgiVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            wte.i(ss6.o("Serializing ", b6iVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final long b() {
        byte b2 = this.a;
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
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final Map e(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object f() {
        return new iq7(true);
    }

    @Override
    public final l94 g() {
        throw new IllegalStateException();
    }

    @Override
    public final void g0(om1 om1Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final void h(Object obj, q3f q3fVar) {
        b05 a;
        Map a2 = ((iq7) obj).a();
        ps8 n2 = rs8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((ms8) entry.getKey()).a;
            if (value instanceof Boolean) {
                us8 v = ws8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((ws8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                us8 v2 = ws8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((ws8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                us8 v3 = ws8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((ws8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                us8 v4 = ws8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((ws8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                us8 v5 = ws8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((ws8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                us8 v6 = ws8.v();
                v6.c();
                ((ws8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                us8 v7 = ws8.v();
                ss8 o = ts8.o();
                o.c();
                ((ts8) o.b).l((Set) value);
                v7.c();
                ((ws8) v7.b).D((ts8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                us8 v8 = ws8.v();
                byte[] bArr = (byte[]) value;
                g71 h2 = g71.h(0, bArr.length, bArr);
                v8.c();
                ((ws8) v8.b).x(h2);
                a = v8.a();
            } else {
                vce.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((rs8) n2.b).m().put(str, (ws8) a);
        }
        rs8 rs8Var = (rs8) n2.a();
        int a3 = rs8Var.a(null);
        Logger logger = rm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        rm2 rm2Var = new rm2(q3fVar, a3);
        rs8Var.b(rm2Var);
        if (rm2Var.d > 0) {
            rm2Var.j();
        }
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final long i(sd3 sd3Var) {
        return -1L;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean j0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final void k(om1 om1Var) {
        byte b2 = this.a;
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final int l0() {
        return 0;
    }

    @Override
    public final void m(om1 om1Var, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final void o(om1 om1Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final Object o0(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            rs8 o = rs8.o(fileInputStream);
            iq7 iq7Var = new iq7(false);
            ns8[] ns8VarArr = (ns8[]) Arrays.copyOf(new ns8[0], 0);
            iq7Var.b();
            if (ns8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    ws8 ws8Var = (ws8) entry.getValue();
                    str.getClass();
                    ws8Var.getClass();
                    int u = ws8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = os8.a[vs8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            iq7Var.d(new ms8(str), Boolean.valueOf(ws8Var.l()));
                            break;
                        case 2:
                            iq7Var.d(new ms8(str), Float.valueOf(ws8Var.p()));
                            break;
                        case 3:
                            iq7Var.d(new ms8(str), Double.valueOf(ws8Var.o()));
                            break;
                        case 4:
                            iq7Var.d(new ms8(str), Integer.valueOf(ws8Var.q()));
                            break;
                        case 5:
                            iq7Var.d(new ms8(str), Long.valueOf(ws8Var.r()));
                            break;
                        case 6:
                            ms8 ms8Var = new ms8(str);
                            String s2 = ws8Var.s();
                            s2.getClass();
                            iq7Var.d(ms8Var, s2);
                            break;
                        case 7:
                            ms8 ms8Var2 = new ms8(str);
                            oy5 n2 = ws8Var.t().n();
                            n2.getClass();
                            iq7Var.d(ms8Var2, mn2.m(n2));
                            break;
                        case 8:
                            ms8 ms8Var3 = new ms8(str);
                            g71 m = ws8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = py5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            iq7Var.d(ms8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new iq7(new LinkedHashMap(iq7Var.a()), true);
            }
            ns8 ns8Var = ns8VarArr[0];
            throw null;
        } catch (dz5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final int p0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final void q(om1 om1Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q0(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                Object i = un2Var.i(new z89(o3f.class, Executor.class));
                i.getClass();
                return new v84((Executor) i);
            case 2:
            default:
                return new opg((ovg) un2Var.b(ovg.class), (w84) un2Var.b(w84.class));
            case 3:
                return new pvg((ym7) un2Var.b(ym7.class));
        }
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final void u0(om1 om1Var) {
        byte b2 = this.a;
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final pw4 x(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final byte[] y() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z0(om1 om1Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    private final void i1(om1 om1Var) {
    }

    private final void l1(om1 om1Var) {
    }

    private final void n2(om1 om1Var) {
    }

    private final void o2(om1 om1Var) {
    }

    private final void p2(xzb xzbVar) {
    }

    private final void q1(om1 om1Var) {
    }

    private final void q2(xzb xzbVar) {
    }

    private final void r1(om1 om1Var) {
    }

    private final void r2(long j) {
    }

    private final void s2(long j) {
    }

    private final void v2(om1 om1Var) {
    }

    private final void w2(om1 om1Var) {
    }

    private final void x2(om1 om1Var) {
    }

    private final void y2(om1 om1Var) {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void I(m55 m55Var) {
    }

    @Override
    public final void L0(long j) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S(byte[] bArr) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void Z0(f7a f7aVar) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void s(pp6 pp6Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    private final void F1(om1 om1Var, String str) {
    }

    private final void H1(om1 om1Var, String str) {
    }

    private final void a2(om1 om1Var, int i) {
    }

    private final void c2(om1 om1Var, int i) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void I0(byte[] bArr, uo8 uo8Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    private final void C1(om1 om1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    private final void j2(om1 om1Var, int i, int i2) {
    }

    private final void m2(om1 om1Var, int i, int i2) {
    }

    private final void t2(ob2 ob2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    private final void u2(ob2 ob2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    private final void w1(om1 om1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void b2(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void K1(om1 om1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void T1(om1 om1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
