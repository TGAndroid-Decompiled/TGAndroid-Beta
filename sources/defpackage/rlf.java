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
public final class rlf implements cr2, fba, p5c, n51, f08, ghb, zr3, vhc, i6d, bl0, ysa, yb2, q88 {
    public static rlf b;
    public static final rlf c = new rlf((byte) 1);
    public static final rlf d = new rlf((byte) 2);
    public static final rlf e = new rlf((byte) 4);
    public static final rlf f = new rlf((byte) 5);
    public static final rlf h = new rlf((byte) 6);
    public static final rlf n = new rlf((byte) 7);
    public static final rlf r = new rlf((byte) 8);
    public static final rlf s = new rlf((byte) 9);
    public static final rlf w = new rlf((byte) 10);
    public static final rlf x = new rlf((byte) 11);
    public static final rlf y = new rlf((byte) 12);
    public final byte a;

    public rlf(byte b2) {
        this.a = b2;
    }

    public static rj0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        rj0 rj0Var = new rj0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = rj0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (rj0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    rj0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return rj0Var;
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
            throw new hgb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new hgb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void U3(evd evdVar, b96 b96Var, boolean z, TaskCompletionSource taskCompletionSource) {
        j94[] j94VarArr;
        IInterface s6dVar;
        IInterface s6dVar2;
        synchronized (evdVar.G) {
            rtd rtdVar = (rtd) evdVar.G.remove(b96Var);
            if (rtdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            j94 j94Var = null;
            rtdVar.b.j().b = null;
            if (z) {
                lue lueVar = evdVar.B;
                if (lueVar == null) {
                    j94VarArr = null;
                } else {
                    j94VarArr = lueVar.b;
                }
                if (j94VarArr != null) {
                    int length = j94VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        j94 j94Var2 = j94VarArr[i];
                        if ("location_updates_with_callback".equals(j94Var2.a)) {
                            j94Var = j94Var2;
                            break;
                        }
                        i++;
                    }
                    if (j94Var != null && j94Var.b() >= 1) {
                        naf nafVar = (naf) evdVar.k();
                        prd prdVar = new prd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = nafVar.R();
                        int i2 = fod.a;
                        R.writeInt(1);
                        int r2 = a1f.r(R, 20293);
                        a1f.q(R, 1, 4);
                        R.writeInt(2);
                        a1f.f(R, 3, rtdVar);
                        a1f.s(R, r2);
                        fod.c(R, prdVar);
                        nafVar.V(R, 89);
                    }
                }
                naf nafVar2 = (naf) evdVar.k();
                bsd bsdVar = new bsd(taskCompletionSource);
                int i3 = rtd.c;
                IInterface queryLocalInterface = rtdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof oif) {
                    s6dVar = (oif) queryLocalInterface;
                } else {
                    s6dVar = new s6d(rtdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = bsdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof uze) {
                    s6dVar2 = (uze) queryLocalInterface2;
                } else {
                    s6dVar2 = new s6d(bsdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = nafVar2.R();
                int i4 = fod.a;
                R2.writeInt(1);
                int r3 = a1f.r(R2, 20293);
                a1f.q(R2, 1, 4);
                R2.writeInt(2);
                a1f.f(R2, 5, s6dVar.asBinder());
                a1f.f(R2, 6, s6dVar2.asBinder());
                a1f.s(R2, r3);
                nafVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void C0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object I(Uri uri, u73 u73Var) {
        return Long.valueOf(xec.W(new BufferedReader(new InputStreamReader(u73Var)).readLine()));
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object J(sg9 sg9Var) {
        return null;
    }

    @Override
    public final void J0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final fg8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(ec2 ec2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(ec2 ec2Var) {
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
    public final boolean R1(y57 y57Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int X() {
        return 0;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Y0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(ec2 ec2Var, float f2, float f3) {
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
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 1:
                Object g = jm2Var.g(new q29(ebc.class, Executor.class));
                g.getClass();
                return new y54((Executor) g);
            case 4:
                return new bk7(jm2Var.G(ak7.class));
            default:
                return new ak7(jm2Var.d(xud.class));
        }
    }

    @Override
    public final tr3 c(wr3 wr3Var, ip4 ip4Var) {
        if (ip4Var.x == null) {
            return null;
        }
        return new c54(new sr3(6001, new Exception()));
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(y57 y57Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final Object e() {
        return new bl7(true);
    }

    @Override
    public final void e2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final yr3 f(wr3 wr3Var, ip4 ip4Var) {
        return yr3.t;
    }

    @Override
    public final void f1(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] g(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void i() {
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
    public final boolean j(ip4 ip4Var) {
        String str = ip4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void j0(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(y57 y57Var) {
        byte b2 = this.a;
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k() {
        o40 o40Var = pqb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            pqb.d5 = o40Var;
        }
        if (o40Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final rob l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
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
    public final void m2(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(Object obj, gbc gbcVar) {
        gv4 a;
        Map a2 = ((bl7) obj).a();
        em8 n2 = gm8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((bm8) entry.getKey()).a;
            if (value instanceof Boolean) {
                jm8 v = lm8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((lm8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                jm8 v2 = lm8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((lm8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                jm8 v3 = lm8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((lm8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                jm8 v4 = lm8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((lm8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                jm8 v5 = lm8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((lm8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                jm8 v6 = lm8.v();
                v6.c();
                ((lm8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                jm8 v7 = lm8.v();
                hm8 o = im8.o();
                o.c();
                ((im8) o.b).l((Set) value);
                v7.c();
                ((lm8) v7.b).D((im8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                jm8 v8 = lm8.v();
                byte[] bArr = (byte[]) value;
                o51 j = o51.j(0, bArr.length, bArr);
                v8.c();
                ((lm8) v8.b).x(j);
                a = v8.a();
            } else {
                wtb.i("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((gm8) n2.b).m().put(str, (lm8) a);
        }
        gm8 gm8Var = (gm8) n2.a();
        int a3 = gm8Var.a(null);
        Logger logger = gl2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        gl2 gl2Var = new gl2(gbcVar, a3);
        gm8Var.b(gl2Var);
        if (gl2Var.d > 0) {
            gl2Var.j();
        }
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(v57 v57Var) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.rj0 o(java.lang.String r27, defpackage.bf0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlf.o(java.lang.String, bf0, java.util.EnumMap):rj0");
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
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
    public final Object q(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            gm8 o = gm8.o(fileInputStream);
            bl7 bl7Var = new bl7(false);
            cm8[] cm8VarArr = (cm8[]) Arrays.copyOf(new cm8[0], 0);
            bl7Var.b();
            if (cm8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    lm8 lm8Var = (lm8) entry.getValue();
                    str.getClass();
                    lm8Var.getClass();
                    int u = lm8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = dm8.a[km8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            bl7Var.d(new bm8(str), Boolean.valueOf(lm8Var.l()));
                            break;
                        case 2:
                            bl7Var.d(new bm8(str), Float.valueOf(lm8Var.p()));
                            break;
                        case 3:
                            bl7Var.d(new bm8(str), Double.valueOf(lm8Var.o()));
                            break;
                        case 4:
                            bl7Var.d(new bm8(str), Integer.valueOf(lm8Var.q()));
                            break;
                        case 5:
                            bl7Var.d(new bm8(str), Long.valueOf(lm8Var.r()));
                            break;
                        case 6:
                            bm8 bm8Var = new bm8(str);
                            String s2 = lm8Var.s();
                            s2.getClass();
                            bl7Var.d(bm8Var, s2);
                            break;
                        case 7:
                            bm8 bm8Var2 = new bm8(str);
                            os5 n2 = lm8Var.t().n();
                            n2.getClass();
                            bl7Var.d(bm8Var2, bm2.m(n2));
                            break;
                        case 8:
                            bm8 bm8Var3 = new bm8(str);
                            o51 m = lm8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = ps5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            bl7Var.d(bm8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new bl7(new LinkedHashMap(bl7Var.a()), true);
            }
            cm8 cm8Var = cm8VarArr[0];
            throw null;
        } catch (bt5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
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
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final ihb s(ip4 ip4Var) {
        char c2;
        String str = ip4Var.t;
        List list = ip4Var.w;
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
                    b08 b08Var = new b08((byte[]) list.get(0));
                    int H = b08Var.H();
                    int H2 = b08Var.H();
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
                    obj.d = new rs3(719, 575, 0, 719, 0, 575);
                    obj.e = new qs3(0, new int[]{0, -1, -16777216, -8421505}, gr2.i(), gr2.k());
                    obj.f = new ws3(H, H2);
                    return obj;
                case 1:
                    return new hba((byte) 12);
                case 2:
                    return new hk4((byte) 19);
                case 3:
                    return new qkc((byte) 2);
                case 4:
                    return new hac(list);
                case 5:
                    return new ksa(list);
                case 6:
                    return new zpc(list);
                case 7:
                    return new vgb();
                case '\b':
                    return new f9c();
            }
        }
        kr5.i(b00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t(boolean z, float[] fArr) {
        o40 o40Var = pqb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            pqb.d5 = o40Var;
        }
        o40Var.d(z, fArr);
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final void v(ec2 ec2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void v1(ec2 ec2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int x(ip4 ip4Var) {
        if (ip4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final int y(ip4 ip4Var) {
        String str = ip4Var.t;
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
        kr5.i(b00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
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

    private final void z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void D1(ec2 ec2Var) {
    }

    private final void E1(ec2 ec2Var) {
    }

    private final void E2(ec2 ec2Var) {
    }

    private final void F0(ec2 ec2Var) {
    }

    private final void F2(ec2 ec2Var) {
    }

    private final void H0(ec2 ec2Var) {
    }

    private final void K2(ec2 ec2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(ec2 ec2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(ec2 ec2Var) {
    }

    private final void N2(ec2 ec2Var) {
    }

    private final void O2(ec2 ec2Var) {
    }

    private final void P1(ec2 ec2Var) {
    }

    private final void P2(ec2 ec2Var) {
    }

    private final void P3(y57 y57Var) {
    }

    private final void Q3(y57 y57Var) {
    }

    private final void R0(ec2 ec2Var) {
    }

    private final void S0(ec2 ec2Var) {
    }

    private final void S1(ec2 ec2Var) {
    }

    private final void S2(ec2 ec2Var) {
    }

    private final void T2(ec2 ec2Var) {
    }

    private final void b1(ec2 ec2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(ec2 ec2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(v57 v57Var) {
    }

    private final void g1(v57 v57Var) {
    }

    private final void g2(ec2 ec2Var) {
    }

    private final void i0(ec2 ec2Var) {
    }

    private final void i3(ec2 ec2Var) {
    }

    private final void j3(ec2 ec2Var) {
    }

    private final void m3(ec2 ec2Var) {
    }

    private final void n2(ec2 ec2Var) {
    }

    private final void n3(ec2 ec2Var) {
    }

    private final void o2(ec2 ec2Var) {
    }

    private final void o3(y57 y57Var) {
    }

    private final void p0(ec2 ec2Var) {
    }

    private final void p1(ec2 ec2Var) {
    }

    private final void p2(ec2 ec2Var) {
    }

    private final void p3(y57 y57Var) {
    }

    private final void q3(ec2 ec2Var) {
    }

    private final void r3(ec2 ec2Var) {
    }

    private final void s1(ec2 ec2Var) {
    }

    private final void t0(ec2 ec2Var) {
    }

    private final void u3(ec2 ec2Var) {
    }

    private final void v0(ec2 ec2Var) {
    }

    private final void v3(ec2 ec2Var) {
    }

    private final void A3(ec2 ec2Var, boolean z) {
    }

    private final void B1(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void C1(ec2 ec2Var, iq0 iq0Var) {
    }

    private final void C3(ec2 ec2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void L0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void V(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(ec2 ec2Var, int i) {
    }

    private final void b2(ec2 ec2Var, int i) {
    }

    private final void c2(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(ec2 ec2Var, long j) {
    }

    private final void f2(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(ec2 ec2Var, long j) {
    }

    private final void s2(ec2 ec2Var, int i) {
    }

    private final void s3(ec2 ec2Var, q58 q58Var) {
    }

    private final void t2(ec2 ec2Var, int i) {
    }

    private final void t3(ec2 ec2Var, q58 q58Var) {
    }

    private final void w3(ec2 ec2Var, boolean z) {
    }

    private final void y3(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void w(Looper looper, ki8 ki8Var) {
    }

    private final void B3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void C(ec2 ec2Var, float f2, float f3) {
    }

    private final void D(ec2 ec2Var, float f2, float f3) {
    }

    private final void D3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void I2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(ec2 ec2Var, float f2, float f3) {
    }

    private final void R2(ec2 ec2Var, float f2, float f3) {
    }

    private final void W2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void X1(ec2 ec2Var, int i, int i2) {
    }

    private final void X2(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y1(ec2 ec2Var, int i, int i2) {
    }

    private final void Z0(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(ec2 ec2Var, float f2, float f3) {
    }

    private final void l3(ec2 ec2Var, float f2, float f3) {
    }

    private final void w2(ec2 ec2Var, float f2, float f3) {
    }

    private final void x2(ec2 ec2Var, float f2, float f3) {
    }

    private final void x3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void z3(ec2 ec2Var, boolean z, boolean z2) {
    }

    private final void Y2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void r2(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    private final void y2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
