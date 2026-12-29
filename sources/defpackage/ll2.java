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
public final class ll2 implements sia, qs2, g1f, id2, q22, k50, my2, sff, z4g, an0, j0b {
    public final byte a;
    public static final ll2 b = new ll2((byte) 1);
    public static final ll2 c = new ll2((byte) 2);
    public static final ll2 d = new ll2((byte) 3);
    public static final lja e = new lja(null, null, null, null, null);
    public static final ll2 f = new ll2((byte) 5);
    public static final ll2 h = new ll2((byte) 6);
    public static final ll2 n = new ll2((byte) 7);
    public static final ll2 r = new ll2((byte) 8);
    public static final ll2 s = new ll2((byte) 9);
    public static final ll2 w = new ll2((byte) 10);
    public static final ll2 x = new ll2((byte) 11);
    public static final ll2 y = new ll2((byte) 12);
    public static final ll2 H = new ll2((byte) 13);

    public ll2() {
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
            throw new vnb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new vnb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void T5(qtg qtgVar, xe6 xe6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        tc4[] tc4VarArr;
        IInterface i5gVar;
        IInterface i5gVar2;
        synchronized (qtgVar.G) {
            esg esgVar = (esg) qtgVar.G.remove(xe6Var);
            if (esgVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            tc4 tc4Var = null;
            esgVar.b.j().b = null;
            if (z) {
                ssh sshVar = qtgVar.B;
                if (sshVar == null) {
                    tc4VarArr = null;
                } else {
                    tc4VarArr = sshVar.b;
                }
                if (tc4VarArr != null) {
                    int length = tc4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        tc4 tc4Var2 = tc4VarArr[i];
                        if ("location_updates_with_callback".equals(tc4Var2.a)) {
                            tc4Var = tc4Var2;
                            break;
                        }
                        i++;
                    }
                    if (tc4Var != null && tc4Var.b() >= 1) {
                        u8i u8iVar = (u8i) qtgVar.k();
                        bqg bqgVar = new bqg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = u8iVar.R();
                        int i2 = rmg.a;
                        R.writeInt(1);
                        int r2 = n0i.r(R, 20293);
                        n0i.q(R, 1, 4);
                        R.writeInt(2);
                        n0i.f(R, 3, esgVar);
                        n0i.s(R, r2);
                        rmg.c(R, bqgVar);
                        u8iVar.V(R, 89);
                    }
                }
                u8i u8iVar2 = (u8i) qtgVar.k();
                nqg nqgVar = new nqg(taskCompletionSource);
                int i3 = esg.c;
                IInterface queryLocalInterface = esgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof vgi) {
                    i5gVar = (vgi) queryLocalInterface;
                } else {
                    i5gVar = new i5g(esgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = nqgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof byh) {
                    i5gVar2 = (byh) queryLocalInterface2;
                } else {
                    i5gVar2 = new i5g(nqgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = u8iVar2.R();
                int i4 = rmg.a;
                R2.writeInt(1);
                int r3 = n0i.r(R2, 20293);
                n0i.q(R2, 1, 4);
                R2.writeInt(2);
                n0i.f(R2, 5, i5gVar.asBinder());
                n0i.f(R2, 6, i5gVar2.asBinder());
                n0i.s(R2, r3);
                u8iVar2.V(R2, 59);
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
            ej6.j(mob.j(i, "Margin too large: "));
            return null;
        }
        ej6.j(mob.j(i, "Negative margin is not allowed: "));
        return null;
    }

    @Override
    public final void A(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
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
    public final void D1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(pd2 pd2Var) {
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
    public final boolean G() {
        return false;
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(pd2 pd2Var) {
        byte b2 = this.a;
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
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void J1() {
        byte b2 = this.a;
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final defpackage.ol0 L0(java.lang.String r30, defpackage.ah0 r31, java.util.EnumMap r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll2.L0(java.lang.String, ah0, java.util.EnumMap):ol0");
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final void M0(boolean z, float[] fArr) {
        r60 r60Var = yle.X4;
        if (r60Var == null) {
            r60Var = new r60();
            yle.X4 = r60Var;
        }
        r60Var.d(z, fArr);
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final int N1() {
        return 0;
    }

    @Override
    public final void O(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int P(pd2 pd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void P1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final void Q1(pd2 pd2Var) {
        byte b2 = this.a;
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
    public final go8 R1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void S(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T() {
        r60 r60Var = yle.X4;
        if (r60Var == null) {
            r60Var = new r60();
            yle.X4 = r60Var;
        }
        if (r60Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void T0(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Y0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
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
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void b1() {
        byte b2 = this.a;
    }

    @Override
    public final void b2(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c0(dc7 dc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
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
    public final void e0(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object f() {
        return e;
    }

    @Override
    public final void f1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final void g0(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void h(Object obj, i7f i7fVar) {
        byte[] bytes = n36.d.b(lja.Companion.serializer(), (lja) obj).getBytes(am1.a);
        bytes.getClass();
        i7fVar.a.write(bytes);
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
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
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(pd2 pd2Var, float f2, float f3) {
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
    public final int k0() {
        return 0;
    }

    @Override
    public final void k1(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final zje k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final void l2(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m0() {
        return true;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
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
    public final Object n0(FileInputStream fileInputStream) {
        try {
            n36 n36Var = n36.d;
            String str = new String(hxg.b(fileInputStream), am1.a);
            fm5 fm5Var = n36Var.b;
            return (lja) n36Var.a(lja.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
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
    public final boolean o1(dc7 dc7Var) {
        byte b2 = this.a;
        return oq1.a(dc7Var);
    }

    @Override
    public final void p(pd2 pd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 5:
                return new jq7(vn2Var.K(iq7.class));
            default:
                return new iq7(vn2Var.e(jtg.class));
        }
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s() {
        return true;
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void t() {
        byte b2 = this.a;
    }

    @Override
    public final void t1(zb7 zb7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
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
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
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
    public final void w0(pd2 pd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void z(pd2 pd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        byte b2 = this.a;
        f21.u(pd2Var.getContext(), str);
    }

    public ll2(byte b2) {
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
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void U1() {
    }

    @Override
    public final void o0() {
    }

    private final void A2(pd2 pd2Var) {
    }

    private final void A3(pd2 pd2Var) {
    }

    private final void B2(pd2 pd2Var) {
    }

    private final void B3(pd2 pd2Var) {
    }

    private final void C3(pd2 pd2Var) {
    }

    private final void D3(pd2 pd2Var) {
    }

    private final void F2(pd2 pd2Var) {
    }

    private final void F5(int i) {
    }

    private final void G2(pd2 pd2Var) {
    }

    private final void G5(int i) {
    }

    private final void H2(pd2 pd2Var) {
    }

    private final void H5(int i) {
    }

    private final void J4(String str) {
    }

    private final void K4(String str) {
    }

    private final void L2(pd2 pd2Var) {
    }

    private final void L4(String str) {
    }

    private final void M2(pd2 pd2Var) {
    }

    private final void M5(dc7 dc7Var) {
    }

    private final void N2(pd2 pd2Var) {
    }

    private final void N5(dc7 dc7Var) {
    }

    private final void O5(dc7 dc7Var) {
    }

    private final void S4(pd2 pd2Var) {
    }

    private final void T4(pd2 pd2Var) {
    }

    private final void U2(pd2 pd2Var) {
    }

    private final void U4(pd2 pd2Var) {
    }

    private final void V2(pd2 pd2Var) {
    }

    private final void W2(pd2 pd2Var) {
    }

    private final void X2(zb7 zb7Var) {
    }

    private final void Y2(zb7 zb7Var) {
    }

    private final void Y4(pd2 pd2Var) {
    }

    private final void Z2(zb7 zb7Var) {
    }

    private final void Z3(pd2 pd2Var) {
    }

    private final void Z4(pd2 pd2Var) {
    }

    private final void a3(pd2 pd2Var) {
    }

    private final void a4(pd2 pd2Var) {
    }

    private final void a5(pd2 pd2Var) {
    }

    private final void b3(pd2 pd2Var) {
    }

    private final void b4(pd2 pd2Var) {
    }

    private final void b5(dc7 dc7Var) {
    }

    private final void c3(pd2 pd2Var) {
    }

    private final void c5(dc7 dc7Var) {
    }

    private final void d5(dc7 dc7Var) {
    }

    private final void e5(pd2 pd2Var) {
    }

    private final void f5(pd2 pd2Var) {
    }

    private final void g3(pd2 pd2Var) {
    }

    private final void g5(pd2 pd2Var) {
    }

    private final void h3(pd2 pd2Var) {
    }

    private final void i3(pd2 pd2Var) {
    }

    private final void i4(pd2 pd2Var) {
    }

    private final void j4(pd2 pd2Var) {
    }

    private final void k4(pd2 pd2Var) {
    }

    private final void k5(pd2 pd2Var) {
    }

    private final void l4(pd2 pd2Var) {
    }

    private final void l5(pd2 pd2Var) {
    }

    private final void m3(pd2 pd2Var) {
    }

    private final void m4(pd2 pd2Var) {
    }

    private final void m5(pd2 pd2Var) {
    }

    private final void n3(pd2 pd2Var) {
    }

    private final void n4(pd2 pd2Var) {
    }

    private final void o3(pd2 pd2Var) {
    }

    private final void o4(pd2 pd2Var) {
    }

    private final void p4(pd2 pd2Var) {
    }

    private final void q4(pd2 pd2Var) {
    }

    private final void u4(pd2 pd2Var) {
    }

    private final void v4(pd2 pd2Var) {
    }

    private final void w2(pd2 pd2Var) {
    }

    private final void w4(pd2 pd2Var) {
    }

    private final void x2(pd2 pd2Var) {
    }

    private final void y2(pd2 pd2Var) {
    }

    private final void y3(pd2 pd2Var) {
    }

    private final void z2(pd2 pd2Var) {
    }

    private final void z3(pd2 pd2Var) {
    }

    @Override
    public final void B(String str) {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void c2(String str) {
    }

    @Override
    public final void f0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void q1(hha hhaVar) {
    }

    @Override
    public final void t0(String str) {
    }

    private final void H3(pd2 pd2Var, int i) {
    }

    private final void I2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I3(pd2 pd2Var, int i) {
    }

    private final void J2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void J3(pd2 pd2Var, int i) {
    }

    private final void K2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M4(pd2 pd2Var, long j) {
    }

    private final void N4(pd2 pd2Var, long j) {
    }

    private final void O4(pd2 pd2Var, long j) {
    }

    private final void c4(String str, String str2) {
    }

    private final void d3(pd2 pd2Var, es0 es0Var) {
    }

    private final void d4(String str, String str2) {
    }

    private final void e3(pd2 pd2Var, es0 es0Var) {
    }

    private final void e4(String str, String str2) {
    }

    private final void f3(pd2 pd2Var, es0 es0Var) {
    }

    private final void h5(pd2 pd2Var, f18 f18Var) {
    }

    private final void i5(pd2 pd2Var, f18 f18Var) {
    }

    private final void j3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void j5(pd2 pd2Var, f18 f18Var) {
    }

    private final void k3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void l3(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void n5(pd2 pd2Var, boolean z) {
    }

    private final void p5(pd2 pd2Var, boolean z) {
    }

    private final void q2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r5(pd2 pd2Var, boolean z) {
    }

    private final void s2(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(pd2 pd2Var, int i) {
    }

    private final void t3(pd2 pd2Var, int i) {
    }

    private final void t5(pd2 pd2Var, boolean z) {
    }

    private final void u3(pd2 pd2Var, int i) {
    }

    private final void v3(pd2 pd2Var, whc whcVar) {
    }

    private final void v5(pd2 pd2Var, boolean z) {
    }

    private final void w3(pd2 pd2Var, whc whcVar) {
    }

    private final void x3(pd2 pd2Var, whc whcVar) {
    }

    private final void x5(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(oac oacVar, boolean z) {
    }

    private final void A4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void C4(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void N3(pd2 pd2Var, float f2, float f3) {
    }

    private final void O3(pd2 pd2Var, float f2, float f3) {
    }

    private final void P3(pd2 pd2Var, float f2, float f3) {
    }

    private final void R2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void S2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void T2(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    private final void V4(pd2 pd2Var, float f2, float f3) {
    }

    private final void W4(pd2 pd2Var, float f2, float f3) {
    }

    private final void X4(pd2 pd2Var, float f2, float f3) {
    }

    private final void f4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void g4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void h4(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n2(pd2 pd2Var, float f2, float f3) {
    }

    private final void o2(pd2 pd2Var, float f2, float f3) {
    }

    private final void o5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void p2(pd2 pd2Var, float f2, float f3) {
    }

    private final void p3(pd2 pd2Var, int i, int i2) {
    }

    private final void q3(pd2 pd2Var, int i, int i2) {
    }

    private final void q5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void r3(pd2 pd2Var, int i, int i2) {
    }

    private final void r4(pd2 pd2Var, float f2, float f3) {
    }

    private final void s4(pd2 pd2Var, float f2, float f3) {
    }

    private final void s5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void t4(pd2 pd2Var, float f2, float f3) {
    }

    private final void u5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void w5(pd2 pd2Var, boolean z, boolean z2) {
    }

    private final void y5(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
    }

    private final void D4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void E3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void E4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void F3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void F4(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    private final void G3(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    private final void G4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void H4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void I4(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    private final void Q3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void R3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void S3(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Q4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R4(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V3(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void W3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void X3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void Y3(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    private final void O2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void P2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    private final void Q2(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void A5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z5(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
