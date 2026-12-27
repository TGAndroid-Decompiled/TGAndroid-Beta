package defpackage;

import android.graphics.RectF;
import android.location.Location;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import android.util.Base64;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class ceh implements ev2, cr9, b7e, l95, wn0, m95, syb, fy3, n07, of4, pf2, lca, q78, wn1 {
    public static ceh J;
    public static ceh b;
    public final byte a;
    public static final ceh c = new ceh((byte) 1);
    public static final ceh d = new ceh((byte) 2);
    public static final ceh e = new ceh((byte) 3);
    public static final ceh f = new ceh((byte) 4);
    public static final ceh h = new ceh((byte) 5);
    public static final ceh n = new ceh((byte) 6);
    public static final ceh r = new ceh((byte) 7);
    public static final ceh s = new ceh((byte) 8);
    public static final ceh w = new ceh((byte) 9);
    public static final ceh x = new ceh((byte) 10);
    public static final ceh y = new ceh((byte) 11);
    public static final ceh H = new ceh((byte) 12);
    public static final ceh I = new ceh((byte) 13);

    public ceh(byte b2) {
        this.a = b2;
    }

    public static String G1(lu5 lu5Var) {
        String str = lu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) lu5Var.a().get("alt");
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

    public static synchronized void I1() {
        synchronized (ceh.class) {
            if (b == null) {
                b = new ceh((byte) 0);
            }
        }
    }

    public static String e1() {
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

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final void C() {
        byte b2 = this.a;
    }

    @Override
    public final int C0(cx4 cx4Var) {
        if (cx4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final z5e E0(int i, int i2) {
        return new fv3();
    }

    @Override
    public final int E1() {
        return 0;
    }

    @Override
    public final int G0() {
        return 0;
    }

    @Override
    public final aha I() {
        return new if0(-9223372036854775807L);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void M(o95 o95Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final void N0() {
        byte b2 = this.a;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final int V0(cx4 cx4Var) {
        String str = cx4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                    return 1;
                case 6:
                    return 2;
                case 7:
                case '\b':
                    return 1;
            }
        }
        po6.j(w50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final uyb Y(cx4 cx4Var) {
        String str = cx4Var.t;
        List list = cx4Var.w;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new iv2(list);
                case 1:
                    return new t5f((byte) 13);
                case 2:
                    return new zo4((byte) 20);
                case 3:
                    return new l8b((byte) 9);
                case 4:
                    return new zbe(list);
                case 5:
                    return new c9b(list);
                case 6:
                    return new wte(list);
                case 7:
                    return new gyb();
                case '\b':
                    return new zae();
            }
        }
        po6.j(w50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean Y0(zn1 zn1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ig4[] ig4VarArr;
        ozf ozfVar = (ozf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        kc6 kc6Var = new kc6(Long.MAX_VALUE, 0, false, null, null);
        ryg rygVar = ozfVar.B;
        ig4 ig4Var = null;
        if (rygVar == null) {
            ig4VarArr = null;
        } else {
            ig4VarArr = rygVar.b;
        }
        if (ig4VarArr != null) {
            int length = ig4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ig4 ig4Var2 = ig4VarArr[i];
                if ("get_last_location_with_request".equals(ig4Var2.a)) {
                    ig4Var = ig4Var2;
                    break;
                }
                i++;
            }
            if (ig4Var != null && ig4Var.b() >= 1) {
                teh tehVar = (teh) ozfVar.k();
                gwf gwfVar = new gwf(taskCompletionSource, (byte) 0);
                Parcel R = tehVar.R();
                int i2 = psf.a;
                R.writeInt(1);
                kc6Var.writeToParcel(R, 0);
                psf.c(R, gwfVar);
                tehVar.V(R, 82);
                return;
            }
        }
        teh tehVar2 = (teh) ozfVar.k();
        Parcel R2 = tehVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                tehVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) psf.a(obtain, Location.CREATOR));
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final b7h d1(cx4 cx4Var) {
        String str = cx4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new qt((byte) 0);
                case 1:
                    return new tx5();
                case 2:
                    return new yx5(null);
                case 3:
                    return new qt((byte) 1);
                case 4:
                    return new g8b();
            }
        }
        po6.j(w50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final zx3 f(cy3 cy3Var, cx4 cx4Var) {
        if (cx4Var.x == null) {
            return null;
        }
        return new pb4(new yx3(6001, new Exception()));
    }

    @Override
    public final ey3 g(cy3 cy3Var, cx4 cx4Var) {
        return ey3.t;
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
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
    public final boolean j0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final float o1() {
        return 0.0f;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final long s(pg3 pg3Var) {
        return -1L;
    }

    @Override
    public final int s0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final boolean t(cx4 cx4Var) {
        switch (this.a) {
            case 2:
                String str = cx4Var.t;
                if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
                    return true;
                }
                return false;
            default:
                String str2 = cx4Var.t;
                if (Objects.equals(str2, "text/x-ssa") || Objects.equals(str2, "text/vtt") || Objects.equals(str2, "application/x-mp4-vtt") || Objects.equals(str2, "application/x-subrip") || Objects.equals(str2, "application/x-quicktime-tx3g") || Objects.equals(str2, "application/pgs") || Objects.equals(str2, "application/vobsub") || Objects.equals(str2, "application/dvbsubs") || Objects.equals(str2, "application/ttml+xml")) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final Object x(jq2 jq2Var) {
        Object g = jq2Var.g(new yh9(fg0.class, Executor.class));
        g.getClass();
        return new kc4((Executor) g);
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final e y() {
        return null;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final int z0() {
        return 0;
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void n1() {
    }

    private final void q1() {
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void release() {
    }

    private final void t1(o95 o95Var) {
    }

    private final void z1(o95 o95Var) {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void F0(aha ahaVar) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void a1(long j) {
    }

    @Override
    public final void c0(long j) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void h0(zn1 zn1Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void k(zn1 zn1Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void p(zn1 zn1Var) {
    }

    @Override
    public final void w0(zn1 zn1Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void x0(zn1 zn1Var) {
    }

    @Override
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void G(zn1 zn1Var, int i) {
    }

    @Override
    public final void H0(o95 o95Var, long j) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N(Looper looper, ex8 ex8Var) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void m(zn1 zn1Var, String str) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void A0(rd2 rd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void X0(zn1 zn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void o(zn1 zn1Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void D(zn1 zn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
