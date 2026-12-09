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
public final class kjf implements ts2, ewa, kbc, v61, us2, l9a, yja, x40, o93, qs6, oa4, pd2, m2a, ez7, mm1 {
    public static kjf F;
    public static kjf b;
    public final byte a;
    public static final kjf c = new kjf((byte) 1);
    public static final kjf d = new kjf((byte) 2);
    public static final kjf e = new kjf((byte) 3);
    public static final kjf f = new kjf((byte) 4);
    public static final kjf h = new kjf((byte) 5);
    public static final kjf n = new kjf((byte) 6);
    public static final kjf r = new kjf((byte) 7);
    public static final kjf s = new kjf((byte) 8);
    public static final kjf w = new kjf((byte) 9);
    public static final kjf x = new kjf((byte) 10);
    public static final kjf y = new kjf((byte) 11);
    public static final kjf E = new kjf((byte) 12);

    public kjf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A0() {
        synchronized (kjf.class) {
            if (b == null) {
                b = new kjf((byte) 0);
            }
        }
    }

    public static String p0() {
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

    public static hja t0(edf edfVar) {
        return new hja(System.currentTimeMillis() + 3600000, new o40(8), new s10(true, false, false), 10.0d, 1.2d, 60);
    }

    public static String v0(wn5 wn5Var) {
        String str = wn5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) wn5Var.a().get("alt");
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
    public final w6a C() {
        return new yd0(-9223372036854775807L);
    }

    @Override
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final em8 K1() {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override
    public final tw1 R() {
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override
    public final int U() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Object apply(Object obj) {
        vhf vhfVar = (vhf) obj;
        try {
            int i = vhfVar.i();
            byte[] bArr = new byte[i];
            csf csfVar = new csf(i, bArr);
            ouf a = luf.c.a(vhf.class);
            ehd ehdVar = csfVar.a;
            if (ehdVar == null) {
                ehdVar = new ehd(csfVar);
            }
            a.c(vhfVar, ehdVar);
            if (i - csfVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            ffc.g(bh4.y("Serializing ", vhfVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0(pm1 pm1Var, float f2, float f3) {
        return false;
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
    public final q93 createDataSource() {
        return new ah0(false);
    }

    @Override
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (fs2 fs2Var : componentRegistrar.getComponents()) {
            String str = fs2Var.a;
            if (str != null) {
                n92 n92Var = new n92(str, fs2Var, (byte) 9);
                Set set = fs2Var.b;
                Set set2 = fs2Var.c;
                byte b2 = fs2Var.d;
                boolean z = fs2Var.e;
                fs2Var = new fs2(str, set, set2, b2, z ? 1 : 0, n92Var, fs2Var.g);
            }
            arrayList.add(fs2Var);
        }
        return arrayList;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new r89(xl0.class, Executor.class));
                f2.getClass();
                return new y74((Executor) f2);
            case 2:
            default:
                return new g1e((g7e) ao2Var.a(g7e.class), (z74) ao2Var.a(z74.class));
            case 3:
                return new h7e((mm7) ao2Var.a(mm7.class));
        }
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final byte[] i(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final boolean j2(int i) {
        return false;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final jac m0(int i, int i2) {
        return new zq3();
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        return null;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override
    public final long o(md3 md3Var) {
        return -1L;
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                jh6.j(op9.k(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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
        jh6.j("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final boolean s(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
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
    public final e v() {
        return null;
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final hja z0(edf edfVar, JSONObject jSONObject) {
        return t0(edfVar);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void D0(vd2 vd2Var) {
    }

    @Override
    public final void F(vd2 vd2Var) {
    }

    @Override
    public final void H(long j) {
    }

    @Override
    public final void H1(vd2 vd2Var) {
    }

    @Override
    public final void I(pm1 pm1Var) {
    }

    @Override
    public final void J1(vd2 vd2Var) {
    }

    @Override
    public final void K0(vd2 vd2Var) {
    }

    @Override
    public final void O(vd2 vd2Var) {
    }

    @Override
    public final void O0(vd2 vd2Var) {
    }

    @Override
    public final void O1(vd2 vd2Var) {
    }

    @Override
    public final void Q(vd2 vd2Var) {
    }

    @Override
    public final void S(pa7 pa7Var) {
    }

    @Override
    public final void W(pm1 pm1Var) {
    }

    @Override
    public final void W0(vd2 vd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(vd2 vd2Var) {
    }

    @Override
    public final void c1(vd2 vd2Var) {
    }

    @Override
    public final void d0(pa7 pa7Var) {
    }

    @Override
    public final void f0(long j) {
    }

    @Override
    public final void f2(vd2 vd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h(pm1 pm1Var) {
    }

    @Override
    public final void j0(vd2 vd2Var) {
    }

    @Override
    public final void j1(vd2 vd2Var) {
    }

    @Override
    public final void k(vd2 vd2Var) {
    }

    @Override
    public final void n(pm1 pm1Var) {
    }

    @Override
    public final void n2(vd2 vd2Var) {
    }

    @Override
    public final void p1(ma7 ma7Var) {
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void x0(w6a w6aVar) {
    }

    @Override
    public final void x1(vd2 vd2Var) {
    }

    @Override
    public final void z(vd2 vd2Var) {
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override
    public final void B(pm1 pm1Var, int i) {
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override
    public final void j(pm1 pm1Var, String str) {
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void a0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void b2(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void i1(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l(pm1 pm1Var, int i, int i2) {
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override
    public final void p(pm1 pm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void u(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void x(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
