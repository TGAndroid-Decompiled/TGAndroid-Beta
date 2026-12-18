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
public final class c5g implements ju2, spa, tlc, i50, tc9, ve2, b16, ma9, zm0, fta, b50, a63 {
    public static c5g I;
    public static c5g b;
    public final byte a;
    public static final c5g c = new c5g((byte) 1);
    public static final c5g d = new c5g((byte) 2);
    public static final c5g e = new c5g((byte) 3);
    public static final c5g f = new c5g((byte) 4);
    public static final c5g h = new c5g((byte) 5);
    public static final c5g n = new c5g((byte) 6);
    public static final c5g r = new c5g((byte) 7);
    public static final c5g s = new c5g((byte) 8);
    public static final c5g w = new c5g((byte) 9);
    public static final c5g x = new c5g((byte) 10);
    public static final c5g y = new c5g((byte) 11);
    public static final c5g H = new c5g((byte) 12);

    public c5g(byte b2) {
        this.a = b2;
    }

    public static synchronized void a() {
        synchronized (c5g.class) {
            if (b == null) {
                b = new c5g((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int C1() {
        return 0;
    }

    @Override
    public final int G0() {
        return 352321535;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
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
    public final boolean K() {
        return false;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            i50.o.L(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            i50.m.L(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            nn6.k("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int O() {
        return 872415231;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        ztf ztfVar = (ztf) obj;
        try {
            int i = ztfVar.i();
            byte[] bArr = new byte[i];
            h4g h4gVar = new h4g(i, bArr);
            t6g a = q6g.c.a(ztf.class);
            grd grdVar = h4gVar.a;
            if (grdVar == null) {
                grdVar = new grd(h4gVar);
            }
            a.g(ztfVar, grdVar);
            if (i - h4gVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            nhc.k(ny6.m("Serializing ", ztfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final Object c() {
        return new fw7(true);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final void e(Object obj, mrc mrcVar) {
        d35 a;
        Map a2 = ((fw7) obj).a();
        qz8 n2 = sz8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((nz8) entry.getKey()).a;
            if (value instanceof Boolean) {
                vz8 v = xz8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((xz8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                vz8 v2 = xz8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((xz8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                vz8 v3 = xz8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((xz8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                vz8 v4 = xz8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((xz8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                vz8 v5 = xz8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((xz8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                vz8 v6 = xz8.v();
                v6.c();
                ((xz8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                vz8 v7 = xz8.v();
                tz8 o = uz8.o();
                o.c();
                ((uz8) o.b).l((Set) value);
                v7.c();
                ((xz8) v7.b).D((uz8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                vz8 v8 = xz8.v();
                byte[] bArr = (byte[]) value;
                q71 j = q71.j(0, bArr.length, bArr);
                v8.c();
                ((xz8) v8.b).x(j);
                a = v8.a();
            } else {
                wzb.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((sz8) n2.b).m().put(str, (xz8) a);
        }
        sz8 sz8Var = (sz8) n2.a();
        int a3 = sz8Var.a(null);
        Logger logger = mo2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        mo2 mo2Var = new mo2(mrcVar, a3);
        sz8Var.b(mo2Var);
        if (mo2Var.d > 0) {
            mo2Var.j();
        }
    }

    @Override
    public final nsa e1(ewe eweVar, JSONObject jSONObject) {
        z40 z40Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            z40Var = new z40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            z40Var = new z40(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        z40 z40Var2 = z40Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        b20 b20Var = new b20(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new nsa(currentTimeMillis, z40Var2, b20Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final Object f(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            sz8 o = sz8.o(fileInputStream);
            fw7 fw7Var = new fw7(false);
            oz8[] oz8VarArr = (oz8[]) Arrays.copyOf(new oz8[0], 0);
            fw7Var.b();
            if (oz8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    xz8 xz8Var = (xz8) entry.getValue();
                    str.getClass();
                    xz8Var.getClass();
                    int u = xz8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = pz8.a[wz8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            fw7Var.d(new nz8(str), Boolean.valueOf(xz8Var.l()));
                            break;
                        case 2:
                            fw7Var.d(new nz8(str), Float.valueOf(xz8Var.p()));
                            break;
                        case 3:
                            fw7Var.d(new nz8(str), Double.valueOf(xz8Var.o()));
                            break;
                        case 4:
                            fw7Var.d(new nz8(str), Integer.valueOf(xz8Var.q()));
                            break;
                        case 5:
                            fw7Var.d(new nz8(str), Long.valueOf(xz8Var.r()));
                            break;
                        case 6:
                            nz8 nz8Var = new nz8(str);
                            String s2 = xz8Var.s();
                            s2.getClass();
                            fw7Var.d(nz8Var, s2);
                            break;
                        case 7:
                            nz8 nz8Var2 = new nz8(str);
                            d36 n2 = xz8Var.t().n();
                            n2.getClass();
                            fw7Var.d(nz8Var2, hp2.m(n2));
                            break;
                        case 8:
                            nz8 nz8Var3 = new nz8(str);
                            q71 m = xz8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = e36.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            fw7Var.d(nz8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new fw7(new LinkedHashMap(fw7Var.a()), true);
            }
            oz8 oz8Var = oz8VarArr[0];
            throw null;
        } catch (r36 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final Object mo4get() {
        return ewc.a;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            nn6.k("Output must be 2 or 1 channels");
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
                shortBuffer2.put(ewe.j(s2, s3));
            }
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final int j() {
        return 1711276032;
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final a16 l(bb4 bb4Var) {
        return new c16(bb4Var);
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void n(int i, Serializable serializable) {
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
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final int o(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void w() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                Object i = pp2Var.i(new kg9(krc.class, Executor.class));
                i.getClass();
                return new lb4((Executor) i);
            case 2:
            default:
                return new kde((lje) pp2Var.b(lje.class), (mb4) pp2Var.b(mb4.class));
            case 3:
                return new mje((ts7) pp2Var.b(ts7.class));
        }
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
