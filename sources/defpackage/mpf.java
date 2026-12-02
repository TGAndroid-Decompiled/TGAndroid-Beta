package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class mpf implements js2, fea, w8c, k61, h38, mkb, qt3, glc, ead, yl0, ewa, fd2, sb8 {
    public static mpf b;
    public static final mpf c = new mpf((byte) 1);
    public static final mpf d = new mpf((byte) 2);
    public static final mpf e = new mpf((byte) 4);
    public static final mpf f = new mpf((byte) 5);
    public static final mpf h = new mpf((byte) 6);
    public static final mpf n = new mpf((byte) 7);
    public static final mpf r = new mpf((byte) 8);
    public static final mpf s = new mpf((byte) 9);
    public static final mpf w = new mpf((byte) 10);
    public static final mpf x = new mpf((byte) 11);
    public static final mpf y = new mpf((byte) 12);
    public final byte a;

    public mpf(byte b2) {
        this.a = b2;
    }

    public static pk0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        pk0 pk0Var = new pk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = pk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (pk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    pk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return pk0Var;
    }

    public static byte[][] O3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void R3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new njb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new njb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void U3(bzd bzdVar, wb6 wb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        bb4[] bb4VarArr;
        IInterface nadVar;
        IInterface nadVar2;
        synchronized (bzdVar.G) {
            oxd oxdVar = (oxd) bzdVar.G.remove(wb6Var);
            if (oxdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            bb4 bb4Var = null;
            oxdVar.b.j().b = null;
            if (z) {
                fye fyeVar = bzdVar.B;
                if (fyeVar == null) {
                    bb4VarArr = null;
                } else {
                    bb4VarArr = fyeVar.b;
                }
                if (bb4VarArr != null) {
                    int length = bb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        bb4 bb4Var2 = bb4VarArr[i];
                        if ("location_updates_with_callback".equals(bb4Var2.a)) {
                            bb4Var = bb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (bb4Var != null && bb4Var.b() >= 1) {
                        ief iefVar = (ief) bzdVar.k();
                        lvd lvdVar = new lvd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = iefVar.R();
                        int i2 = bsd.a;
                        R.writeInt(1);
                        int r2 = w4f.r(R, 20293);
                        w4f.q(R, 1, 4);
                        R.writeInt(2);
                        w4f.f(R, 3, oxdVar);
                        w4f.s(R, r2);
                        bsd.c(R, lvdVar);
                        iefVar.V(R, 89);
                    }
                }
                ief iefVar2 = (ief) bzdVar.k();
                xvd xvdVar = new xvd(taskCompletionSource);
                int i3 = oxd.c;
                IInterface queryLocalInterface = oxdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof jmf) {
                    nadVar = (jmf) queryLocalInterface;
                } else {
                    nadVar = new nad(oxdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = xvdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof o3f) {
                    nadVar2 = (o3f) queryLocalInterface2;
                } else {
                    nadVar2 = new nad(xvdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = iefVar2.R();
                int i4 = bsd.a;
                R2.writeInt(1);
                int r3 = w4f.r(R2, 20293);
                w4f.q(R2, 1, 4);
                R2.writeInt(2);
                w4f.f(R2, 5, nadVar.asBinder());
                w4f.f(R2, 6, nadVar2.asBinder());
                w4f.s(R2, r3);
                iefVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(om omVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int B(dr4 dr4Var) {
        String str = dr4Var.t;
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
        of6.i(z00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void C0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object D(tj9 tj9Var) {
        return null;
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ij8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String M0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(ld2 ld2Var, r88 r88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(ld2 ld2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final boolean R1(t87 t87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(t87 t87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new t59(nec.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            case 4:
                return new tm7(rn2Var.H(sm7.class));
            default:
                return new sm7(rn2Var.e(uyd.class));
        }
    }

    @Override
    public final void X0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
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
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final kt3 c(nt3 nt3Var, dr4 dr4Var) {
        if (dr4Var.x == null) {
            return null;
        }
        return new v64(new jt3(6001, new Exception()));
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(t87 t87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final Object e() {
        return new tn7(true);
    }

    @Override
    public final void e2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final pt3 f(nt3 nt3Var, dr4 dr4Var) {
        return pt3.t;
    }

    @Override
    public final void f1(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void h() {
        byte b2 = this.a;
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i() {
        l50 l50Var = xtb.d5;
        if (l50Var == null) {
            l50Var = new l50();
            xtb.d5 = l50Var;
        }
        if (l50Var.i != null) {
            return true;
        }
        return false;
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
    public final byte[] j(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void j0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(t87 t87Var) {
        byte b2 = this.a;
        return cq1.a(t87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k(dr4 dr4Var) {
        String str = dr4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final asb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(Object obj, pec pecVar) {
        sx4 a;
        Map a2 = ((tn7) obj).a();
        ip8 n2 = kp8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((fp8) entry.getKey()).a;
            if (value instanceof Boolean) {
                np8 v = pp8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((pp8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                np8 v2 = pp8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((pp8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                np8 v3 = pp8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((pp8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                np8 v4 = pp8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((pp8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                np8 v5 = pp8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((pp8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                np8 v6 = pp8.v();
                v6.c();
                ((pp8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                np8 v7 = pp8.v();
                lp8 o = mp8.o();
                o.c();
                ((mp8) o.b).l((Set) value);
                v7.c();
                ((pp8) v7.b).D((mp8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                np8 v8 = pp8.v();
                byte[] bArr = (byte[]) value;
                l61 j = l61.j(0, bArr.length, bArr);
                v8.c();
                ((pp8) v8.b).x(j);
                a = v8.a();
            } else {
                knb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((kp8) n2.b).m().put(str, (pp8) a);
        }
        kp8 kp8Var = (kp8) n2.a();
        int a3 = kp8Var.a(null);
        Logger logger = om2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        om2 om2Var = new om2(pecVar, a3);
        kp8Var.b(om2Var);
        if (om2Var.d > 0) {
            om2Var.j();
        }
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void m2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.pk0 n(java.lang.String r27, defpackage.yf0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpf.n(java.lang.String, yf0, java.util.EnumMap):pk0");
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(q87 q87Var) {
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
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            kp8 o = kp8.o(fileInputStream);
            tn7 tn7Var = new tn7(false);
            gp8[] gp8VarArr = (gp8[]) Arrays.copyOf(new gp8[0], 0);
            tn7Var.b();
            if (gp8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    pp8 pp8Var = (pp8) entry.getValue();
                    str.getClass();
                    pp8Var.getClass();
                    int u = pp8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = hp8.a[op8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            tn7Var.d(new fp8(str), Boolean.valueOf(pp8Var.l()));
                            break;
                        case 2:
                            tn7Var.d(new fp8(str), Float.valueOf(pp8Var.p()));
                            break;
                        case 3:
                            tn7Var.d(new fp8(str), Double.valueOf(pp8Var.o()));
                            break;
                        case 4:
                            tn7Var.d(new fp8(str), Integer.valueOf(pp8Var.q()));
                            break;
                        case 5:
                            tn7Var.d(new fp8(str), Long.valueOf(pp8Var.r()));
                            break;
                        case 6:
                            fp8 fp8Var = new fp8(str);
                            String s2 = pp8Var.s();
                            s2.getClass();
                            tn7Var.d(fp8Var, s2);
                            break;
                        case 7:
                            fp8 fp8Var2 = new fp8(str);
                            jv5 n2 = pp8Var.t().n();
                            n2.getClass();
                            tn7Var.d(fp8Var2, jn2.m(n2));
                            break;
                        case 8:
                            fp8 fp8Var3 = new fp8(str);
                            l61 m = pp8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = kv5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            tn7Var.d(fp8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new tn7(new LinkedHashMap(tn7Var.a()), true);
            }
            gp8 gp8Var = gp8VarArr[0];
            throw null;
        } catch (wv5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t(boolean z, float[] fArr) {
        l50 l50Var = xtb.d5;
        if (l50Var == null) {
            l50Var = new l50();
            xtb.d5 = l50Var;
        }
        l50Var.d(z, fArr);
    }

    @Override
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k11.u(ld2Var.getContext(), str);
    }

    @Override
    public final void v(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final okb w(dr4 dr4Var) {
        char c2;
        String str = dr4Var.t;
        List list = dr4Var.w;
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
                    d38 d38Var = new d38((byte[]) list.get(0));
                    int H = d38Var.H();
                    int H2 = d38Var.H();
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
                    obj.d = new ju3(719, 575, 0, 719, 0, 575);
                    obj.e = new iu3(0, new int[]{0, -1, -16777216, -8421505}, ns2.f(), ns2.g());
                    obj.f = new ou3(H, H2);
                    return obj;
                case 1:
                    return new hea((byte) 12);
                case 2:
                    return new co4((byte) 19);
                case 3:
                    return new qib((byte) 7);
                case 4:
                    return new qdc(list);
                case 5:
                    return new qva(list);
                case 6:
                    return new jtc(list);
                case 7:
                    return new bkb();
                case '\b':
                    return new ncc();
            }
        }
        of6.i(z00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int x(dr4 dr4Var) {
        if (dr4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final Object y(Uri uri, k93 k93Var) {
        return Long.valueOf(hic.W(new BufferedReader(new InputStreamReader(k93Var)).readLine()));
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    private final void D0() {
    }

    private final void E0() {
    }

    private final void E3() {
    }

    private final void F3() {
    }

    private final void I3() {
    }

    private final void J3() {
    }

    private final void M3() {
    }

    private final void N3() {
    }

    private final void S3() {
    }

    private final void T3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void e0() {
    }

    private final void f0() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void D1(ld2 ld2Var) {
    }

    private final void E1(ld2 ld2Var) {
    }

    private final void E2(ld2 ld2Var) {
    }

    private final void F0(ld2 ld2Var) {
    }

    private final void F2(ld2 ld2Var) {
    }

    private final void H0(ld2 ld2Var) {
    }

    private final void K2(ld2 ld2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(ld2 ld2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(ld2 ld2Var) {
    }

    private final void N2(ld2 ld2Var) {
    }

    private final void O2(ld2 ld2Var) {
    }

    private final void P1(ld2 ld2Var) {
    }

    private final void P2(ld2 ld2Var) {
    }

    private final void P3(t87 t87Var) {
    }

    private final void Q3(t87 t87Var) {
    }

    private final void R0(ld2 ld2Var) {
    }

    private final void S0(ld2 ld2Var) {
    }

    private final void S1(ld2 ld2Var) {
    }

    private final void S2(ld2 ld2Var) {
    }

    private final void T2(ld2 ld2Var) {
    }

    private final void c1(ld2 ld2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(ld2 ld2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(q87 q87Var) {
    }

    private final void g1(q87 q87Var) {
    }

    private final void g2(ld2 ld2Var) {
    }

    private final void i0(ld2 ld2Var) {
    }

    private final void i3(ld2 ld2Var) {
    }

    private final void j3(ld2 ld2Var) {
    }

    private final void m3(ld2 ld2Var) {
    }

    private final void n2(ld2 ld2Var) {
    }

    private final void n3(ld2 ld2Var) {
    }

    private final void o1(ld2 ld2Var) {
    }

    private final void o2(ld2 ld2Var) {
    }

    private final void o3(t87 t87Var) {
    }

    private final void p0(ld2 ld2Var) {
    }

    private final void p2(ld2 ld2Var) {
    }

    private final void p3(t87 t87Var) {
    }

    private final void q3(ld2 ld2Var) {
    }

    private final void r3(ld2 ld2Var) {
    }

    private final void s1(ld2 ld2Var) {
    }

    private final void t0(ld2 ld2Var) {
    }

    private final void u3(ld2 ld2Var) {
    }

    private final void v3(ld2 ld2Var) {
    }

    private final void z0(ld2 ld2Var) {
    }

    private final void A3(ld2 ld2Var, boolean z) {
    }

    private final void B1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void C1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void C3(ld2 ld2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void L0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(ld2 ld2Var, int i) {
    }

    private final void b0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void b2(ld2 ld2Var, int i) {
    }

    private final void c2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(ld2 ld2Var, long j) {
    }

    private final void f2(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(ld2 ld2Var, long j) {
    }

    private final void s2(ld2 ld2Var, int i) {
    }

    private final void s3(ld2 ld2Var, r88 r88Var) {
    }

    private final void t2(ld2 ld2Var, int i) {
    }

    private final void t3(ld2 ld2Var, r88 r88Var) {
    }

    private final void w3(ld2 ld2Var, boolean z) {
    }

    private final void y3(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void s(Looper looper, ol8 ol8Var) {
    }

    private final void B3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void D3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void I(ld2 ld2Var, float f2, float f3) {
    }

    private final void I2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J(ld2 ld2Var, float f2, float f3) {
    }

    private final void J2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(ld2 ld2Var, float f2, float f3) {
    }

    private final void R2(ld2 ld2Var, float f2, float f3) {
    }

    private final void W2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X1(ld2 ld2Var, int i, int i2) {
    }

    private final void X2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(ld2 ld2Var, int i, int i2) {
    }

    private final void a1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(ld2 ld2Var, float f2, float f3) {
    }

    private final void l3(ld2 ld2Var, float f2, float f3) {
    }

    private final void w2(ld2 ld2Var, float f2, float f3) {
    }

    private final void x2(ld2 ld2Var, float f2, float f3) {
    }

    private final void x3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void z3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void Y2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void r2(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void y2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
