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
public final class cyf implements mv2, e73, ir9, xnc, hse, s95, ao0, SuccessContinuation, id4, tlb, g2d, prd, x9b, xf2, db8 {
    public static cyf b;
    public final byte a;
    public static final cyf c = new cyf((byte) 1);
    public static final cyf d = new cyf((byte) 2);
    public static final cyf e = new cyf((byte) 3);
    public static final cyf f = new cyf((byte) 4);
    public static final cyf h = new cyf((byte) 5);
    public static final cyf n = new cyf((byte) 6);
    public static final cyf r = new cyf((byte) 7);
    public static final cyf s = new cyf((byte) 8);
    public static final cyf w = new cyf((byte) 9);
    public static final cyf x = new cyf((byte) 10);
    public static final cyf y = new cyf((byte) 11);
    public static final cyf H = new cyf((byte) 12);
    public static final cyf I = new cyf((byte) 13);

    public cyf(byte b2) {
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
            throw new qxb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new qxb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static synchronized void V3() {
        synchronized (cyf.class) {
            if (b == null) {
                b = new cyf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int B() {
        return 1;
    }

    @Override
    public final int B1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void C0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void E(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int F0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final cv8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(String str, String str2) {
        byte b2 = this.a;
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
    public final boolean J1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float K0() {
        byte b2 = this.a;
        return -1.0f;
    }

    public final void L(oa4 oa4Var) {
        oa4Var.c(vaf.class, cne.a);
        oa4Var.c(plf.class, qze.a);
        oa4Var.c(waf.class, gne.a);
        oa4Var.c(obf.class, rne.a);
        oa4Var.c(cbf.class, qne.a);
        oa4Var.c(kbf.class, aoe.a);
        oa4Var.c(a6f.class, zie.a);
        oa4Var.c(x5f.class, vie.a);
        oa4Var.c(x7f.class, cle.a);
        oa4Var.c(gkf.class, hxe.a);
        oa4Var.c(w5f.class, pie.a);
        oa4Var.c(o5f.class, jie.a);
        oa4Var.c(gdf.class, wpe.a);
        oa4Var.c(mof.class, kke.a);
        oa4Var.c(e7f.class, wke.a);
        oa4Var.c(y6f.class, eke.a);
        oa4Var.c(hdf.class, eqe.a);
        oa4Var.c(tjf.class, swe.a);
        oa4Var.c(ujf.class, xwe.a);
        oa4Var.c(ojf.class, lwe.a);
        oa4Var.c(fcf.class, cpe.a);
        oa4Var.c(iof.class, oee.a);
        oa4Var.c(ncf.class, hpe.a);
        oa4Var.c(pdf.class, jqe.a);
        oa4Var.c(def.class, uqe.a);
        oa4Var.c(vdf.class, sqe.a);
        oa4Var.c(udf.class, kqe.a);
        oa4Var.c(ahf.class, lse.a);
        oa4Var.c(bhf.class, qse.a);
        oa4Var.c(ohf.class, cte.a);
        oa4Var.c(khf.class, wse.a);
        oa4Var.c(ecf.class, yoe.a);
        oa4Var.c(phf.class, hte.a);
        oa4Var.c(zhf.class, oue.a);
        oa4Var.c(eif.class, tue.a);
        oa4Var.c(fif.class, dve.a);
        oa4Var.c(fjf.class, zve.a);
        oa4Var.c(ejf.class, fwe.a);
        oa4Var.c(vgf.class, are.a);
        oa4Var.c(a9f.class, rme.a);
        oa4Var.c(vff.class, wre.a);
        oa4Var.c(sef.class, pre.a);
        oa4Var.c(lgf.class, cse.a);
        oa4Var.c(bkf.class, cxe.a);
        oa4Var.c(bmf.class, m0f.a);
        oa4Var.c(o2f.class, mfe.a);
        oa4Var.c(b2f.class, cfe.a);
        oa4Var.c(v1f.class, xee.a);
        oa4Var.c(g2f.class, hfe.a);
        oa4Var.c(z2f.class, pge.a);
        oa4Var.c(t2f.class, jge.a);
        oa4Var.c(f3f.class, tge.a);
        oa4Var.c(q3f.class, bhe.a);
        oa4Var.c(v3f.class, ghe.a);
        oa4Var.c(z3f.class, khe.a);
        oa4Var.c(j4f.class, qhe.a);
        oa4Var.c(b7e.class, vde.a);
        oa4Var.c(n7e.class, dee.a);
        oa4Var.c(g7e.class, bee.a);
        oa4Var.c(h8f.class, fme.a);
        oa4Var.c(f6f.class, gje.a);
        oa4Var.c(y2e.class, w7e.a);
        oa4Var.c(q2e.class, b8e.a);
        oa4Var.c(m6f.class, rje.a);
        oa4Var.c(j3e.class, g8e.a);
        oa4Var.c(e3e.class, l8e.a);
        oa4Var.c(z4e.class, pae.a);
        oa4Var.c(t4e.class, vae.a);
        oa4Var.c(s3e.class, p8e.a);
        oa4Var.c(n3e.class, v8e.a);
        oa4Var.c(k5e.class, zae.a);
        oa4Var.c(c5e.class, ebe.a);
        oa4Var.c(r5e.class, nbe.a);
        oa4Var.c(p5e.class, rbe.a);
        oa4Var.c(y6e.class, jde.a);
        oa4Var.c(v6e.class, pde.a);
        oa4Var.c(c6e.class, xbe.a);
        oa4Var.c(w5e.class, fce.a);
        oa4Var.c(j6e.class, nce.a);
        oa4Var.c(g6e.class, tce.a);
        oa4Var.c(nnf.class, aye.a);
        oa4Var.c(jmf.class, kje.a);
        oa4Var.c(anf.class, toe.a);
        oa4Var.c(wmf.class, ooe.a);
        oa4Var.c(nmf.class, pke.a);
        oa4Var.c(inf.class, sxe.a);
        oa4Var.c(bnf.class, mxe.a);
        oa4Var.c(onf.class, fye.a);
        oa4Var.c(omf.class, gle.a);
        oa4Var.c(znf.class, v0f.a);
        oa4Var.c(ynf.class, b1f.a);
        oa4Var.c(vnf.class, u0f.a);
        oa4Var.c(hkf.class, xye.a);
        oa4Var.c(c8f.class, nle.a);
        oa4Var.c(i9f.class, xme.a);
        oa4Var.c(q1f.class, see.a);
        oa4Var.c(j7f.class, ble.a);
        oa4Var.c(m8f.class, lme.a);
        oa4Var.c(s6f.class, xje.a);
        oa4Var.c(ybf.class, joe.a);
        oa4Var.c(pbf.class, foe.a);
        oa4Var.c(k2e.class, t7e.a);
        oa4Var.c(qlf.class, wze.a);
        oa4Var.c(amf.class, i0f.a);
        oa4Var.c(xlf.class, b0f.a);
        oa4Var.c(k1f.class, iee.a);
        oa4Var.c(i5f.class, cie.a);
        oa4Var.c(b5f.class, whe.a);
        oa4Var.c(k4f.class, vhe.a);
        oa4Var.c(scf.class, lpe.a);
        oa4Var.c(bdf.class, spe.a);
        oa4Var.c(tcf.class, rpe.a);
        oa4Var.c(p4e.class, cae.a);
        oa4Var.c(k4e.class, iae.a);
        oa4Var.c(oif.class, eve.a);
        oa4Var.c(zif.class, tve.a);
        oa4Var.c(sif.class, ive.a);
        oa4Var.c(tif.class, sve.a);
        oa4Var.c(r6e.class, zce.a);
        oa4Var.c(m6e.class, fde.a);
        oa4Var.c(clf.class, kze.a);
        oa4Var.c(ykf.class, eze.a);
    }

    @Override
    public final void L0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void M(boolean z, float[] fArr) {
        i70 i70Var = l8c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            l8c.X4 = i70Var;
        }
        i70Var.d(z, fArr);
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void O(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final iy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void R0() {
        byte b2 = this.a;
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void S(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void a2() {
        byte b2 = this.a;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sr6 sr6Var = r7e.H;
        szd szdVar = (szd) ((x9g) obj).k();
        szdVar.W(szdVar.R(), 19);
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final hd4 c() {
        throw new IllegalStateException();
    }

    @Override
    public final void c0(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Exception d(Status status) {
        int i = status.a;
        int i2 = status.a;
        String str = status.b;
        if (i == 8) {
            if (str == null) {
                str = gse.a(i2);
            }
            return new p60(str);
        }
        if (str == null) {
            str = gse.a(i2);
        }
        return new p60(str);
    }

    @Override
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean e1() {
        byte b2 = this.a;
        return false;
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
    public final boolean f1(fi7 fi7Var) {
        byte b2 = this.a;
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final v05 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void g0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        byte b2 = this.a;
        return false;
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
    public final void h1(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final n6c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int i() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void i2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j() {
        byte b2 = this.a;
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(ci7 ci7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int k0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final byte[] l() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final float l1() {
        byte b2 = this.a;
        return 0.0f;
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int m1() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o0() {
        byte b2 = this.a;
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.mm0 q0(java.lang.String r27, defpackage.wh0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cyf.q0(java.lang.String, wh0, java.util.EnumMap):mm0");
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void s1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int t0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean t1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final boolean u() {
        i70 i70Var = l8c.X4;
        if (i70Var == null) {
            i70Var = new i70();
            l8c.X4 = i70Var;
        }
        if (i70Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 1:
                Object g = rq2Var.g(new ei9(rg6.class, Executor.class));
                g.getClass();
                return new rc4((Executor) g);
            default:
                return new bme((fu7) rq2Var.a(fu7.class));
        }
    }

    @Override
    public final gd4 x(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1() {
        byte b2 = this.a;
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean y1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object zza() {
        sr6 sr6Var = y9g.n;
        sr6 sr6Var2 = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        zkf.h(ng1Var);
        zkf.e("Must be called from the main thread.");
        return ng1Var.e.a;
    }

    private final void E0() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void N0() {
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

    private final void u0() {
    }

    private final void v0() {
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

    private final void A1(eg2 eg2Var) {
    }

    private final void B0(eg2 eg2Var) {
    }

    private final void D0(eg2 eg2Var) {
    }

    private final void D1(ci7 ci7Var) {
    }

    private final void F1(ci7 ci7Var) {
    }

    private final void H2(eg2 eg2Var) {
    }

    private final void I2(eg2 eg2Var) {
    }

    private final void K1(eg2 eg2Var) {
    }

    private final void L1(eg2 eg2Var) {
    }

    private final void L3(int i) {
    }

    private final void M3(int i) {
    }

    private final void N2(eg2 eg2Var) {
    }

    private final void O2(eg2 eg2Var) {
    }

    private final void P1(eg2 eg2Var) {
    }

    private final void P2(eg2 eg2Var) {
    }

    private final void Q2(eg2 eg2Var) {
    }

    private final void Q3(fi7 fi7Var) {
    }

    private final void R2(eg2 eg2Var) {
    }

    private final void R3(fi7 fi7Var) {
    }

    private final void S2(eg2 eg2Var) {
    }

    private final void U0(eg2 eg2Var) {
    }

    private final void U1(eg2 eg2Var) {
    }

    private final void V2(eg2 eg2Var) {
    }

    private final void W0(eg2 eg2Var) {
    }

    private final void W2(eg2 eg2Var) {
    }

    private final void Y1(eg2 eg2Var) {
    }

    private final void b1(eg2 eg2Var) {
    }

    private final void c2(eg2 eg2Var) {
    }

    private final void f3(String str) {
    }

    private final void g3(String str) {
    }

    private final void i1(eg2 eg2Var) {
    }

    private final void l3(eg2 eg2Var) {
    }

    private final void m3(eg2 eg2Var) {
    }

    private final void p2(eg2 eg2Var) {
    }

    private final void p3(eg2 eg2Var) {
    }

    private final void q2(eg2 eg2Var) {
    }

    private final void q3(eg2 eg2Var) {
    }

    private final void r2(eg2 eg2Var) {
    }

    private final void r3(fi7 fi7Var) {
    }

    private final void s2(eg2 eg2Var) {
    }

    private final void s3(fi7 fi7Var) {
    }

    private final void t3(eg2 eg2Var) {
    }

    private final void u3(eg2 eg2Var) {
    }

    private final void w0(eg2 eg2Var) {
    }

    private final void x3(eg2 eg2Var) {
    }

    private final void y3(eg2 eg2Var) {
    }

    private final void z0(eg2 eg2Var) {
    }

    private final void z1(eg2 eg2Var) {
    }

    @Override
    public final void e(ew6 ew6Var) {
    }

    @Override
    public final void p(byte[] bArr) {
    }

    private final void B3(eg2 eg2Var, boolean z) {
    }

    private final void D3(eg2 eg2Var, boolean z) {
    }

    private final void F3(eg2 eg2Var, boolean z) {
    }

    private final void J2(String str, String str2) {
    }

    private final void K2(String str, String str2) {
    }

    private final void N1(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void O1(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void W1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void X1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void Y0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void a1(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void f0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void h0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void h3(eg2 eg2Var, long j) {
    }

    private final void i3(eg2 eg2Var, long j) {
    }

    private final void l2(eg2 eg2Var, int i) {
    }

    private final void m2(eg2 eg2Var, int i) {
    }

    private final void n2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void o2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void v2(eg2 eg2Var, int i) {
    }

    private final void v3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void w2(eg2 eg2Var, int i) {
    }

    private final void w3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void z3(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void C(byte[] bArr, jx8 jx8Var) {
    }

    @Override
    public final void H0(u95 u95Var, long j) {
    }

    private final void A2(eg2 eg2Var, float f2, float f3) {
    }

    private final void A3(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void C3(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void E3(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void G3(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void L2(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M2(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void T2(eg2 eg2Var, float f2, float f3) {
    }

    private final void U2(eg2 eg2Var, float f2, float f3) {
    }

    private final void Z(eg2 eg2Var, float f2, float f3) {
    }

    private final void Z2(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void a0(eg2 eg2Var, float f2, float f3) {
    }

    private final void a3(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void j2(eg2 eg2Var, int i, int i2) {
    }

    private final void k2(eg2 eg2Var, int i, int i2) {
    }

    private final void n3(eg2 eg2Var, float f2, float f3) {
    }

    private final void o3(eg2 eg2Var, float f2, float f3) {
    }

    private final void v1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void w1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void z2(eg2 eg2Var, float f2, float f3) {
    }

    private final void B2(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void C2(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void b3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void c3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void e3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void t2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void u2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void D2(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void E2(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void G2(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void k1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void n1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void H3(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void I3(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
