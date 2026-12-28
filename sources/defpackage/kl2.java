package defpackage;

import android.graphics.RectF;
import android.os.Build;
import android.os.IInterface;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.ViewGroup;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class kl2 implements yga, ps2, dye, hd2, p22, k50, ky2, wbf, e1g, an0, oya {
    public final byte a;
    public static final kl2 b = new kl2((byte) 1);
    public static final kl2 c = new kl2((byte) 2);
    public static final kl2 d = new kl2((byte) 3);
    public static final rha e = new rha(null, null, null, null, null);
    public static final kl2 f = new kl2((byte) 5);
    public static final kl2 h = new kl2((byte) 6);
    public static final kl2 n = new kl2((byte) 7);
    public static final kl2 r = new kl2((byte) 8);
    public static final kl2 s = new kl2((byte) 9);
    public static final kl2 w = new kl2((byte) 10);
    public static final kl2 x = new kl2((byte) 11);
    public static final kl2 y = new kl2((byte) 12);
    public static final kl2 H = new kl2((byte) 13);

    public kl2() {
        this.a = (byte) 19;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static byte[][] L5(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void P5(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new vlb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new vlb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void T5(vpg vpgVar, te6 te6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        sc4[] sc4VarArr;
        IInterface o1gVar;
        IInterface o1gVar2;
        synchronized (vpgVar.G) {
            log logVar = (log) vpgVar.G.remove(te6Var);
            if (logVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            sc4 sc4Var = null;
            logVar.b.j().b = null;
            if (z) {
                yoh yohVar = vpgVar.B;
                if (yohVar == null) {
                    sc4VarArr = null;
                } else {
                    sc4VarArr = yohVar.b;
                }
                if (sc4VarArr != null) {
                    int length = sc4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        sc4 sc4Var2 = sc4VarArr[i];
                        if ("location_updates_with_callback".equals(sc4Var2.a)) {
                            sc4Var = sc4Var2;
                            break;
                        }
                        i++;
                    }
                    if (sc4Var != null && sc4Var.b() >= 1) {
                        b5i b5iVar = (b5i) vpgVar.k();
                        hmg hmgVar = new hmg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = b5iVar.R();
                        int i2 = xig.a;
                        R.writeInt(1);
                        int r2 = wwh.r(R, 20293);
                        wwh.q(R, 1, 4);
                        R.writeInt(2);
                        wwh.f(R, 3, logVar);
                        wwh.s(R, r2);
                        xig.c(R, hmgVar);
                        b5iVar.V(R, 89);
                    }
                }
                b5i b5iVar2 = (b5i) vpgVar.k();
                tmg tmgVar = new tmg(taskCompletionSource);
                int i3 = log.c;
                IInterface queryLocalInterface = logVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof bdi) {
                    o1gVar = (bdi) queryLocalInterface;
                } else {
                    o1gVar = new o1g(logVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = tmgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof huh) {
                    o1gVar2 = (huh) queryLocalInterface2;
                } else {
                    o1gVar2 = new o1g(tmgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = b5iVar2.R();
                int i4 = xig.a;
                R2.writeInt(1);
                int r3 = wwh.r(R2, 20293);
                wwh.q(R2, 1, 4);
                R2.writeInt(2);
                wwh.f(R2, 5, o1gVar.asBinder());
                wwh.f(R2, 6, o1gVar2.asBinder());
                wwh.s(R2, r3);
                b5iVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static ol0 d(byte[][] bArr, int i) {
        if (i >= 0) {
            long j = i << 1;
            long length = bArr[0].length + j;
            long length2 = bArr.length + j;
            if (length <= 2147483647L && length2 <= 2147483647L) {
                int i2 = (int) length2;
                ol0 ol0Var = new ol0((int) length, i2);
                Arrays.fill(ol0Var.d, 0);
                int i3 = (i2 - i) - 1;
                int i4 = 0;
                while (i4 < bArr.length) {
                    byte[] bArr2 = bArr[i4];
                    for (int i5 = 0; i5 < bArr[0].length; i5++) {
                        if (bArr2[i5] == 1) {
                            ol0Var.d(i5 + i, i3);
                        }
                    }
                    i4++;
                    i3--;
                }
                return ol0Var;
            }
            ji6.l(emb.j(i, "Margin too large: "));
            return null;
        }
        ji6.l(emb.j(i, "Negative margin is not allowed: "));
        return null;
    }

    @Override
    public final void A(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean C0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean C1() {
        return false;
    }

    @Override
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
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
    public final int D0() {
        return 0;
    }

    @Override
    public final void D1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final int F1(int i, int i2, int i3) {
        k50 k50Var;
        if (i2 == 6) {
            k50Var = k50.l;
        } else if (i2 > i3) {
            k50Var = k50.i;
        } else if (i2 < i3) {
            k50Var = k50.j;
        } else {
            k50Var = k50.k;
        }
        return k50Var.F1(i, i2, i3);
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        k50 k50Var;
        if (i == 6) {
            k50Var = k50.l;
        } else if (i > i2) {
            k50Var = k50.i;
        } else if (i < i2) {
            k50Var = k50.j;
        } else {
            k50Var = k50.k;
        }
        k50Var.I0(shortBuffer, i, shortBuffer2, i2);
    }

    @Override
    public final void I1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1() {
        return false;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final defpackage.ol0 L0(java.lang.String r30, defpackage.ah0 r31, java.util.EnumMap r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl2.L0(java.lang.String, ah0, java.util.EnumMap):ol0");
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void M0(boolean z, float[] fArr) {
        r60 r60Var = aje.X4;
        if (r60Var == null) {
            r60Var = new r60();
            aje.X4 = r60Var;
        }
        r60Var.d(z, fArr);
    }

    @Override
    public final int M1() {
        return 0;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void O(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final void O1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(od2 od2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void P1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final om8 Q1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final hw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final void R1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U() {
        r60 r60Var = aje.X4;
        if (r60Var == null) {
            r60Var = new r60();
            aje.X4 = r60Var;
        }
        if (r60Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        byte b2 = this.a;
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
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b1() {
        byte b2 = this.a;
    }

    @Override
    public final void b2(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d0(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object f() {
        return e;
    }

    @Override
    public final void f0(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void h(Object obj, q3f q3fVar) {
        byte[] bytes = m36.d.b(rha.Companion.serializer(), (rha) obj).getBytes(zl1.a);
        bytes.getClass();
        q3fVar.a.write(bytes);
    }

    @Override
    public final void h0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final void i2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void j1(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final dhe k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final int l0() {
        return 0;
    }

    @Override
    public final g16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void l2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n() {
        byte b2 = this.a;
    }

    @Override
    public final boolean n0() {
        return true;
    }

    @Override
    public final boolean n1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final Object o0(FileInputStream fileInputStream) {
        try {
            m36 m36Var = m36.d;
            String str = new String(ntg.b(fileInputStream), zl1.a);
            dm5 dm5Var = m36Var.b;
            return (rha) m36Var.a(rha.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        byte b2 = this.a;
        return mq1.a(xa7Var);
    }

    @Override
    public final void p(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 5:
                return new ep7(un2Var.K(dp7.class));
            default:
                return new dp7(un2Var.e(opg.class));
        }
    }

    @Override
    public final boolean s() {
        return true;
    }

    @Override
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void t() {
        byte b2 = this.a;
    }

    @Override
    public final void t0() {
        byte b2 = this.a;
    }

    @Override
    public final void t1(ta7 ta7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
        byte b2 = this.a;
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void w0(od2 od2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void z(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final xa7 z0() {
        return null;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        byte b2 = this.a;
        e21.u(od2Var.getContext(), str);
    }

    public kl2(byte b2) {
        this.a = b2;
    }

    private final void C2() {
    }

    private final void C5() {
    }

    private final void D2() {
    }

    private final void D5() {
    }

    private final void E2() {
    }

    private final void E5() {
    }

    private final void I5() {
    }

    private final void J5() {
    }

    private final void K3() {
    }

    private final void K5() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void Q5() {
    }

    private final void R5() {
    }

    private final void S5() {
    }

    private final void t2() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    private final void x4() {
    }

    private final void y4() {
    }

    private final void z4() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void p0() {
    }

    private final void A2(od2 od2Var) {
    }

    private final void A3(od2 od2Var) {
    }

    private final void B2(od2 od2Var) {
    }

    private final void B3(od2 od2Var) {
    }

    private final void C3(od2 od2Var) {
    }

    private final void D3(od2 od2Var) {
    }

    private final void F2(od2 od2Var) {
    }

    private final void F5(int i) {
    }

    private final void G2(od2 od2Var) {
    }

    private final void G5(int i) {
    }

    private final void H2(od2 od2Var) {
    }

    private final void H5(int i) {
    }

    private final void J4(String str) {
    }

    private final void K4(String str) {
    }

    private final void L2(od2 od2Var) {
    }

    private final void L4(String str) {
    }

    private final void M2(od2 od2Var) {
    }

    private final void M5(xa7 xa7Var) {
    }

    private final void N2(od2 od2Var) {
    }

    private final void N5(xa7 xa7Var) {
    }

    private final void O5(xa7 xa7Var) {
    }

    private final void S4(od2 od2Var) {
    }

    private final void T4(od2 od2Var) {
    }

    private final void U2(od2 od2Var) {
    }

    private final void U4(od2 od2Var) {
    }

    private final void V2(od2 od2Var) {
    }

    private final void W2(od2 od2Var) {
    }

    private final void X2(ta7 ta7Var) {
    }

    private final void Y2(ta7 ta7Var) {
    }

    private final void Y4(od2 od2Var) {
    }

    private final void Z2(ta7 ta7Var) {
    }

    private final void Z3(od2 od2Var) {
    }

    private final void Z4(od2 od2Var) {
    }

    private final void a3(od2 od2Var) {
    }

    private final void a4(od2 od2Var) {
    }

    private final void a5(od2 od2Var) {
    }

    private final void b3(od2 od2Var) {
    }

    private final void b4(od2 od2Var) {
    }

    private final void b5(xa7 xa7Var) {
    }

    private final void c3(od2 od2Var) {
    }

    private final void c5(xa7 xa7Var) {
    }

    private final void d5(xa7 xa7Var) {
    }

    private final void e5(od2 od2Var) {
    }

    private final void f5(od2 od2Var) {
    }

    private final void g3(od2 od2Var) {
    }

    private final void g5(od2 od2Var) {
    }

    private final void h3(od2 od2Var) {
    }

    private final void i3(od2 od2Var) {
    }

    private final void i4(od2 od2Var) {
    }

    private final void j4(od2 od2Var) {
    }

    private final void k4(od2 od2Var) {
    }

    private final void k5(od2 od2Var) {
    }

    private final void l4(od2 od2Var) {
    }

    private final void l5(od2 od2Var) {
    }

    private final void m3(od2 od2Var) {
    }

    private final void m4(od2 od2Var) {
    }

    private final void m5(od2 od2Var) {
    }

    private final void n3(od2 od2Var) {
    }

    private final void n4(od2 od2Var) {
    }

    private final void o3(od2 od2Var) {
    }

    private final void o4(od2 od2Var) {
    }

    private final void p4(od2 od2Var) {
    }

    private final void q4(od2 od2Var) {
    }

    private final void u4(od2 od2Var) {
    }

    private final void v4(od2 od2Var) {
    }

    private final void w2(od2 od2Var) {
    }

    private final void w4(od2 od2Var) {
    }

    private final void x2(od2 od2Var) {
    }

    private final void y2(od2 od2Var) {
    }

    private final void y3(od2 od2Var) {
    }

    private final void z2(od2 od2Var) {
    }

    private final void z3(od2 od2Var) {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void M(TLRPC.Document document) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void q1(ofa ofaVar) {
    }

    @Override
    public final void u0(String str) {
    }

    private final void H3(od2 od2Var, int i) {
    }

    private final void I2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I3(od2 od2Var, int i) {
    }

    private final void J2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void J3(od2 od2Var, int i) {
    }

    private final void K2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M4(od2 od2Var, long j) {
    }

    private final void N4(od2 od2Var, long j) {
    }

    private final void O4(od2 od2Var, long j) {
    }

    private final void c4(String str, String str2) {
    }

    private final void d3(od2 od2Var, es0 es0Var) {
    }

    private final void d4(String str, String str2) {
    }

    private final void e3(od2 od2Var, es0 es0Var) {
    }

    private final void e4(String str, String str2) {
    }

    private final void f3(od2 od2Var, es0 es0Var) {
    }

    private final void h5(od2 od2Var, dc8 dc8Var) {
    }

    private final void i5(od2 od2Var, dc8 dc8Var) {
    }

    private final void j3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void j5(od2 od2Var, dc8 dc8Var) {
    }

    private final void k3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l3(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void n5(od2 od2Var, boolean z) {
    }

    private final void p5(od2 od2Var, boolean z) {
    }

    private final void q2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r5(od2 od2Var, boolean z) {
    }

    private final void s2(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(od2 od2Var, int i) {
    }

    private final void t3(od2 od2Var, int i) {
    }

    private final void t5(od2 od2Var, boolean z) {
    }

    private final void u3(od2 od2Var, int i) {
    }

    private final void v3(od2 od2Var, efc efcVar) {
    }

    private final void v5(od2 od2Var, boolean z) {
    }

    private final void w3(od2 od2Var, efc efcVar) {
    }

    private final void x3(od2 od2Var, efc efcVar) {
    }

    private final void x5(od2 od2Var, boolean z) {
    }

    @Override
    public final void j0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(x7c x7cVar, boolean z) {
    }

    private final void A4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void C4(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void N3(od2 od2Var, float f2, float f3) {
    }

    private final void O3(od2 od2Var, float f2, float f3) {
    }

    private final void P3(od2 od2Var, float f2, float f3) {
    }

    private final void R2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void S2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void T2(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void V4(od2 od2Var, float f2, float f3) {
    }

    private final void W4(od2 od2Var, float f2, float f3) {
    }

    private final void X4(od2 od2Var, float f2, float f3) {
    }

    private final void f4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void g4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void h4(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n2(od2 od2Var, float f2, float f3) {
    }

    private final void o2(od2 od2Var, float f2, float f3) {
    }

    private final void o5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void p2(od2 od2Var, float f2, float f3) {
    }

    private final void p3(od2 od2Var, int i, int i2) {
    }

    private final void q3(od2 od2Var, int i, int i2) {
    }

    private final void q5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void r3(od2 od2Var, int i, int i2) {
    }

    private final void r4(od2 od2Var, float f2, float f3) {
    }

    private final void s4(od2 od2Var, float f2, float f3) {
    }

    private final void s5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void t4(od2 od2Var, float f2, float f3) {
    }

    private final void u5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void w5(od2 od2Var, boolean z, boolean z2) {
    }

    private final void y5(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void C(CharSequence charSequence, String str, av1 av1Var) {
    }

    private final void D4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void E3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void E4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void F3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void F4(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void G3(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void G4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void H4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void I4(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void Q3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void R3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void S3(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Q4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R4(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V3(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void W3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void X3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void Y3(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    private final void O2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void P2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void Q2(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z5(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
