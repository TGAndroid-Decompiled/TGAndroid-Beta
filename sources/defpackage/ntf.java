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
public final class ntf implements kv2, iq9, pmc, p95, zn0, q95, sxb, jy3, g07, tf4, wf2, tba, y68, ao1 {
    public static ntf J;
    public static ntf b;
    public final byte a;
    public static final ntf c = new ntf((byte) 1);
    public static final ntf d = new ntf((byte) 2);
    public static final ntf e = new ntf((byte) 3);
    public static final ntf f = new ntf((byte) 4);
    public static final ntf h = new ntf((byte) 5);
    public static final ntf n = new ntf((byte) 6);
    public static final ntf r = new ntf((byte) 7);
    public static final ntf s = new ntf((byte) 8);
    public static final ntf w = new ntf((byte) 9);
    public static final ntf x = new ntf((byte) 10);
    public static final ntf y = new ntf((byte) 11);
    public static final ntf H = new ntf((byte) 12);
    public static final ntf I = new ntf((byte) 13);

    public ntf(byte b2) {
        this.a = b2;
    }

    public static String L1(qu5 qu5Var) {
        String str = qu5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) qu5Var.a().get("alt");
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

    public static synchronized void N1() {
        synchronized (ntf.class) {
            if (b == null) {
                b = new ntf((byte) 0);
            }
        }
    }

    public static String j1() {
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
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int A1() {
        return 0;
    }

    @Override
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int D0(gx4 gx4Var) {
        if (gx4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final int E0() {
        return 0;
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
    public final void J() {
        byte b2 = this.a;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final uxb M(gx4 gx4Var) {
        String str = gx4Var.t;
        List list = gx4Var.w;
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
                    return new ov2(list);
                case 1:
                    return new qqa((byte) 13);
                case 2:
                    return new sp4((byte) 22);
                case 3:
                    return new t7b((byte) 9);
                case 4:
                    return new mrc(list);
                case 5:
                    return new k8b(list);
                case 6:
                    return new e9d(list);
                case 7:
                    return new hxb();
                case '\b':
                    return new mqc();
            }
        }
        to6.k(y50.i("Unsupported MIME type: ", str));
        return null;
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
    public final void T0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final int V0(gx4 gx4Var) {
        String str = gx4Var.t;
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
        to6.k(y50.i("Unsupported MIME type: ", str));
        return 0;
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
    public final boolean X0(do1 do1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final void Y(s95 s95Var) {
        byte b2 = this.a;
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
    public final boolean a1() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ng4[] ng4VarArr;
        zee zeeVar = (zee) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        pc6 pc6Var = new pc6(Long.MAX_VALUE, 0, false, null, null);
        cef cefVar = zeeVar.B;
        ng4 ng4Var = null;
        if (cefVar == null) {
            ng4VarArr = null;
        } else {
            ng4VarArr = cefVar.b;
        }
        if (ng4VarArr != null) {
            int length = ng4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ng4 ng4Var2 = ng4VarArr[i];
                if ("get_last_location_with_request".equals(ng4Var2.a)) {
                    ng4Var = ng4Var2;
                    break;
                }
                i++;
            }
            if (ng4Var != null && ng4Var.b() >= 1) {
                duf dufVar = (duf) zeeVar.k();
                qbe qbeVar = new qbe(taskCompletionSource, (byte) 0);
                Parcel R = dufVar.R();
                int i2 = z7e.a;
                R.writeInt(1);
                pc6Var.writeToParcel(R, 0);
                z7e.c(R, qbeVar);
                dufVar.V(R, 82);
                return;
            }
        }
        duf dufVar2 = (duf) zeeVar.k();
        Parcel R2 = dufVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                dufVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) z7e.a(obtain, Location.CREATOR));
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
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final iga e0() {
        return new kf0(-9223372036854775807L);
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
        byte b2 = this.a;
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
    public final dy3 g(gy3 gy3Var, gx4 gx4Var) {
        if (gx4Var.x == null) {
            return null;
        }
        return new tb4(new cy3(6001, new Exception()));
    }

    @Override
    public final iy3 h(gy3 gy3Var, gx4 gx4Var) {
        return iy3.t;
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    public final hmf h1(gx4 gx4Var) {
        String str = gx4Var.t;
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
                    return new st((byte) 0);
                case 1:
                    return new yx5();
                case 2:
                    return new dy5(null);
                case 3:
                    return new st((byte) 1);
                case 4:
                    return new o7b();
            }
        }
        to6.k(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final float k1() {
        return 0.0f;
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
    public final llc m1(int i, int i2) {
        return new jv3();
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
    public final boolean t(gx4 gx4Var) {
        switch (this.a) {
            case 2:
                String str = gx4Var.t;
                if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
                    return true;
                }
                return false;
            default:
                String str2 = gx4Var.t;
                if (Objects.equals(str2, "text/x-ssa") || Objects.equals(str2, "text/vtt") || Objects.equals(str2, "application/x-mp4-vtt") || Objects.equals(str2, "application/x-subrip") || Objects.equals(str2, "application/x-quicktime-tx3g") || Objects.equals(str2, "application/pgs") || Objects.equals(str2, "application/vobsub") || Objects.equals(str2, "application/dvbsubs") || Objects.equals(str2, "application/ttml+xml")) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final long u(vg3 vg3Var) {
        return -1L;
    }

    @Override
    public final boolean u0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override
    public final int v0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final Object w(pq2 pq2Var) {
        Object g = pq2Var.g(new eh9(ig0.class, Executor.class));
        g.getClass();
        return new pc4((Executor) g);
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final e x() {
        return null;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    private final void E1() {
    }

    private final void J1() {
    }

    private final void u1() {
    }

    private final void v1() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void Z() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void w1() {
    }

    private final void C1(s95 s95Var) {
    }

    private final void y1(s95 s95Var) {
    }

    @Override
    public final void A0(do1 do1Var) {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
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
    public final void Z0(long j) {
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
    public final void l(do1 do1Var) {
    }

    @Override
    public final void p0(long j) {
    }

    @Override
    public final void r(do1 do1Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void t0(do1 do1Var) {
    }

    @Override
    public final void y0(do1 do1Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void z1(iga igaVar) {
    }

    @Override
    public final void G0(s95 s95Var, long j) {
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
    public final void L(do1 do1Var, int i) {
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
    public final void g0(Looper looper, jw8 jw8Var) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n(do1 do1Var, String str) {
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
    public final void C0(yd2 yd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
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
    public final void M0(do1 do1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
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
    public final void p(do1 do1Var, int i, int i2) {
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
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void K(do1 do1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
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
