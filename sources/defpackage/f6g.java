package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class f6g implements kv2, jqa, pmc, i60, md9, wf2, e26, cb9, zn0, wta, b60, c73 {
    public static f6g I;
    public static f6g b;
    public final byte a;
    public static final f6g c = new f6g((byte) 1);
    public static final f6g d = new f6g((byte) 2);
    public static final f6g e = new f6g((byte) 3);
    public static final f6g f = new f6g((byte) 4);
    public static final f6g h = new f6g((byte) 5);
    public static final f6g n = new f6g((byte) 6);
    public static final f6g r = new f6g((byte) 7);
    public static final f6g s = new f6g((byte) 8);
    public static final f6g w = new f6g((byte) 9);
    public static final f6g x = new f6g((byte) 10);
    public static final f6g y = new f6g((byte) 11);
    public static final f6g H = new f6g((byte) 12);

    public f6g(byte b2) {
        this.a = b2;
    }

    public static synchronized void a() {
        synchronized (f6g.class) {
            if (b == null) {
                b = new f6g((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int A1() {
        return 0;
    }

    @Override
    public final int E0() {
        return 352321535;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            i60.o.L(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            i60.m.L(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            to6.k("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        dvf dvfVar = (dvf) obj;
        try {
            int i = dvfVar.i();
            byte[] bArr = new byte[i];
            k5g k5gVar = new k5g(i, bArr);
            w7g a = t7g.c.a(dvf.class);
            mkd mkdVar = k5gVar.a;
            if (mkdVar == null) {
                mkdVar = new mkd(k5gVar);
            }
            a.g(dvfVar, mkdVar);
            if (i - k5gVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            qac.h(jz6.n("Serializing ", dvfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Object c() {
        return new cx7(true);
    }

    @Override
    public final d26 d(yi4 yi4Var) {
        return new f26(yi4Var);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(Object obj, lsc lscVar) {
        f45 a;
        Map a2 = ((cx7) obj).a();
        e09 n2 = g09.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((b09) entry.getKey()).a;
            if (value instanceof Boolean) {
                j09 v = l09.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((l09) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                j09 v2 = l09.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((l09) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                j09 v3 = l09.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((l09) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                j09 v4 = l09.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((l09) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                j09 v5 = l09.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((l09) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                j09 v6 = l09.v();
                v6.c();
                ((l09) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                j09 v7 = l09.v();
                h09 o = i09.o();
                o.c();
                ((i09) o.b).l((Set) value);
                v7.c();
                ((l09) v7.b).D((i09) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                j09 v8 = l09.v();
                byte[] bArr = (byte[]) value;
                o81 h2 = o81.h(0, bArr.length, bArr);
                v8.c();
                ((l09) v8.b).x(h2);
                a = v8.a();
            } else {
                qac.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((g09) n2.b).m().put(str, (l09) a);
        }
        g09 g09Var = (g09) n2.a();
        int a3 = g09Var.a(null);
        Logger logger = mp2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        mp2 mp2Var = new mp2(lscVar, a3);
        g09Var.b(mp2Var);
        if (mp2Var.d > 0) {
            mp2Var.j();
        }
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    @Override
    public final void g(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
    }

    @Override
    public final Object mo24get() {
        return ixc.a;
    }

    @Override
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final int i() {
        return 1711276032;
    }

    @Override
    public final int j0() {
        return 872415231;
    }

    @Override
    public final eta j1(jxe jxeVar, JSONObject jSONObject) {
        z50 z50Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            z50Var = new z50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            z50Var = new z50(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        z50 z50Var2 = z50Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        c30 c30Var = new c30(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new eta(currentTimeMillis, z50Var2, c30Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final float k1() {
        return 0.0f;
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            g09 o = g09.o(fileInputStream);
            cx7 cx7Var = new cx7(false);
            c09[] c09VarArr = (c09[]) Arrays.copyOf(new c09[0], 0);
            cx7Var.b();
            if (c09VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    l09 l09Var = (l09) entry.getValue();
                    str.getClass();
                    l09Var.getClass();
                    int u = l09Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = d09.a[k09.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            cx7Var.d(new b09(str), Boolean.valueOf(l09Var.l()));
                            break;
                        case 2:
                            cx7Var.d(new b09(str), Float.valueOf(l09Var.p()));
                            break;
                        case 3:
                            cx7Var.d(new b09(str), Double.valueOf(l09Var.o()));
                            break;
                        case 4:
                            cx7Var.d(new b09(str), Integer.valueOf(l09Var.q()));
                            break;
                        case 5:
                            cx7Var.d(new b09(str), Long.valueOf(l09Var.r()));
                            break;
                        case 6:
                            b09 b09Var = new b09(str);
                            String s2 = l09Var.s();
                            s2.getClass();
                            cx7Var.d(b09Var, s2);
                            break;
                        case 7:
                            b09 b09Var2 = new b09(str);
                            h46 n2 = l09Var.t().n();
                            n2.getClass();
                            cx7Var.d(b09Var2, hq2.m(n2));
                            break;
                        case 8:
                            b09 b09Var3 = new b09(str);
                            o81 m = l09Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = i46.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            cx7Var.d(b09Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new cx7(new LinkedHashMap(cx7Var.a()), true);
            }
            c09 c09Var = c09VarArr[0];
            throw null;
        } catch (w46 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int l1() {
        return 0;
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            to6.k("Output must be 2 or 1 channels");
            return;
        }
        int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            short s3 = shortBuffer.get();
            shortBuffer.position(shortBuffer.position() + 4);
            if (i2 == 2) {
                shortBuffer2.put(s2);
                shortBuffer2.put(s3);
            } else if (i2 == 1) {
                shortBuffer2.put(jxe.l(s2, s3));
            }
        }
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                Object g = pq2Var.g(new eh9(jsc.class, Executor.class));
                g.getClass();
                return new pc4((Executor) g);
            case 2:
            default:
                return new see((ske) pq2Var.a(ske.class), (qc4) pq2Var.a(qc4.class));
            case 3:
                return new tke((rt7) pq2Var.a(rt7.class));
        }
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
