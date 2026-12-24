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
public final class o7g implements mv2, jra, xnc, i60, le9, xf2, i26, bc9, ao0, wua, b60, e73 {
    public static o7g I;
    public static o7g b;
    public final byte a;
    public static final o7g c = new o7g((byte) 1);
    public static final o7g d = new o7g((byte) 2);
    public static final o7g e = new o7g((byte) 3);
    public static final o7g f = new o7g((byte) 4);
    public static final o7g h = new o7g((byte) 5);
    public static final o7g n = new o7g((byte) 6);
    public static final o7g r = new o7g((byte) 7);
    public static final o7g s = new o7g((byte) 8);
    public static final o7g w = new o7g((byte) 9);
    public static final o7g x = new o7g((byte) 10);
    public static final o7g y = new o7g((byte) 11);
    public static final o7g H = new o7g((byte) 12);

    public o7g(byte b2) {
        this.a = b2;
    }

    public static synchronized void a() {
        synchronized (o7g.class) {
            if (b == null) {
                b = new o7g((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int B1() {
        return 0;
    }

    @Override
    public final int F0() {
        return 352321535;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final float K0() {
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
            wo6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        mwf mwfVar = (mwf) obj;
        try {
            int i = mwfVar.i();
            byte[] bArr = new byte[i];
            t6g t6gVar = new t6g(i, bArr);
            f9g a = c9g.c.a(mwf.class);
            vld vldVar = t6gVar.a;
            if (vldVar == null) {
                vldVar = new vld(t6gVar);
            }
            a.g(mwfVar, vldVar);
            if (i - t6gVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            w5c.i(yz6.m("Serializing ", mwfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final Object c() {
        return new qx7(true);
    }

    @Override
    public final h26 d(aj4 aj4Var) {
        return new j26(aj4Var);
    }

    @Override
    public final void e(Object obj, utc utcVar) {
        h45 a;
        Map a2 = ((qx7) obj).a();
        d19 n2 = f19.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((a19) entry.getKey()).a;
            if (value instanceof Boolean) {
                i19 v = k19.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((k19) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                i19 v2 = k19.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((k19) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                i19 v3 = k19.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((k19) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                i19 v4 = k19.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((k19) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                i19 v5 = k19.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((k19) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                i19 v6 = k19.v();
                v6.c();
                ((k19) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                i19 v7 = k19.v();
                g19 o = h19.o();
                o.c();
                ((h19) o.b).l((Set) value);
                v7.c();
                ((k19) v7.b).D((h19) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                i19 v8 = k19.v();
                byte[] bArr = (byte[]) value;
                q81 h2 = q81.h(0, bArr.length, bArr);
                v8.c();
                ((k19) v8.b).x(h2);
                a = v8.a();
            } else {
                w5c.h("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((f19) n2.b).m().put(str, (k19) a);
        }
        f19 f19Var = (f19) n2.a();
        int a3 = f19Var.a(null);
        Logger logger = op2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        op2 op2Var = new op2(utcVar, a3);
        f19Var.b(op2Var);
        if (op2Var.d > 0) {
            op2Var.j();
        }
    }

    @Override
    public final boolean e1() {
        return false;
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
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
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
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final Object mo24get() {
        return qyc.a;
    }

    @Override
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final int i() {
        return 1711276032;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final int k0() {
        return 872415231;
    }

    @Override
    public final eua k1(sye syeVar, JSONObject jSONObject) {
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
        return new eua(currentTimeMillis, z50Var2, c30Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            f19 o = f19.o(fileInputStream);
            qx7 qx7Var = new qx7(false);
            b19[] b19VarArr = (b19[]) Arrays.copyOf(new b19[0], 0);
            qx7Var.b();
            if (b19VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    k19 k19Var = (k19) entry.getValue();
                    str.getClass();
                    k19Var.getClass();
                    int u = k19Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = c19.a[j19.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            qx7Var.d(new a19(str), Boolean.valueOf(k19Var.l()));
                            break;
                        case 2:
                            qx7Var.d(new a19(str), Float.valueOf(k19Var.p()));
                            break;
                        case 3:
                            qx7Var.d(new a19(str), Double.valueOf(k19Var.o()));
                            break;
                        case 4:
                            qx7Var.d(new a19(str), Integer.valueOf(k19Var.q()));
                            break;
                        case 5:
                            qx7Var.d(new a19(str), Long.valueOf(k19Var.r()));
                            break;
                        case 6:
                            a19 a19Var = new a19(str);
                            String s2 = k19Var.s();
                            s2.getClass();
                            qx7Var.d(a19Var, s2);
                            break;
                        case 7:
                            a19 a19Var2 = new a19(str);
                            k46 n2 = k19Var.t().n();
                            n2.getClass();
                            qx7Var.d(a19Var2, jq2.m(n2));
                            break;
                        case 8:
                            a19 a19Var3 = new a19(str);
                            q81 m = k19Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = l46.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            qx7Var.d(a19Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new qx7(new LinkedHashMap(qx7Var.a()), true);
            }
            b19 b19Var = b19VarArr[0];
            throw null;
        } catch (z46 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final float l1() {
        return 0.0f;
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            wo6.j("Output must be 2 or 1 channels");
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
                shortBuffer2.put(sye.l(s2, s3));
            }
        }
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int m1() {
        return 0;
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 1:
                Object g = rq2Var.g(new ei9(stc.class, Executor.class));
                g.getClass();
                return new rc4((Executor) g);
            case 2:
            default:
                return new bge((bme) rq2Var.a(bme.class), (sc4) rq2Var.a(sc4.class));
            case 3:
                return new cme((fu7) rq2Var.a(fu7.class));
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final void R0() {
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
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
