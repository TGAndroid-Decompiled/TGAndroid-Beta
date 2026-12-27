package defpackage;

import android.graphics.RectF;
import android.media.MediaDrmException;
import android.text.style.CharacterStyle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ihh implements ev2, w63, cr9, b7e, nbg, m95, wn0, SuccessContinuation, bd4, mlb, lle, uaf, q9b, pf2, za8 {
    public static ihh b;
    public final byte a;
    public static final ihh c = new ihh((byte) 1);
    public static final ihh d = new ihh((byte) 2);
    public static final ihh e = new ihh((byte) 3);
    public static final ihh f = new ihh((byte) 4);
    public static final ihh h = new ihh((byte) 5);
    public static final ihh n = new ihh((byte) 6);
    public static final ihh r = new ihh((byte) 7);
    public static final ihh s = new ihh((byte) 8);
    public static final ihh w = new ihh((byte) 9);
    public static final ihh x = new ihh((byte) 10);
    public static final ihh y = new ihh((byte) 11);
    public static final ihh H = new ihh((byte) 12);
    public static final ihh I = new ihh((byte) 13);

    public ihh(byte b2) {
        this.a = b2;
    }

    public static jm0 G(byte[][] bArr, int i) {
        if (i >= 0) {
            long j = i << 1;
            long length = bArr[0].length + j;
            long length2 = bArr.length + j;
            if (length <= 2147483647L && length2 <= 2147483647L) {
                int i2 = (int) length2;
                jm0 jm0Var = new jm0((int) length, i2);
                Arrays.fill(jm0Var.d, 0);
                int i3 = (i2 - i) - 1;
                int i4 = 0;
                while (i4 < bArr.length) {
                    byte[] bArr2 = bArr[i4];
                    for (int i5 = 0; i5 < bArr[0].length; i5++) {
                        if (bArr2[i5] == 1) {
                            jm0Var.d(i5 + i, i3);
                        }
                    }
                    i4++;
                    i3--;
                }
                return jm0Var;
            }
            po6.j(ayb.i(i, "Margin too large: "));
            return null;
        }
        po6.j(ayb.i(i, "Negative margin is not allowed: "));
        return null;
    }

    public static byte[][] P3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void S3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new jxb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new jxb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static synchronized void V3() {
        synchronized (ihh.class) {
            if (b == null) {
                b = new ihh((byte) 0);
            }
        }
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void A1() {
        byte b2 = this.a;
    }

    @Override
    public final void B(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(ao aoVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean D(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void D0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final int E1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void F(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int G0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    public final void I(ia4 ia4Var) {
        ia4Var.c(bug.class, i6g.a);
        ia4Var.c(v4h.class, wig.a);
        ia4Var.c(cug.class, m6g.a);
        ia4Var.c(uug.class, x6g.a);
        ia4Var.c(iug.class, w6g.a);
        ia4Var.c(qug.class, g7g.a);
        ia4Var.c(gpg.class, f2g.a);
        ia4Var.c(dpg.class, b2g.a);
        ia4Var.c(drg.class, i4g.a);
        ia4Var.c(m3h.class, ngg.a);
        ia4Var.c(cpg.class, v1g.a);
        ia4Var.c(uog.class, p1g.a);
        ia4Var.c(mwg.class, c9g.a);
        ia4Var.c(t7h.class, q3g.a);
        ia4Var.c(kqg.class, c4g.a);
        ia4Var.c(eqg.class, k3g.a);
        ia4Var.c(nwg.class, k9g.a);
        ia4Var.c(z2h.class, yfg.a);
        ia4Var.c(a3h.class, dgg.a);
        ia4Var.c(u2h.class, rfg.a);
        ia4Var.c(lvg.class, i8g.a);
        ia4Var.c(o7h.class, uxf.a);
        ia4Var.c(tvg.class, n8g.a);
        ia4Var.c(vwg.class, p9g.a);
        ia4Var.c(jxg.class, aag.a);
        ia4Var.c(bxg.class, y9g.a);
        ia4Var.c(axg.class, q9g.a);
        ia4Var.c(g0h.class, rbg.a);
        ia4Var.c(h0h.class, wbg.a);
        ia4Var.c(u0h.class, icg.a);
        ia4Var.c(q0h.class, ccg.a);
        ia4Var.c(kvg.class, e8g.a);
        ia4Var.c(v0h.class, ncg.a);
        ia4Var.c(f1h.class, udg.a);
        ia4Var.c(k1h.class, zdg.a);
        ia4Var.c(l1h.class, jeg.a);
        ia4Var.c(l2h.class, ffg.a);
        ia4Var.c(k2h.class, lfg.a);
        ia4Var.c(b0h.class, gag.a);
        ia4Var.c(gsg.class, x5g.a);
        ia4Var.c(bzg.class, cbg.a);
        ia4Var.c(yxg.class, vag.a);
        ia4Var.c(rzg.class, ibg.a);
        ia4Var.c(h3h.class, igg.a);
        ia4Var.c(h5h.class, sjg.a);
        ia4Var.c(ulg.class, syf.a);
        ia4Var.c(hlg.class, iyf.a);
        ia4Var.c(blg.class, dyf.a);
        ia4Var.c(mlg.class, nyf.a);
        ia4Var.c(fmg.class, vzf.a);
        ia4Var.c(zlg.class, pzf.a);
        ia4Var.c(lmg.class, zzf.a);
        ia4Var.c(wmg.class, h0g.a);
        ia4Var.c(bng.class, m0g.a);
        ia4Var.c(fng.class, q0g.a);
        ia4Var.c(png.class, w0g.a);
        ia4Var.c(iqf.class, cxf.a);
        ia4Var.c(uqf.class, kxf.a);
        ia4Var.c(nqf.class, ixf.a);
        ia4Var.c(nrg.class, l5g.a);
        ia4Var.c(lpg.class, m2g.a);
        ia4Var.c(fmf.class, drf.a);
        ia4Var.c(xlf.class, irf.a);
        ia4Var.c(spg.class, x2g.a);
        ia4Var.c(qmf.class, nrf.a);
        ia4Var.c(lmf.class, srf.a);
        ia4Var.c(gof.class, wtf.a);
        ia4Var.c(aof.class, cuf.a);
        ia4Var.c(zmf.class, wrf.a);
        ia4Var.c(umf.class, csf.a);
        ia4Var.c(rof.class, guf.a);
        ia4Var.c(jof.class, muf.a);
        ia4Var.c(yof.class, vuf.a);
        ia4Var.c(wof.class, zuf.a);
        ia4Var.c(fqf.class, qwf.a);
        ia4Var.c(cqf.class, wwf.a);
        ia4Var.c(jpf.class, fvf.a);
        ia4Var.c(dpf.class, nvf.a);
        ia4Var.c(qpf.class, vvf.a);
        ia4Var.c(npf.class, bwf.a);
        ia4Var.c(t6h.class, ghg.a);
        ia4Var.c(p5h.class, q2g.a);
        ia4Var.c(g6h.class, z7g.a);
        ia4Var.c(c6h.class, u7g.a);
        ia4Var.c(t5h.class, v3g.a);
        ia4Var.c(p6h.class, ygg.a);
        ia4Var.c(h6h.class, sgg.a);
        ia4Var.c(u6h.class, lhg.a);
        ia4Var.c(u5h.class, m4g.a);
        ia4Var.c(g7h.class, bkg.a);
        ia4Var.c(f7h.class, hkg.a);
        ia4Var.c(b7h.class, akg.a);
        ia4Var.c(n3h.class, dig.a);
        ia4Var.c(irg.class, t4g.a);
        ia4Var.c(osg.class, e6g.a);
        ia4Var.c(wkg.class, zxf.a);
        ia4Var.c(pqg.class, h4g.a);
        ia4Var.c(srg.class, r5g.a);
        ia4Var.c(ypg.class, d3g.a);
        ia4Var.c(evg.class, p7g.a);
        ia4Var.c(vug.class, l7g.a);
        ia4Var.c(rlf.class, arf.a);
        ia4Var.c(w4h.class, cjg.a);
        ia4Var.c(g5h.class, ojg.a);
        ia4Var.c(d5h.class, hjg.a);
        ia4Var.c(qkg.class, oxf.a);
        ia4Var.c(oog.class, i1g.a);
        ia4Var.c(hog.class, c1g.a);
        ia4Var.c(qng.class, b1g.a);
        ia4Var.c(yvg.class, r8g.a);
        ia4Var.c(hwg.class, y8g.a);
        ia4Var.c(zvg.class, x8g.a);
        ia4Var.c(wnf.class, jtf.a);
        ia4Var.c(rnf.class, ptf.a);
        ia4Var.c(u1h.class, keg.a);
        ia4Var.c(f2h.class, zeg.a);
        ia4Var.c(y1h.class, oeg.a);
        ia4Var.c(z1h.class, yeg.a);
        ia4Var.c(ypf.class, hwf.a);
        ia4Var.c(tpf.class, nwf.a);
        ia4Var.c(i4h.class, qig.a);
        ia4Var.c(e4h.class, kig.a);
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final void J1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final float K0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final yu8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void P(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final by1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        lr6 lr6Var = yqf.H;
        zif zifVar = (zif) ((eth) obj).k();
        zifVar.W(zifVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final ad4 c() {
        throw new IllegalStateException();
    }

    @Override
    public final void c2(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean d() {
        g70 g70Var = ord.X4;
        if (g70Var == null) {
            g70Var = new g70();
            ord.X4 = g70Var;
        }
        if (g70Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final Exception e(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = qkg.a(i2);
            }
            return new n60(str);
        }
        if (str == null) {
            str = qkg.a(i2);
        }
        return new n60(str);
    }

    @Override
    public final void e0(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final p05 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.jm0 h0(java.lang.String r30, defpackage.th0 r31, java.util.EnumMap r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ihh.h0(java.lang.String, th0, java.util.EnumMap):jm0");
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void i0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j() {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        byte b2 = this.a;
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final int l() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final rpd l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(boolean z, float[] fArr) {
        g70 g70Var = ord.X4;
        if (g70Var == null) {
            g70Var = new g70();
            ord.X4 = g70Var;
        }
        g70Var.d(z, fArr);
    }

    @Override
    public final int m0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void m1(sh7 sh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        if (i3 < stackTraceElementArr.length) {
            return stackTraceElementArr3;
        }
        return stackTraceElementArr;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float o1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int p1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void q0() {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] t(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void v(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void w(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void w1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                Object g = jq2Var.g(new yh9(jg6.class, Executor.class));
                g.getClass();
                return new kc4((Executor) g);
            default:
                return new h5g((bu7) jq2Var.a(bu7.class));
        }
    }

    @Override
    public final boolean x1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final zc4 y(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
        byte b2 = this.a;
    }

    @Override
    public final int z() {
        return 1;
    }

    @Override
    public final int z0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final Object zza() {
        lr6 lr6Var = fth.n;
        lr6 lr6Var2 = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        g4h.h(hg1Var);
        g4h.e("Must be called from the main thread.");
        return hg1Var.e.a;
    }

    private final void C0() {
    }

    private final void E0() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void N3() {
    }

    private final void O3() {
    }

    private final void T3() {
    }

    private final void U3() {
    }

    private final void X2() {
    }

    private final void Y2() {
    }

    private final void c0() {
    }

    private final void j0() {
    }

    private final void x2() {
    }

    private final void y2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void release() {
    }

    private final void A0(wf2 wf2Var) {
    }

    private final void C1(sh7 sh7Var) {
    }

    private final void D1(wf2 wf2Var) {
    }

    private final void F0(wf2 wf2Var) {
    }

    private final void G1(wf2 wf2Var) {
    }

    private final void H2(wf2 wf2Var) {
    }

    private final void I2(wf2 wf2Var) {
    }

    private final void L3(int i) {
    }

    private final void M3(int i) {
    }

    private final void N0(wf2 wf2Var) {
    }

    private final void N2(wf2 wf2Var) {
    }

    private final void O1(wf2 wf2Var) {
    }

    private final void O2(wf2 wf2Var) {
    }

    private final void P2(wf2 wf2Var) {
    }

    private final void Q1(wf2 wf2Var) {
    }

    private final void Q2(wf2 wf2Var) {
    }

    private final void Q3(vh7 vh7Var) {
    }

    private final void R2(wf2 wf2Var) {
    }

    private final void R3(vh7 vh7Var) {
    }

    private final void S2(wf2 wf2Var) {
    }

    private final void V2(wf2 wf2Var) {
    }

    private final void W2(wf2 wf2Var) {
    }

    private final void X1(wf2 wf2Var) {
    }

    private final void Y0(wf2 wf2Var) {
    }

    private final void Z1(wf2 wf2Var) {
    }

    private final void a1(wf2 wf2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void l3(wf2 wf2Var) {
    }

    private final void m3(wf2 wf2Var) {
    }

    private final void p2(wf2 wf2Var) {
    }

    private final void p3(wf2 wf2Var) {
    }

    private final void q1(wf2 wf2Var) {
    }

    private final void q2(wf2 wf2Var) {
    }

    private final void q3(wf2 wf2Var) {
    }

    private final void r2(wf2 wf2Var) {
    }

    private final void r3(vh7 vh7Var) {
    }

    private final void s0(wf2 wf2Var) {
    }

    private final void s2(wf2 wf2Var) {
    }

    private final void s3(vh7 vh7Var) {
    }

    private final void t1(wf2 wf2Var) {
    }

    private final void t3(wf2 wf2Var) {
    }

    private final void u3(wf2 wf2Var) {
    }

    private final void w0(wf2 wf2Var) {
    }

    private final void x0(wf2 wf2Var) {
    }

    private final void x3(wf2 wf2Var) {
    }

    private final void y3(wf2 wf2Var) {
    }

    private final void z1(sh7 sh7Var) {
    }

    @Override
    public final void p(byte[] bArr) {
    }

    @Override
    public final void s(mgf mgfVar) {
    }

    private final void B3(wf2 wf2Var, boolean z) {
    }

    private final void D3(wf2 wf2Var, boolean z) {
    }

    private final void F3(wf2 wf2Var, boolean z) {
    }

    private final void I1(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void N1(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void R1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void V0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Y(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void f2(wf2 wf2Var, int i) {
    }

    private final void g2(wf2 wf2Var, int i) {
    }

    private final void h3(wf2 wf2Var, long j) {
    }

    private final void i3(wf2 wf2Var, long j) {
    }

    private final void n2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(wf2 wf2Var, int i) {
    }

    private final void v3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void w2(wf2 wf2Var, int i) {
    }

    private final void w3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void z3(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void C(byte[] bArr, ex8 ex8Var) {
    }

    @Override
    public final void H0(o95 o95Var, long j) {
    }

    private final void A2(wf2 wf2Var, float f2, float f3) {
    }

    private final void A3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void C3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void E3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void G3(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void L2(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M(wf2 wf2Var, float f2, float f3) {
    }

    private final void M2(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N(wf2 wf2Var, float f2, float f3) {
    }

    private final void T2(wf2 wf2Var, float f2, float f3) {
    }

    private final void U2(wf2 wf2Var, float f2, float f3) {
    }

    private final void Z2(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a2(wf2 wf2Var, int i, int i2) {
    }

    private final void a3(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b2(wf2 wf2Var, int i, int i2) {
    }

    private final void e1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void n1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void n3(wf2 wf2Var, float f2, float f3) {
    }

    private final void o3(wf2 wf2Var, float f2, float f3) {
    }

    private final void z2(wf2 wf2Var, float f2, float f3) {
    }

    private final void B2(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void u2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void D2(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void c1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void d1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
