package defpackage;

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class uef implements dr2, pra, w6c, n51, er2, e5a, rfa, p30, r73, bp6, r84, zb2, gy9, ou7, cl1 {
    public static uef F;
    public static uef b;
    public final byte a;
    public static final uef c = new uef((byte) 1);
    public static final uef d = new uef((byte) 2);
    public static final uef e = new uef((byte) 3);
    public static final uef f = new uef((byte) 4);
    public static final uef h = new uef((byte) 5);
    public static final uef n = new uef((byte) 6);
    public static final uef r = new uef((byte) 7);
    public static final uef s = new uef((byte) 8);
    public static final uef w = new uef((byte) 9);
    public static final uef x = new uef((byte) 10);
    public static final uef y = new uef((byte) 11);
    public static final uef E = new uef((byte) 12);

    public uef(byte b2) {
        this.a = b2;
    }

    public static String B0(mk5 mk5Var) {
        String str = mk5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) mk5Var.a().get("alt");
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

    public static synchronized void D0() {
        synchronized (uef.class) {
            if (b == null) {
                b = new uef((byte) 0);
            }
        }
    }

    public static String x0() {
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

    public static afa z0(o8f o8fVar) {
        return new afa(System.currentTimeMillis() + 3600000, new g30(8), new j00(true, false, false), 10.0d, 1.2d, 60);
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override
    public final r2a D() {
        return new qc0(-9223372036854775807L);
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final nh8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final int V() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        edf edfVar = (edf) obj;
        try {
            int i = edfVar.i();
            byte[] bArr = new byte[i];
            mnf mnfVar = new mnf(i, bArr);
            ypf a = vpf.c.a(edf.class);
            fge fgeVar = mnfVar.a;
            fge fgeVar2 = fgeVar;
            if (fgeVar == null) {
                ?? obj2 = new Object();
                Charset charset = jof.a;
                obj2.a = mnfVar;
                mnfVar.a = obj2;
                fgeVar2 = obj2;
            }
            a.e(edfVar, fgeVar2);
            if (i - mnfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            fhc.g(uv6.o("Serializing ", edfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 1:
                Object h2 = km2Var.h(new y39(ok0.class, Executor.class));
                h2.getClass();
                return new a64((Executor) h2);
            case 2:
            default:
                return new qwd((q2e) km2Var.a(q2e.class), (b64) km2Var.a(b64.class));
            case 3:
                return new r2e((ui7) km2Var.a(ui7.class));
        }
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final t73 createDataSource() {
        return new sf0(false);
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final v5c e0(int i, int i2) {
        return new cp3();
    }

    @Override
    public final List f(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (pq2 pq2Var : componentRegistrar.getComponents()) {
            String str = pq2Var.a;
            if (str != null) {
                x72 x72Var = new x72(str, pq2Var, (byte) 9);
                Set set = pq2Var.b;
                Set set2 = pq2Var.c;
                byte b2 = pq2Var.d;
                boolean z = pq2Var.e;
                pq2Var = new pq2(str, set, set2, b2, z ? 1 : 0, x72Var, pq2Var.g);
            }
            arrayList.add(pq2Var);
        }
        return arrayList;
    }

    @Override
    public final byte[] g(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i0(fl1 fl1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override
    public final zpb l2() {
        return null;
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final long p(ob3 ob3Var) {
        return -1L;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                wd6.i(jl9.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
                return;
            }
            int remaining = shortBuffer.remaining() / i3;
            int ceil = (int) Math.ceil((i2 / i) * remaining);
            int i4 = remaining - ceil;
            float f2 = ceil;
            float f3 = f2 / f2;
            float f4 = i4;
            float f5 = f4 / f4;
            while (ceil > 0 && i4 > 0) {
                if (f3 >= f5) {
                    shortBuffer2.put(shortBuffer.get());
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer.get());
                    }
                    ceil--;
                    f3 = ceil / f2;
                } else {
                    shortBuffer.position(shortBuffer.position() + i3);
                    i4--;
                    f5 = i4 / f4;
                }
            }
            return;
        }
        wd6.i("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final afa v0(o8f o8fVar, JSONObject jSONObject) {
        return z0(o8fVar);
    }

    @Override
    public final e w() {
        return null;
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void I(long j) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J(fl1 fl1Var) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void X(fl1 fl1Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void a1(fc2 fc2Var) {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void e2(fc2 fc2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j(fl1 fl1Var) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void m0(r2a r2aVar) {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
    }

    @Override
    public final void o(fl1 fl1Var) {
    }

    @Override
    public final void p0(long j) {
    }

    @Override
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void B(fl1 fl1Var, int i) {
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l(fl1 fl1Var, String str) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void f0(fl1 fl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n(fl1 fl1Var, int i, int i2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r(fl1 fl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void y(fl1 fl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
