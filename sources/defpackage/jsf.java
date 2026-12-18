package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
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
public final class jsf implements ju2, qp9, tlc, i85, zm0, j85, wwb, dx3, kz6, re4, ve2, fba, g68, en1 {
    public static jsf J;
    public static jsf b;
    public final byte a;
    public static final jsf c = new jsf((byte) 1);
    public static final jsf d = new jsf((byte) 2);
    public static final jsf e = new jsf((byte) 3);
    public static final jsf f = new jsf((byte) 4);
    public static final jsf h = new jsf((byte) 5);
    public static final jsf n = new jsf((byte) 6);
    public static final jsf r = new jsf((byte) 7);
    public static final jsf s = new jsf((byte) 8);
    public static final jsf w = new jsf((byte) 9);
    public static final jsf x = new jsf((byte) 10);
    public static final jsf y = new jsf((byte) 11);
    public static final jsf H = new jsf((byte) 12);
    public static final jsf I = new jsf((byte) 13);

    public jsf(byte b2) {
        this.a = b2;
    }

    public static String A1() {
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

    public static String Z1(nt5 nt5Var) {
        String str = nt5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) nt5Var.a().get("alt");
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

    public static synchronized void g2() {
        synchronized (jsf.class) {
            if (b == null) {
                b = new jsf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int A0() {
        return MediaCodecList.getCodecCount();
    }

    @Override
    public final e B() {
        return null;
    }

    @Override
    public final int C1() {
        return 0;
    }

    @Override
    public final void G() {
        byte b2 = this.a;
    }

    @Override
    public final int G0() {
        return 0;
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
    public final rkc I1(int i, int i2) {
        return new eu3();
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
    public final ywb M(ew4 ew4Var) {
        char c2;
        String str = ew4Var.t;
        List list = ew4Var.w;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    ?? obj = new Object();
                    jd8 jd8Var = new jd8((byte[]) list.get(0));
                    int H2 = jd8Var.H();
                    int H3 = jd8Var.H();
                    Paint paint = new Paint();
                    obj.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    obj.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    obj.c = new Canvas();
                    obj.d = new vx3(719, 575, 0, 719, 0, 575);
                    obj.e = new ux3(0, new int[]{0, -1, -16777216, -8421505}, nu2.h(), nu2.j());
                    obj.f = new ay3(H2, H3);
                    return obj;
                case 1:
                    return new zpa((byte) 13);
                case 2:
                    return new br4((byte) 19);
                case 3:
                    return new iga((byte) 12);
                case 4:
                    return new nqc(list);
                case 5:
                    return new m7b(list);
                case 6:
                    return new e8d(list);
                case 7:
                    return new lwb();
                case '\b':
                    return new qpc();
            }
        }
        nn6.k(y40.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final sfa N() {
        return new ke0(-9223372036854775807L);
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final void O0() {
        byte b2 = this.a;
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
    public final int X0(ew4 ew4Var) {
        if (ew4Var.x != null) {
            return 1;
        }
        return 0;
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
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        lf4[] lf4VarArr;
        rde rdeVar = (rde) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        jb6 jb6Var = new jb6(Long.MAX_VALUE, 0, false, null, null);
        ycf ycfVar = rdeVar.B;
        lf4 lf4Var = null;
        if (ycfVar == null) {
            lf4VarArr = null;
        } else {
            lf4VarArr = ycfVar.b;
        }
        if (lf4VarArr != null) {
            int length = lf4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                lf4 lf4Var2 = lf4VarArr[i];
                if ("get_last_location_with_request".equals(lf4Var2.a)) {
                    lf4Var = lf4Var2;
                    break;
                }
                i++;
            }
            if (lf4Var != null && lf4Var.b() >= 1) {
                zsf zsfVar = (zsf) rdeVar.k();
                jae jaeVar = new jae(taskCompletionSource, (byte) 0);
                Parcel R = zsfVar.R();
                int i2 = t6e.a;
                R.writeInt(1);
                jb6Var.writeToParcel(R, 0);
                t6e.c(R, jaeVar);
                zsfVar.V(R, 82);
                return;
            }
        }
        zsf zsfVar2 = (zsf) rdeVar.k();
        Parcel R2 = zsfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                zsfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) t6e.a(obtain, Location.CREATOR));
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
    public final int b1(ew4 ew4Var) {
        String str = ew4Var.t;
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
        nn6.k(y40.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean b2(int i) {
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
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final MediaCodecInfo e(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override
    public final boolean e1(hn1 hn1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final xw3 f(ax3 ax3Var, ew4 ew4Var) {
        if (ew4Var.x == null) {
            return null;
        }
        return new oa4(new ww3(6001, new Exception()));
    }

    @Override
    public final cx3 g(ax3 ax3Var, ew4 ew4Var) {
        return cx3.t;
    }

    @Override
    public final void g0(l85 l85Var) {
        byte b2 = this.a;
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
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final int j() {
        return 0;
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
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final float n1() {
        return 0.0f;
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
    public final boolean s(ew4 ew4Var) {
        switch (this.a) {
            case 2:
                String str = ew4Var.t;
                if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
                    return true;
                }
                return false;
            default:
                String str2 = ew4Var.t;
                if (Objects.equals(str2, "text/x-ssa") || Objects.equals(str2, "text/vtt") || Objects.equals(str2, "application/x-mp4-vtt") || Objects.equals(str2, "application/x-subrip") || Objects.equals(str2, "application/x-quicktime-tx3g") || Objects.equals(str2, "application/pgs") || Objects.equals(str2, "application/vobsub") || Objects.equals(str2, "application/dvbsubs") || Objects.equals(str2, "application/ttml+xml")) {
                    return true;
                }
                return false;
        }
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
    public final long u(tf3 tf3Var) {
        return -1L;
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
    public final boolean w(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if ("secure-playback".equals(str) && "video/avc".equals(str2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        Object i = pp2Var.i(new kg9(if0.class, Executor.class));
        i.getClass();
        return new lb4((Executor) i);
    }

    @Override
    public final boolean x0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public final clf x1(ew4 ew4Var) {
        String str = ew4Var.t;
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
                    return new rs((byte) 0);
                case 1:
                    return new vw5();
                case 2:
                    return new ax5(null);
                case 3:
                    return new rs((byte) 1);
                case 4:
                    return new r6b();
            }
        }
        nn6.k(y40.i("Attempted to create decoder for unsupported MIME type: ", str));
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

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    private final void B1() {
    }

    private final void F1() {
    }

    private final void T1() {
    }

    private final void V1() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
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
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void y1() {
    }

    private final void L1(l85 l85Var) {
    }

    private final void N1(l85 l85Var) {
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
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
    public final void F0(hn1 hn1Var) {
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
    public final void N0(hn1 hn1Var) {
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
    public final void S1(sfa sfaVar) {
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
    public final void l(hn1 hn1Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void m1(long j) {
    }

    @Override
    public final void q(hn1 hn1Var) {
    }

    @Override
    public final void r0(long j) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void w0(hn1 hn1Var) {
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
    public final void L(hn1 hn1Var, int i) {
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
    public final void Z0(l85 l85Var, long j) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void i0(Looper looper, wv8 wv8Var) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void n(hn1 hn1Var, String str) {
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
    public final void V0(yc2 yc2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void c1(hn1 hn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void o(hn1 hn1Var, int i, int i2) {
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
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(hn1 hn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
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
