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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class twf implements kv2, c73, iq9, pmc, yqe, q95, zn0, SuccessContinuation, gd4, ukb, u0d, gqd, y8b, wf2, ga8 {
    public static twf b;
    public final byte a;
    public static final twf c = new twf((byte) 1);
    public static final twf d = new twf((byte) 2);
    public static final twf e = new twf((byte) 3);
    public static final twf f = new twf((byte) 4);
    public static final twf h = new twf((byte) 5);
    public static final twf n = new twf((byte) 6);
    public static final twf r = new twf((byte) 7);
    public static final twf s = new twf((byte) 8);
    public static final twf w = new twf((byte) 9);
    public static final twf x = new twf((byte) 10);
    public static final twf y = new twf((byte) 11);
    public static final twf H = new twf((byte) 12);
    public static final twf I = new twf((byte) 13);

    public twf(byte b2) {
        this.a = b2;
    }

    public static mm0 K(byte[][] bArr, int i) {
        int i2 = i << 1;
        mm0 mm0Var = new mm0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = mm0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (mm0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    mm0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return mm0Var;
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
            throw new swb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new swb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static synchronized void V3() {
        synchronized (twf.class) {
            if (b == null) {
                b = new twf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int A1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final int B() {
        return 1;
    }

    @Override
    public final void B0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void D1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int E0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final cu8 G1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void H1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float I0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final boolean I1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean J(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final void K0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
        byte b2 = this.a;
    }

    public final void L(ma4 ma4Var) {
        ma4Var.c(m9f.class, tle.a);
        ma4Var.c(gkf.class, hye.a);
        ma4Var.c(n9f.class, xle.a);
        ma4Var.c(faf.class, ime.a);
        ma4Var.c(t9f.class, hme.a);
        ma4Var.c(baf.class, rme.a);
        ma4Var.c(r4f.class, qhe.a);
        ma4Var.c(o4f.class, mhe.a);
        ma4Var.c(o6f.class, tje.a);
        ma4Var.c(xif.class, yve.a);
        ma4Var.c(n4f.class, ghe.a);
        ma4Var.c(f4f.class, ahe.a);
        ma4Var.c(xbf.class, noe.a);
        ma4Var.c(q1c.class, bje.a);
        ma4Var.c(v5f.class, nje.a);
        ma4Var.c(p5f.class, vie.a);
        ma4Var.c(ybf.class, voe.a);
        ma4Var.c(kif.class, jve.a);
        ma4Var.c(lif.class, ove.a);
        ma4Var.c(fif.class, cve.a);
        ma4Var.c(waf.class, tne.a);
        ma4Var.c(zmf.class, fde.a);
        ma4Var.c(ebf.class, yne.a);
        ma4Var.c(gcf.class, ape.a);
        ma4Var.c(ucf.class, lpe.a);
        ma4Var.c(mcf.class, jpe.a);
        ma4Var.c(lcf.class, bpe.a);
        ma4Var.c(rff.class, cre.a);
        ma4Var.c(sff.class, hre.a);
        ma4Var.c(fgf.class, tre.a);
        ma4Var.c(bgf.class, nre.a);
        ma4Var.c(vaf.class, pne.a);
        ma4Var.c(ggf.class, yre.a);
        ma4Var.c(qgf.class, fte.a);
        ma4Var.c(vgf.class, kte.a);
        ma4Var.c(wgf.class, ute.a);
        ma4Var.c(whf.class, que.a);
        ma4Var.c(vhf.class, wue.a);
        ma4Var.c(mff.class, rpe.a);
        ma4Var.c(r7f.class, ile.a);
        ma4Var.c(mef.class, nqe.a);
        ma4Var.c(jdf.class, gqe.a);
        ma4Var.c(cff.class, tqe.a);
        ma4Var.c(sif.class, tve.a);
        ma4Var.c(skf.class, dze.a);
        ma4Var.c(f1f.class, dee.a);
        ma4Var.c(s0f.class, tde.a);
        ma4Var.c(m0f.class, ode.a);
        ma4Var.c(x0f.class, yde.a);
        ma4Var.c(q1f.class, gfe.a);
        ma4Var.c(k1f.class, afe.a);
        ma4Var.c(w1f.class, kfe.a);
        ma4Var.c(h2f.class, sfe.a);
        ma4Var.c(m2f.class, xfe.a);
        ma4Var.c(q2f.class, bge.a);
        ma4Var.c(a3f.class, hge.a);
        ma4Var.c(s5e.class, mce.a);
        ma4Var.c(e6e.class, uce.a);
        ma4Var.c(x5e.class, sce.a);
        ma4Var.c(y6f.class, wke.a);
        ma4Var.c(w4f.class, xhe.a);
        ma4Var.c(p1e.class, n6e.a);
        ma4Var.c(h1e.class, s6e.a);
        ma4Var.c(d5f.class, iie.a);
        ma4Var.c(a2e.class, x6e.a);
        ma4Var.c(v1e.class, c7e.a);
        ma4Var.c(q3e.class, g9e.a);
        ma4Var.c(k3e.class, m9e.a);
        ma4Var.c(j2e.class, g7e.a);
        ma4Var.c(e2e.class, m7e.a);
        ma4Var.c(b4e.class, q9e.a);
        ma4Var.c(t3e.class, w9e.a);
        ma4Var.c(i4e.class, fae.a);
        ma4Var.c(g4e.class, jae.a);
        ma4Var.c(p5e.class, ace.a);
        ma4Var.c(m5e.class, gce.a);
        ma4Var.c(t4e.class, pae.a);
        ma4Var.c(n4e.class, xae.a);
        ma4Var.c(a5e.class, fbe.a);
        ma4Var.c(x4e.class, lbe.a);
        ma4Var.c(emf.class, rwe.a);
        ma4Var.c(alf.class, bie.a);
        ma4Var.c(rlf.class, kne.a);
        ma4Var.c(nlf.class, fne.a);
        ma4Var.c(elf.class, gje.a);
        ma4Var.c(zlf.class, jwe.a);
        ma4Var.c(slf.class, dwe.a);
        ma4Var.c(fmf.class, wwe.a);
        ma4Var.c(flf.class, xje.a);
        ma4Var.c(qmf.class, mze.a);
        ma4Var.c(gwb.class, sze.a);
        ma4Var.c(mmf.class, lze.a);
        ma4Var.c(yif.class, oxe.a);
        ma4Var.c(t6f.class, eke.a);
        ma4Var.c(z7f.class, ple.a);
        ma4Var.c(h0f.class, kde.a);
        ma4Var.c(a6f.class, sje.a);
        ma4Var.c(d7f.class, cle.a);
        ma4Var.c(j5f.class, oie.a);
        ma4Var.c(paf.class, ane.a);
        ma4Var.c(gaf.class, wme.a);
        ma4Var.c(b1e.class, k6e.a);
        ma4Var.c(hkf.class, nye.a);
        ma4Var.c(rkf.class, zye.a);
        ma4Var.c(okf.class, sye.a);
        ma4Var.c(b0f.class, zce.a);
        ma4Var.c(z3f.class, tge.a);
        ma4Var.c(s3f.class, nge.a);
        ma4Var.c(b3f.class, mge.a);
        ma4Var.c(jbf.class, coe.a);
        ma4Var.c(sbf.class, joe.a);
        ma4Var.c(kbf.class, ioe.a);
        ma4Var.c(g3e.class, t8e.a);
        ma4Var.c(b3e.class, z8e.a);
        ma4Var.c(fhf.class, vte.a);
        ma4Var.c(qhf.class, kue.a);
        ma4Var.c(jhf.class, zte.a);
        ma4Var.c(khf.class, jue.a);
        ma4Var.c(i5e.class, rbe.a);
        ma4Var.c(d5e.class, xbe.a);
        ma4Var.c(tjf.class, bye.a);
        ma4Var.c(pjf.class, vxe.a);
    }

    @Override
    public final void L0(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M(boolean z, float[] fArr) {
        i70 i70Var = d7c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            d7c.X4 = i70Var;
        }
        i70Var.d(z, fArr);
    }

    @Override
    public final void M1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void O(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(dg2 dg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final gy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void R0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void S(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean W() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void Z1(dg2 dg2Var, float f2, float f3) {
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
    public final void a2() {
        byte b2 = this.a;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        pr6 pr6Var = i6e.H;
        jyd jydVar = (jyd) ((o8g) obj).k();
        jydVar.W(jydVar.R(), 19);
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
    public final void b0(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void b2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final fd4 c() {
        throw new IllegalStateException();
    }

    @Override
    public final void c0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Exception d(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = b0f.a(i2);
            }
            return new p60(str);
        }
        if (str == null) {
            str = b0f.a(i2);
        }
        return new p60(str);
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean d1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        byte b2 = this.a;
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final t05 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void g2() {
        byte b2 = this.a;
    }

    @Override
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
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
    public final boolean h0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final g5c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int i() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void i1(nh7 nh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void i2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j() {
        byte b2 = this.a;
    }

    @Override
    public final int j0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void k(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final float k1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override
    public final byte[] l() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int l1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n0() {
        byte b2 = this.a;
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.mm0 p0(java.lang.String r27, defpackage.wh0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.twf.p0(java.lang.String, wh0, java.util.EnumMap):mm0");
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void r1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int s0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean s1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
        byte b2 = this.a;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final boolean u() {
        i70 i70Var = d7c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            d7c.X4 = i70Var;
        }
        if (i70Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                Object g = pq2Var.g(new eh9(og6.class, Executor.class));
                g.getClass();
                return new pc4((Executor) g);
            default:
                return new ske((rt7) pq2Var.a(rt7.class));
        }
    }

    @Override
    public final boolean w0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void w1() {
        byte b2 = this.a;
    }

    @Override
    public final ed4 x(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int x0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean x1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object zza() {
        pr6 pr6Var = p8g.n;
        pr6 pr6Var2 = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        rjf.h(lg1Var);
        rjf.e("Must be called from the main thread.");
        return lg1Var.e.a;
    }

    private final void D0() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void M0() {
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

    private final void t0() {
    }

    private final void u0() {
    }

    private final void x2() {
    }

    private final void y2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void release() {
    }

    private final void A0(dg2 dg2Var) {
    }

    private final void C0(dg2 dg2Var) {
    }

    private final void C1(nh7 nh7Var) {
    }

    private final void E1(nh7 nh7Var) {
    }

    private final void H2(dg2 dg2Var) {
    }

    private final void I2(dg2 dg2Var) {
    }

    private final void J1(dg2 dg2Var) {
    }

    private final void L1(dg2 dg2Var) {
    }

    private final void L3(int i) {
    }

    private final void M3(int i) {
    }

    private final void N2(dg2 dg2Var) {
    }

    private final void O2(dg2 dg2Var) {
    }

    private final void P1(dg2 dg2Var) {
    }

    private final void P2(dg2 dg2Var) {
    }

    private final void Q2(dg2 dg2Var) {
    }

    private final void Q3(qh7 qh7Var) {
    }

    private final void R2(dg2 dg2Var) {
    }

    private final void R3(qh7 qh7Var) {
    }

    private final void S2(dg2 dg2Var) {
    }

    private final void T0(dg2 dg2Var) {
    }

    private final void U1(dg2 dg2Var) {
    }

    private final void V0(dg2 dg2Var) {
    }

    private final void V2(dg2 dg2Var) {
    }

    private final void W2(dg2 dg2Var) {
    }

    private final void Y1(dg2 dg2Var) {
    }

    private final void a1(dg2 dg2Var) {
    }

    private final void c2(dg2 dg2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void h1(dg2 dg2Var) {
    }

    private final void l3(dg2 dg2Var) {
    }

    private final void m3(dg2 dg2Var) {
    }

    private final void p2(dg2 dg2Var) {
    }

    private final void p3(dg2 dg2Var) {
    }

    private final void q2(dg2 dg2Var) {
    }

    private final void q3(dg2 dg2Var) {
    }

    private final void r2(dg2 dg2Var) {
    }

    private final void r3(qh7 qh7Var) {
    }

    private final void s2(dg2 dg2Var) {
    }

    private final void s3(qh7 qh7Var) {
    }

    private final void t3(dg2 dg2Var) {
    }

    private final void u3(dg2 dg2Var) {
    }

    private final void v0(dg2 dg2Var) {
    }

    private final void x3(dg2 dg2Var) {
    }

    private final void y0(dg2 dg2Var) {
    }

    private final void y1(dg2 dg2Var) {
    }

    private final void y3(dg2 dg2Var) {
    }

    private final void z1(dg2 dg2Var) {
    }

    @Override
    public final void e(bw6 bw6Var) {
    }

    @Override
    public final void p(byte[] bArr) {
    }

    private final void B3(dg2 dg2Var, boolean z) {
    }

    private final void D3(dg2 dg2Var, boolean z) {
    }

    private final void F3(dg2 dg2Var, boolean z) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void N1(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void O1(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void W1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void X0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void Z0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void e0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void h3(dg2 dg2Var, long j) {
    }

    private final void i3(dg2 dg2Var, long j) {
    }

    private final void l2(dg2 dg2Var, int i) {
    }

    private final void m2(dg2 dg2Var, int i) {
    }

    private final void n2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(dg2 dg2Var, int i) {
    }

    private final void v3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void w2(dg2 dg2Var, int i) {
    }

    private final void w3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void z3(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void C(byte[] bArr, jw8 jw8Var) {
    }

    @Override
    public final void G0(s95 s95Var, long j) {
    }

    private final void A2(dg2 dg2Var, float f2, float f3) {
    }

    private final void A3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void C3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void E3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void G3(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void L2(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M2(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void T2(dg2 dg2Var, float f2, float f3) {
    }

    private final void U2(dg2 dg2Var, float f2, float f3) {
    }

    private final void Y(dg2 dg2Var, float f2, float f3) {
    }

    private final void Z(dg2 dg2Var, float f2, float f3) {
    }

    private final void Z2(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a3(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void j2(dg2 dg2Var, int i, int i2) {
    }

    private final void k2(dg2 dg2Var, int i, int i2) {
    }

    private final void n3(dg2 dg2Var, float f2, float f3) {
    }

    private final void o3(dg2 dg2Var, float f2, float f3) {
    }

    private final void u1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void v1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void z2(dg2 dg2Var, float f2, float f3) {
    }

    private final void B2(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void u2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void D2(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void j1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void m1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
