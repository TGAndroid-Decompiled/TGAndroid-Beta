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
public final class lpf implements ks2, fea, w8c, l61, h38, mkb, rt3, glc, dad, zl0, ewa, gd2, sb8 {
    public static lpf b;
    public static final lpf c = new lpf((byte) 1);
    public static final lpf d = new lpf((byte) 2);
    public static final lpf e = new lpf((byte) 4);
    public static final lpf f = new lpf((byte) 5);
    public static final lpf h = new lpf((byte) 6);
    public static final lpf n = new lpf((byte) 7);
    public static final lpf r = new lpf((byte) 8);
    public static final lpf s = new lpf((byte) 9);
    public static final lpf w = new lpf((byte) 10);
    public static final lpf x = new lpf((byte) 11);
    public static final lpf y = new lpf((byte) 12);
    public final byte a;

    public lpf(byte b2) {
        this.a = b2;
    }

    public static qk0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        qk0 qk0Var = new qk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = qk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (qk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    qk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return qk0Var;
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

    public static void U3(azd azdVar, xb6 xb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        bb4[] bb4VarArr;
        IInterface madVar;
        IInterface madVar2;
        synchronized (azdVar.G) {
            nxd nxdVar = (nxd) azdVar.G.remove(xb6Var);
            if (nxdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            bb4 bb4Var = null;
            nxdVar.b.k().b = null;
            if (z) {
                eye eyeVar = azdVar.B;
                if (eyeVar == null) {
                    bb4VarArr = null;
                } else {
                    bb4VarArr = eyeVar.b;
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
                        hef hefVar = (hef) azdVar.k();
                        kvd kvdVar = new kvd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = hefVar.R();
                        int i2 = asd.a;
                        R.writeInt(1);
                        int r2 = v4f.r(R, 20293);
                        v4f.q(R, 1, 4);
                        R.writeInt(2);
                        v4f.f(R, 3, nxdVar);
                        v4f.s(R, r2);
                        asd.c(R, kvdVar);
                        hefVar.V(R, 89);
                    }
                }
                hef hefVar2 = (hef) azdVar.k();
                wvd wvdVar = new wvd(taskCompletionSource);
                int i3 = nxd.c;
                IInterface queryLocalInterface = nxdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof imf) {
                    madVar = (imf) queryLocalInterface;
                } else {
                    madVar = new mad(nxdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = wvdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof n3f) {
                    madVar2 = (n3f) queryLocalInterface2;
                } else {
                    madVar2 = new mad(wvdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = hefVar2.R();
                int i4 = asd.a;
                R2.writeInt(1);
                int r3 = v4f.r(R2, 20293);
                v4f.q(R2, 1, 4);
                R2.writeInt(2);
                v4f.f(R2, 5, madVar.asBinder());
                v4f.f(R2, 6, madVar2.asBinder());
                v4f.s(R2, r3);
                hefVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(pm pmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int B(er4 er4Var) {
        String str = er4Var.t;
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
        pf6.i(a10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void C0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object D(tj9 tj9Var) {
        return null;
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(md2 md2Var) {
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
    public final void K0(md2 md2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(md2 md2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(md2 md2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(md2 md2Var) {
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
    public final boolean R1(u87 u87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(u87 u87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 1:
                Object j = sn2Var.j(new t59(nec.class, Executor.class));
                j.getClass();
                return new r74((Executor) j);
            case 4:
                return new tm7(sn2Var.H(sm7.class));
            default:
                return new sm7(sn2Var.e(tyd.class));
        }
    }

    @Override
    public final void X0(md2 md2Var) {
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
    public final void Z0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(md2 md2Var, float f2, float f3) {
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
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final lt3 c(ot3 ot3Var, er4 er4Var) {
        if (er4Var.x == null) {
            return null;
        }
        return new w64(new kt3(6001, new Exception()));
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
    public final void d0(u87 u87Var) {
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
    public final void e2(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final qt3 f(ot3 ot3Var, er4 er4Var) {
        return qt3.t;
    }

    @Override
    public final void f1(md2 md2Var, float f2, float f3) {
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
    public final void h0(md2 md2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i() {
        m50 m50Var = wtb.d5;
        if (m50Var == null) {
            m50Var = new m50();
            wtb.d5 = m50Var;
        }
        if (m50Var.i != null) {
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
    public final void j0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(u87 u87Var) {
        byte b2 = this.a;
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k(er4 er4Var) {
        String str = er4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final asb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(Object obj, pec pecVar) {
        tx4 a;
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
                m61 j = m61.j(0, bArr.length, bArr);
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
        Logger logger = pm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        pm2 pm2Var = new pm2(pecVar, a3);
        kp8Var.b(pm2Var);
        if (pm2Var.d > 0) {
            pm2Var.j();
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
    public final void m2(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.qk0 n(java.lang.String r27, defpackage.zf0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpf.n(java.lang.String, zf0, java.util.EnumMap):qk0");
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(r87 r87Var) {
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
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
                            kv5 n2 = pp8Var.t().n();
                            n2.getClass();
                            tn7Var.d(fp8Var2, kn2.m(n2));
                            break;
                        case 8:
                            fp8 fp8Var3 = new fp8(str);
                            m61 m = pp8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = lv5.b;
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
        } catch (xv5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(md2 md2Var, int i) {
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
    public final void r1(md2 md2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t(boolean z, float[] fArr) {
        m50 m50Var = wtb.d5;
        if (m50Var == null) {
            m50Var = new m50();
            wtb.d5 = m50Var;
        }
        m50Var.d(z, fArr);
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(md2 md2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final void v(md2 md2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final okb w(er4 er4Var) {
        char c2;
        String str = er4Var.t;
        List list = er4Var.w;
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
                    obj.d = new ku3(719, 575, 0, 719, 0, 575);
                    obj.e = new ju3(0, new int[]{0, -1, -16777216, -8421505}, os2.f(), os2.g());
                    obj.f = new pu3(H, H2);
                    return obj;
                case 1:
                    return new hea((byte) 12);
                case 2:
                    return new do4((byte) 19);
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
        pf6.i(a10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean w0(md2 md2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int x(er4 er4Var) {
        if (er4Var.x != null) {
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
    public final Object y(Uri uri, l93 l93Var) {
        return Long.valueOf(hic.W(new BufferedReader(new InputStreamReader(l93Var)).readLine()));
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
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

    private final void D1(md2 md2Var) {
    }

    private final void E1(md2 md2Var) {
    }

    private final void E2(md2 md2Var) {
    }

    private final void F0(md2 md2Var) {
    }

    private final void F2(md2 md2Var) {
    }

    private final void H0(md2 md2Var) {
    }

    private final void K2(md2 md2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(md2 md2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(md2 md2Var) {
    }

    private final void N2(md2 md2Var) {
    }

    private final void O2(md2 md2Var) {
    }

    private final void P1(md2 md2Var) {
    }

    private final void P2(md2 md2Var) {
    }

    private final void P3(u87 u87Var) {
    }

    private final void Q3(u87 u87Var) {
    }

    private final void R0(md2 md2Var) {
    }

    private final void S0(md2 md2Var) {
    }

    private final void S1(md2 md2Var) {
    }

    private final void S2(md2 md2Var) {
    }

    private final void T2(md2 md2Var) {
    }

    private final void c1(md2 md2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(md2 md2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(r87 r87Var) {
    }

    private final void g1(r87 r87Var) {
    }

    private final void g2(md2 md2Var) {
    }

    private final void i0(md2 md2Var) {
    }

    private final void i3(md2 md2Var) {
    }

    private final void j3(md2 md2Var) {
    }

    private final void m3(md2 md2Var) {
    }

    private final void n2(md2 md2Var) {
    }

    private final void n3(md2 md2Var) {
    }

    private final void o1(md2 md2Var) {
    }

    private final void o2(md2 md2Var) {
    }

    private final void o3(u87 u87Var) {
    }

    private final void p0(md2 md2Var) {
    }

    private final void p2(md2 md2Var) {
    }

    private final void p3(u87 u87Var) {
    }

    private final void q3(md2 md2Var) {
    }

    private final void r3(md2 md2Var) {
    }

    private final void s1(md2 md2Var) {
    }

    private final void t0(md2 md2Var) {
    }

    private final void u3(md2 md2Var) {
    }

    private final void v3(md2 md2Var) {
    }

    private final void z0(md2 md2Var) {
    }

    private final void A3(md2 md2Var, boolean z) {
    }

    private final void B1(md2 md2Var, gr0 gr0Var) {
    }

    private final void C1(md2 md2Var, gr0 gr0Var) {
    }

    private final void C3(md2 md2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void L0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(md2 md2Var, int i) {
    }

    private final void b0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void b2(md2 md2Var, int i) {
    }

    private final void c2(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(md2 md2Var, long j) {
    }

    private final void f2(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(md2 md2Var, long j) {
    }

    private final void s2(md2 md2Var, int i) {
    }

    private final void s3(md2 md2Var, r88 r88Var) {
    }

    private final void t2(md2 md2Var, int i) {
    }

    private final void t3(md2 md2Var, r88 r88Var) {
    }

    private final void w3(md2 md2Var, boolean z) {
    }

    private final void y3(md2 md2Var, boolean z) {
    }

    @Override
    public final void s(Looper looper, ol8 ol8Var) {
    }

    private final void B3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void D3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void I(md2 md2Var, float f2, float f3) {
    }

    private final void I2(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J(md2 md2Var, float f2, float f3) {
    }

    private final void J2(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(md2 md2Var, float f2, float f3) {
    }

    private final void R2(md2 md2Var, float f2, float f3) {
    }

    private final void W2(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X1(md2 md2Var, int i, int i2) {
    }

    private final void X2(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(md2 md2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(md2 md2Var, int i, int i2) {
    }

    private final void a1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(md2 md2Var, float f2, float f3) {
    }

    private final void l3(md2 md2Var, float f2, float f3) {
    }

    private final void w2(md2 md2Var, float f2, float f3) {
    }

    private final void x2(md2 md2Var, float f2, float f3) {
    }

    private final void x3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void z3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void Y2(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(md2 md2Var, float f2, float f3, boolean z) {
    }

    private final void r2(md2 md2Var, float f2, float f3, boolean z) {
    }

    private final void y2(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V0(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
