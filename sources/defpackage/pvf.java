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
public final class pvf implements ju2, a63, qp9, tlc, spe, j85, zm0, SuccessContinuation, cc4, vjb, vzc, apd, a8b, ve2, o98 {
    public static pvf b;
    public final byte a;
    public static final pvf c = new pvf((byte) 1);
    public static final pvf d = new pvf((byte) 2);
    public static final pvf e = new pvf((byte) 3);
    public static final pvf f = new pvf((byte) 4);
    public static final pvf h = new pvf((byte) 5);
    public static final pvf n = new pvf((byte) 6);
    public static final pvf r = new pvf((byte) 7);
    public static final pvf s = new pvf((byte) 8);
    public static final pvf w = new pvf((byte) 9);
    public static final pvf x = new pvf((byte) 10);
    public static final pvf y = new pvf((byte) 11);
    public static final pvf H = new pvf((byte) 12);
    public static final pvf I = new pvf((byte) 13);

    public pvf(byte b2) {
        this.a = b2;
    }

    public static ml0 L(byte[][] bArr, int i) {
        int i2 = i << 1;
        ml0 ml0Var = new ml0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = ml0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (ml0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    ml0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return ml0Var;
    }

    public static byte[][] U3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void X3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new pvb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new pvb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static synchronized void a4() {
        synchronized (pvf.class) {
            if (b == null) {
                b = new pvf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B(boolean z, float[] fArr) {
        i60 i60Var = j6c.X4;
        if (i60Var == null) {
            i60Var = new i60();
            j6c.X4 = i60Var;
        }
        i60Var.d(z, fArr);
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int C() {
        return 1;
    }

    @Override
    public final int C1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void D0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int G0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void G1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final qt8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final float J0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float K0() {
        byte b2 = this.a;
        return -1.0f;
    }

    @Override
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    public final void M(h94 h94Var) {
        h94Var.a(i8f.class, nke.a);
        h94Var.a(cjf.class, cxe.a);
        h94Var.a(j8f.class, rke.a);
        h94Var.a(b9f.class, cle.a);
        h94Var.a(p8f.class, ble.a);
        h94Var.a(x8f.class, lle.a);
        h94Var.a(n3f.class, jge.a);
        h94Var.a(k3f.class, fge.a);
        h94Var.a(k5f.class, mie.a);
        h94Var.a(thf.class, tue.a);
        h94Var.a(j3f.class, zfe.a);
        h94Var.a(b3f.class, tfe.a);
        h94Var.a(taf.class, hne.a);
        h94Var.a(zlf.class, uhe.a);
        h94Var.a(r4f.class, gie.a);
        h94Var.a(l4f.class, ohe.a);
        h94Var.a(uaf.class, pne.a);
        h94Var.a(ghf.class, due.a);
        h94Var.a(hhf.class, jue.a);
        h94Var.a(bhf.class, wte.a);
        h94Var.a(s9f.class, nme.a);
        h94Var.a(vlf.class, xbe.a);
        h94Var.a(aaf.class, sme.a);
        h94Var.a(cbf.class, une.a);
        h94Var.a(qbf.class, foe.a);
        h94Var.a(ibf.class, doe.a);
        h94Var.a(hbf.class, vne.a);
        h94Var.a(nef.class, wpe.a);
        h94Var.a(oef.class, bqe.a);
        h94Var.a(bff.class, nqe.a);
        h94Var.a(xef.class, hqe.a);
        h94Var.a(r9f.class, jme.a);
        h94Var.a(cff.class, sqe.a);
        h94Var.a(mff.class, zre.a);
        h94Var.a(rff.class, ese.a);
        h94Var.a(sff.class, ose.a);
        h94Var.a(sgf.class, kte.a);
        h94Var.a(rgf.class, qte.a);
        h94Var.a(ief.class, loe.a);
        h94Var.a(n6f.class, bke.a);
        h94Var.a(idf.class, hpe.a);
        h94Var.a(fcf.class, ape.a);
        h94Var.a(ydf.class, npe.a);
        h94Var.a(ohf.class, oue.a);
        h94Var.a(ojf.class, yxe.a);
        h94Var.a(a0f.class, vce.a);
        h94Var.a(nze.class, lce.a);
        h94Var.a(hze.class, gce.a);
        h94Var.a(sze.class, qce.a);
        h94Var.a(l0f.class, yde.a);
        h94Var.a(f0f.class, sde.a);
        h94Var.a(r0f.class, dee.a);
        h94Var.a(c1f.class, lee.a);
        h94Var.a(h1f.class, qee.a);
        h94Var.a(l1f.class, uee.a);
        h94Var.a(v1f.class, afe.a);
        h94Var.a(m4e.class, fbe.a);
        h94Var.a(y4e.class, nbe.a);
        h94Var.a(r4e.class, lbe.a);
        h94Var.a(u5f.class, pje.a);
        h94Var.a(s3f.class, qge.a);
        h94Var.a(k0e.class, h5e.a);
        h94Var.a(c0e.class, m5e.a);
        h94Var.a(z3f.class, bhe.a);
        h94Var.a(v0e.class, r5e.a);
        h94Var.a(q0e.class, w5e.a);
        h94Var.a(l2e.class, a8e.a);
        h94Var.a(f2e.class, g8e.a);
        h94Var.a(e1e.class, a6e.a);
        h94Var.a(z0e.class, g6e.a);
        h94Var.a(v2e.class, k8e.a);
        h94Var.a(o2e.class, p8e.a);
        h94Var.a(c3e.class, y8e.a);
        h94Var.a(a3e.class, c9e.a);
        h94Var.a(j4e.class, tae.a);
        h94Var.a(g4e.class, zae.a);
        h94Var.a(n3e.class, i9e.a);
        h94Var.a(h3e.class, q9e.a);
        h94Var.a(u3e.class, y9e.a);
        h94Var.a(r3e.class, eae.a);
        h94Var.a(alf.class, mve.a);
        h94Var.a(wjf.class, uge.a);
        h94Var.a(nkf.class, eme.a);
        h94Var.a(jkf.class, zle.a);
        h94Var.a(akf.class, zhe.a);
        h94Var.a(vkf.class, eve.a);
        h94Var.a(okf.class, yue.a);
        h94Var.a(blf.class, rve.a);
        h94Var.a(bkf.class, qie.a);
        h94Var.a(mlf.class, hye.a);
        h94Var.a(llf.class, nye.a);
        h94Var.a(ilf.class, gye.a);
        h94Var.a(uhf.class, jwe.a);
        h94Var.a(p5f.class, xie.a);
        h94Var.a(v6f.class, hke.a);
        h94Var.a(cze.class, bce.a);
        h94Var.a(w4f.class, lie.a);
        h94Var.a(z5f.class, vje.a);
        h94Var.a(f4f.class, hhe.a);
        h94Var.a(l9f.class, ule.a);
        h94Var.a(c9f.class, qle.a);
        h94Var.a(wzd.class, e5e.a);
        h94Var.a(djf.class, ixe.a);
        h94Var.a(njf.class, uxe.a);
        h94Var.a(kjf.class, nxe.a);
        h94Var.a(wye.class, rbe.a);
        h94Var.a(v2f.class, mfe.a);
        h94Var.a(o2f.class, gfe.a);
        h94Var.a(w1f.class, ffe.a);
        h94Var.a(faf.class, wme.a);
        h94Var.a(oaf.class, dne.a);
        h94Var.a(gaf.class, cne.a);
        h94Var.a(b2e.class, n7e.a);
        h94Var.a(w1e.class, t7e.a);
        h94Var.a(bgf.class, pse.a);
        h94Var.a(mgf.class, ete.a);
        h94Var.a(fgf.class, tse.a);
        h94Var.a(ggf.class, dte.a);
        h94Var.a(c4e.class, kae.a);
        h94Var.a(x3e.class, qae.a);
        h94Var.a(pif.class, wwe.a);
        h94Var.a(lif.class, qwe.a);
    }

    @Override
    public final void M0(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final int P() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final int R(bf2 bf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final jx1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void X1() {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Y0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        jq6 jq6Var = c5e.H;
        exd exdVar = (exd) ((l7g) obj).k();
        exdVar.W(exdVar.R(), 19);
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
    public final boolean b2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final bc4 c() {
        throw new IllegalStateException();
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Exception d(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = rpe.a(i2);
            }
            return new p50(str);
        }
        if (str == null) {
            str = rpe.a(i2);
        }
        return new p50(str);
    }

    @Override
    public final void d0(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final l4c e2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean f() {
        i60 i60Var = j6c.X4;
        if (i60Var == null) {
            i60Var = new i60();
            j6c.X4 = i60Var;
        }
        if (i60Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final StackTraceElement[] g(StackTraceElement[] stackTraceElementArr) {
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
    public final void g1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        byte b2 = this.a;
        return fr1.a(ug7Var);
    }

    @Override
    public final int j() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k() {
        byte b2 = this.a;
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final qz4 l(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(rg7 rg7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final byte[] n() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final float n1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override
    public final void o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int o1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void p0() {
        byte b2 = this.a;
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.ml0 r0(java.lang.String r27, defpackage.vg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pvf.r0(java.lang.String, vg0, java.util.EnumMap):ml0");
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] s(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final void u(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean u1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void v(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        byte b2 = this.a;
    }

    @Override
    public final ac4 w(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                Object i = pp2Var.i(new kg9(if6.class, Executor.class));
                i.getClass();
                return new lb4((Executor) i);
            default:
                return new lje((ts7) pp2Var.b(ts7.class));
        }
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1() {
        byte b2 = this.a;
    }

    @Override
    public final void z(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int z0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean z1(cn cnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object zza() {
        jq6 jq6Var = m7g.n;
        jq6 jq6Var2 = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        mif.h(nf1Var);
        mif.e("Must be called from the main thread.");
        return nf1Var.e.a;
    }

    private final void A0() {
    }

    private final void C2() {
    }

    private final void D2() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void S3() {
    }

    private final void T3() {
    }

    private final void V0() {
    }

    private final void X0() {
    }

    private final void Y3() {
    }

    private final void Z3() {
    }

    private final void c3() {
    }

    private final void d3() {
    }

    private final void x0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void release() {
    }

    private final void C3(bf2 bf2Var) {
    }

    private final void D3(bf2 bf2Var) {
    }

    private final void E0(bf2 bf2Var) {
    }

    private final void F0(bf2 bf2Var) {
    }

    private final void L1(bf2 bf2Var) {
    }

    private final void M2(bf2 bf2Var) {
    }

    private final void N0(bf2 bf2Var) {
    }

    private final void N1(bf2 bf2Var) {
    }

    private final void N2(bf2 bf2Var) {
    }

    private final void O0(bf2 bf2Var) {
    }

    private final void Q3(int i) {
    }

    private final void R3(int i) {
    }

    private final void S1(rg7 rg7Var) {
    }

    private final void S2(bf2 bf2Var) {
    }

    private final void T1(rg7 rg7Var) {
    }

    private final void T2(bf2 bf2Var) {
    }

    private final void U2(bf2 bf2Var) {
    }

    private final void V1(bf2 bf2Var) {
    }

    private final void V2(bf2 bf2Var) {
    }

    private final void V3(ug7 ug7Var) {
    }

    private final void W2(bf2 bf2Var) {
    }

    private final void W3(ug7 ug7Var) {
    }

    private final void X2(bf2 bf2Var) {
    }

    private final void Z1(bf2 bf2Var) {
    }

    private final void a3(bf2 bf2Var) {
    }

    private final void b1(bf2 bf2Var) {
    }

    private final void b3(bf2 bf2Var) {
    }

    private final void c1(bf2 bf2Var) {
    }

    private final void i2(bf2 bf2Var) {
    }

    private final void j2(bf2 bf2Var) {
    }

    private final void k3(String str) {
    }

    private final void l3(String str) {
    }

    private final void m2(bf2 bf2Var) {
    }

    private final void n2(bf2 bf2Var) {
    }

    private final void q3(bf2 bf2Var) {
    }

    private final void r3(bf2 bf2Var) {
    }

    private final void u2(bf2 bf2Var) {
    }

    private final void u3(bf2 bf2Var) {
    }

    private final void v2(bf2 bf2Var) {
    }

    private final void v3(bf2 bf2Var) {
    }

    private final void w1(bf2 bf2Var) {
    }

    private final void w2(bf2 bf2Var) {
    }

    private final void w3(ug7 ug7Var) {
    }

    private final void x1(bf2 bf2Var) {
    }

    private final void x2(bf2 bf2Var) {
    }

    private final void x3(ug7 ug7Var) {
    }

    private final void y3(bf2 bf2Var) {
    }

    private final void z3(bf2 bf2Var) {
    }

    @Override
    public final void e(uu6 uu6Var) {
    }

    @Override
    public final void q(byte[] bArr) {
    }

    private final void A2(bf2 bf2Var, int i) {
    }

    private final void A3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void B2(bf2 bf2Var, int i) {
    }

    private final void B3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void E3(bf2 bf2Var, boolean z) {
    }

    private final void G3(bf2 bf2Var, boolean z) {
    }

    private final void I3(bf2 bf2Var, boolean z) {
    }

    private final void K3(bf2 bf2Var, boolean z) {
    }

    private final void O2(String str, String str2) {
    }

    private final void P2(String str, String str2) {
    }

    private final void e1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void h2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void i0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void k2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void m1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m3(bf2 bf2Var, long j) {
    }

    private final void n3(bf2 bf2Var, long j) {
    }

    private final void q2(bf2 bf2Var, int i) {
    }

    private final void r2(bf2 bf2Var, int i) {
    }

    private final void s2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void t2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void F(byte[] bArr, wv8 wv8Var) {
    }

    @Override
    public final void Z0(l85 l85Var, long j) {
    }

    private final void E2(bf2 bf2Var, float f2, float f3) {
    }

    private final void F1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(bf2 bf2Var, float f2, float f3) {
    }

    private final void F3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void H3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void I1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void J3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void L3(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void N(bf2 bf2Var, float f2, float f3) {
    }

    private final void Q2(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void R2(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Y2(bf2 bf2Var, float f2, float f3) {
    }

    private final void Z2(bf2 bf2Var, float f2, float f3) {
    }

    private final void e3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void f3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void g0(bf2 bf2Var, float f2, float f3) {
    }

    private final void o2(bf2 bf2Var, int i, int i2) {
    }

    private final void p2(bf2 bf2Var, int i, int i2) {
    }

    private final void s3(bf2 bf2Var, float f2, float f3) {
    }

    private final void t3(bf2 bf2Var, float f2, float f3) {
    }

    private final void G2(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void H2(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void g3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void h3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void i3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void j3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void y2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void z2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void I2(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void J2(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void K2(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void L2(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void o3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void A1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void B1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void M3(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void N3(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
