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
public final class utf implements et2, sha, edc, y61, w68, rob, ou3, npc, led, jm0, d0b, sd2, if8 {
    public static utf b;
    public static final utf c = new utf((byte) 1);
    public static final utf d = new utf((byte) 2);
    public static final utf e = new utf((byte) 4);
    public static final utf f = new utf((byte) 5);
    public static final utf h = new utf((byte) 6);
    public static final utf n = new utf((byte) 7);
    public static final utf r = new utf((byte) 8);
    public static final utf s = new utf((byte) 9);
    public static final utf w = new utf((byte) 10);
    public static final utf x = new utf((byte) 11);
    public static final utf y = new utf((byte) 12);
    public final byte a;

    public utf(byte b2) {
        this.a = b2;
    }

    public static byte[][] R3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void U3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new snb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new snb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void X3(i3e i3eVar, oe6 oe6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        xb4[] xb4VarArr;
        IInterface uedVar;
        IInterface uedVar2;
        synchronized (i3eVar.G) {
            w1e w1eVar = (w1e) i3eVar.G.remove(oe6Var);
            if (w1eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            xb4 xb4Var = null;
            w1eVar.b.j().b = null;
            if (z) {
                n2f n2fVar = i3eVar.B;
                if (n2fVar == null) {
                    xb4VarArr = null;
                } else {
                    xb4VarArr = n2fVar.b;
                }
                if (xb4VarArr != null) {
                    int length = xb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        xb4 xb4Var2 = xb4VarArr[i];
                        if ("location_updates_with_callback".equals(xb4Var2.a)) {
                            xb4Var = xb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (xb4Var != null && xb4Var.b() >= 1) {
                        pif pifVar = (pif) i3eVar.k();
                        tzd tzdVar = new tzd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = pifVar.R();
                        int i2 = iwd.a;
                        R.writeInt(1);
                        int r2 = m9f.r(R, 20293);
                        m9f.q(R, 1, 4);
                        R.writeInt(2);
                        m9f.f(R, 3, w1eVar);
                        m9f.s(R, r2);
                        iwd.c(R, tzdVar);
                        pifVar.V(R, 89);
                    }
                }
                pif pifVar2 = (pif) i3eVar.k();
                f0e f0eVar = new f0e(taskCompletionSource);
                int i3 = w1e.c;
                IInterface queryLocalInterface = w1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof rqf) {
                    uedVar = (rqf) queryLocalInterface;
                } else {
                    uedVar = new ued(w1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = f0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof w7f) {
                    uedVar2 = (w7f) queryLocalInterface2;
                } else {
                    uedVar2 = new ued(f0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = pifVar2.R();
                int i4 = iwd.a;
                R2.writeInt(1);
                int r3 = m9f.r(R2, 20293);
                m9f.q(R2, 1, 4);
                R2.writeInt(2);
                m9f.f(R2, 5, uedVar.asBinder());
                m9f.f(R2, 6, uedVar2.asBinder());
                m9f.s(R2, r3);
                pifVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static bl0 z(byte[][] bArr, int i) {
        int i2 = i << 1;
        bl0 bl0Var = new bl0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = bl0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (bl0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    bl0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return bl0Var;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(ab7 ab7Var) {
        byte b2 = this.a;
        return ds1.a(ab7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final gwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void D0() {
        byte b2 = this.a;
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new m99(ric.class, Executor.class));
                l.getClass();
                return new n84((Executor) l);
            case 4:
                return new dp7(mo2Var.H(cp7.class));
            default:
                return new cp7(mo2Var.e(b3e.class));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final xm8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(String str, String str2) {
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
    public final void b0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final iu3 c(lu3 lu3Var, hs4 hs4Var) {
        if (hs4Var.x == null) {
            return null;
        }
        return new s74(new hu3(6001, new Exception()));
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new dq7(true);
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final nu3 e(lu3 lu3Var, hs4 hs4Var) {
        return nu3.t;
    }

    @Override
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f2(ab7 ab7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean g(hs4 hs4Var) {
        String str = hs4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final void h(Object obj, tic ticVar) {
        zy4 a;
        Map a2 = ((dq7) obj).a();
        ws8 n2 = ys8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((ts8) entry.getKey()).a;
            if (value instanceof Boolean) {
                bt8 v = dt8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((dt8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                bt8 v2 = dt8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((dt8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                bt8 v3 = dt8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((dt8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                bt8 v4 = dt8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((dt8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                bt8 v5 = dt8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((dt8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                bt8 v6 = dt8.v();
                v6.c();
                ((dt8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                bt8 v7 = dt8.v();
                zs8 o = at8.o();
                o.c();
                ((at8) o.b).l((Set) value);
                v7.c();
                ((dt8) v7.b).D((at8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                bt8 v8 = dt8.v();
                byte[] bArr = (byte[]) value;
                z61 j = z61.j(0, bArr.length, bArr);
                v8.c();
                ((dt8) v8.b).x(j);
                a = v8.a();
            } else {
                prb.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ys8) n2.b).m().put(str, (dt8) a);
        }
        ys8 ys8Var = (ys8) n2.a();
        int a3 = ys8Var.a(null);
        Logger logger = jn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jn2 jn2Var = new jn2(ticVar, a3);
        ys8Var.b(jn2Var);
        if (jn2Var.d > 0) {
            jn2Var.j();
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.bl0 i(java.lang.String r27, defpackage.kg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utf.i(java.lang.String, kg0, java.util.EnumMap):bl0");
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        x50 x50Var = cyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            cyb.X4 = x50Var;
        }
        if (x50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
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
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            ys8 o = ys8.o(fileInputStream);
            dq7 dq7Var = new dq7(false);
            us8[] us8VarArr = (us8[]) Arrays.copyOf(new us8[0], 0);
            dq7Var.b();
            if (us8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    dt8 dt8Var = (dt8) entry.getValue();
                    str.getClass();
                    dt8Var.getClass();
                    int u = dt8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = vs8.a[ct8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            dq7Var.d(new ts8(str), Boolean.valueOf(dt8Var.l()));
                            break;
                        case 2:
                            dq7Var.d(new ts8(str), Float.valueOf(dt8Var.p()));
                            break;
                        case 3:
                            dq7Var.d(new ts8(str), Double.valueOf(dt8Var.o()));
                            break;
                        case 4:
                            dq7Var.d(new ts8(str), Integer.valueOf(dt8Var.q()));
                            break;
                        case 5:
                            dq7Var.d(new ts8(str), Long.valueOf(dt8Var.r()));
                            break;
                        case 6:
                            ts8 ts8Var = new ts8(str);
                            String s2 = dt8Var.s();
                            s2.getClass();
                            dq7Var.d(ts8Var, s2);
                            break;
                        case 7:
                            ts8 ts8Var2 = new ts8(str);
                            xx5 n2 = dt8Var.t().n();
                            n2.getClass();
                            dq7Var.d(ts8Var2, eo2.m(n2));
                            break;
                        case 8:
                            ts8 ts8Var3 = new ts8(str);
                            z61 m = dt8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = yx5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            dq7Var.d(ts8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new dq7(new LinkedHashMap(dq7Var.a()), true);
            }
            us8 us8Var = us8VarArr[0];
            throw null;
        } catch (ly5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void l0(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int o(hs4 hs4Var) {
        if (hs4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final tob p(hs4 hs4Var) {
        char c2;
        String str = hs4Var.t;
        List list = hs4Var.w;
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
                    s68 s68Var = new s68((byte[]) list.get(0));
                    int H = s68Var.H();
                    int H2 = s68Var.H();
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
                    obj.d = new hv3(719, 575, 0, 719, 0, 575);
                    obj.e = new gv3(0, new int[]{0, -1, -16777216, -8421505}, it2.g(), it2.h());
                    obj.f = new mv3(H, H2);
                    return obj;
                case 1:
                    return new o9d((byte) 12);
                case 2:
                    return new wl4((byte) 21);
                case 3:
                    return new qgc((byte) 5);
                case 4:
                    return new uhc(list);
                case 5:
                    return new pza(list);
                case 6:
                    return new qxc(list);
                case 7:
                    return new gob();
                case '\b':
                    return new xgc();
            }
        }
        gi6.j(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        return Long.valueOf(nmc.W(new BufferedReader(new InputStreamReader(ga3Var)).readLine()));
    }

    @Override
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void s2() {
        byte b2 = this.a;
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u() {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        x50 x50Var = cyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            cyb.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override
    public final Object w(dn9 dn9Var) {
        return null;
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final int y(hs4 hs4Var) {
        String str = hs4Var.t;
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
        gi6.j(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z2() {
        byte b2 = this.a;
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void S() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void p0() {
    }

    private final void q0() {
    }

    private final void r2() {
    }

    private final void v2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void A3(yd2 yd2Var) {
    }

    private final void C1(yd2 yd2Var) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void J2(yd2 yd2Var) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L0(yd2 yd2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void Q2(yd2 yd2Var) {
    }

    private final void R2(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void S3(ab7 ab7Var) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void T3(ab7 ab7Var) {
    }

    private final void U(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void U2(yd2 yd2Var) {
    }

    private final void V(yd2 yd2Var) {
    }

    private final void V0(xa7 xa7Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y0(xa7 xa7Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void d1(yd2 yd2Var) {
    }

    private final void e2(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void h3(String str) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(String str) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m0(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r1(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void s3(yd2 yd2Var) {
    }

    private final void t3(ab7 ab7Var) {
    }

    private final void u3(ab7 ab7Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void w3(yd2 yd2Var) {
    }

    private final void x1(yd2 yd2Var) {
    }

    private final void z3(yd2 yd2Var) {
    }

    private final void B0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void B3(yd2 yd2Var, boolean z) {
    }

    private final void D3(yd2 yd2Var, boolean z) {
    }

    private final void F(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void F3(yd2 yd2Var, boolean z) {
    }

    private final void H3(yd2 yd2Var, boolean z) {
    }

    private final void I(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void P1(yd2 yd2Var, int i) {
    }

    private final void R1(yd2 yd2Var, int i) {
    }

    private final void T1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void U1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void j3(yd2 yd2Var, long j) {
    }

    private final void k3(yd2 yd2Var, long j) {
    }

    private final void l1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void m1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void o2(yd2 yd2Var, int i) {
    }

    private final void p2(yd2 yd2Var, int i) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void v1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void x3(yd2 yd2Var, hc8 hc8Var) {
    }

    private final void y3(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override
    public final void n(Looper looper, cp8 cp8Var) {
    }

    private final void A(yd2 yd2Var, float f2, float f3) {
    }

    private final void A2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C(yd2 yd2Var, float f2, float f3) {
    }

    private final void C3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void E3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F1(yd2 yd2Var, int i, int i2) {
    }

    private final void G3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void I3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O1(yd2 yd2Var, int i, int i2) {
    }

    private final void O2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void P0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void S0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void V2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, float f2, float f3) {
    }

    private final void b3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void p3(yd2 yd2Var, float f2, float f3) {
    }

    private final void q3(yd2 yd2Var, float f2, float f3) {
    }

    private final void x2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void m2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void F2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void O0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
