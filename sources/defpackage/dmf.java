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
public final class dmf implements zr2, lba, z5c, m61, r08, qhb, xs3, gic, v6d, bm0, hta, vc2, b98 {
    public static dmf b;
    public static final dmf c = new dmf((byte) 1);
    public static final dmf d = new dmf((byte) 2);
    public static final dmf e = new dmf((byte) 4);
    public static final dmf f = new dmf((byte) 5);
    public static final dmf h = new dmf((byte) 6);
    public static final dmf n = new dmf((byte) 7);
    public static final dmf r = new dmf((byte) 8);
    public static final dmf s = new dmf((byte) 9);
    public static final dmf w = new dmf((byte) 10);
    public static final dmf x = new dmf((byte) 11);
    public static final dmf y = new dmf((byte) 12);
    public final byte a;

    public dmf(byte b2) {
        this.a = b2;
    }

    public static rk0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        rk0 rk0Var = new rk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = rk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (rk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    rk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return rk0Var;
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
            throw new rgb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new rgb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void U3(rvd rvdVar, w96 w96Var, boolean z, TaskCompletionSource taskCompletionSource) {
        da4[] da4VarArr;
        IInterface e7dVar;
        IInterface e7dVar2;
        synchronized (rvdVar.G) {
            dud dudVar = (dud) rvdVar.G.remove(w96Var);
            if (dudVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            da4 da4Var = null;
            dudVar.b.j().b = null;
            if (z) {
                xue xueVar = rvdVar.B;
                if (xueVar == null) {
                    da4VarArr = null;
                } else {
                    da4VarArr = xueVar.b;
                }
                if (da4VarArr != null) {
                    int length = da4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        da4 da4Var2 = da4VarArr[i];
                        if ("location_updates_with_callback".equals(da4Var2.a)) {
                            da4Var = da4Var2;
                            break;
                        }
                        i++;
                    }
                    if (da4Var != null && da4Var.b() >= 1) {
                        zaf zafVar = (zaf) rvdVar.k();
                        bsd bsdVar = new bsd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = zafVar.R();
                        int i2 = rod.a;
                        R.writeInt(1);
                        int r2 = m1f.r(R, 20293);
                        m1f.q(R, 1, 4);
                        R.writeInt(2);
                        m1f.f(R, 3, dudVar);
                        m1f.s(R, r2);
                        rod.c(R, bsdVar);
                        zafVar.V(R, 89);
                    }
                }
                zaf zafVar2 = (zaf) rvdVar.k();
                nsd nsdVar = new nsd(taskCompletionSource);
                int i3 = dud.c;
                IInterface queryLocalInterface = dudVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof ajf) {
                    e7dVar = (ajf) queryLocalInterface;
                } else {
                    e7dVar = new e7d(dudVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = nsdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof g0f) {
                    e7dVar2 = (g0f) queryLocalInterface2;
                } else {
                    e7dVar2 = new e7d(nsdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = zafVar2.R();
                int i4 = rod.a;
                R2.writeInt(1);
                int r3 = m1f.r(R2, 20293);
                m1f.q(R2, 1, 4);
                R2.writeInt(2);
                m1f.f(R2, 5, e7dVar.asBinder());
                m1f.f(R2, 6, e7dVar2.asBinder());
                m1f.s(R2, r3);
                zafVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(hn hnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final Object C(Uri uri, t83 t83Var) {
        return Long.valueOf(ifc.W(new BufferedReader(new InputStreamReader(t83Var)).readLine()));
    }

    @Override
    public final void C0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final og8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(bd2 bd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(bd2 bd2Var) {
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
    public final boolean R1(s67 s67Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final iw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(s67 s67Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final Object V(ch9 ch9Var) {
        return null;
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int X() {
        return 0;
    }

    @Override
    public final void X0(bd2 bd2Var) {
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
    public final void Z0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(bd2 bd2Var, float f2, float f3) {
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
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 1:
                Object g = hn2Var.g(new z29(pbc.class, Executor.class));
                g.getClass();
                return new t64((Executor) g);
            case 4:
                return new wk7(hn2Var.G(vk7.class));
            default:
                return new vk7(hn2Var.d(kvd.class));
        }
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final rs3 c(us3 us3Var, np4 np4Var) {
        if (np4Var.x == null) {
            return null;
        }
        return new y54(new qs3(6001, new Exception()));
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
    public final void d0(s67 s67Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final Object e() {
        return new wl7(true);
    }

    @Override
    public final void e2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ws3 f(us3 us3Var, np4 np4Var) {
        return ws3.t;
    }

    @Override
    public final void f1(bd2 bd2Var, float f2, float f3) {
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
    public final void h0(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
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
    public final boolean j(np4 np4Var) {
        String str = np4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void j0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(s67 s67Var) {
        byte b2 = this.a;
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean l() {
        o50 o50Var = brb.d5;
        if (o50Var == null) {
            o50Var = new o50();
            brb.d5 = o50Var;
        }
        if (o50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final dpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void m2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(Object obj, rbc rbcVar) {
        bw4 a;
        Map a2 = ((wl7) obj).a();
        om8 n2 = qm8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((lm8) entry.getKey()).a;
            if (value instanceof Boolean) {
                tm8 v = vm8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((vm8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                tm8 v2 = vm8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((vm8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                tm8 v3 = vm8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((vm8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                tm8 v4 = vm8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((vm8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                tm8 v5 = vm8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((vm8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                tm8 v6 = vm8.v();
                v6.c();
                ((vm8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                tm8 v7 = vm8.v();
                rm8 o = sm8.o();
                o.c();
                ((sm8) o.b).l((Set) value);
                v7.c();
                ((vm8) v7.b).D((sm8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                tm8 v8 = vm8.v();
                byte[] bArr = (byte[]) value;
                n61 j = n61.j(0, bArr.length, bArr);
                v8.c();
                ((vm8) v8.b).x(j);
                a = v8.a();
            } else {
                okb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((qm8) n2.b).m().put(str, (vm8) a);
        }
        qm8 qm8Var = (qm8) n2.a();
        int a3 = qm8Var.a(null);
        Logger logger = em2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        em2 em2Var = new em2(rbcVar, a3);
        qm8Var.b(em2Var);
        if (em2Var.d > 0) {
            em2Var.j();
        }
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(p67 p67Var) {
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
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            qm8 o = qm8.o(fileInputStream);
            wl7 wl7Var = new wl7(false);
            mm8[] mm8VarArr = (mm8[]) Arrays.copyOf(new mm8[0], 0);
            wl7Var.b();
            if (mm8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    vm8 vm8Var = (vm8) entry.getValue();
                    str.getClass();
                    vm8Var.getClass();
                    int u = vm8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = nm8.a[um8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            wl7Var.d(new lm8(str), Boolean.valueOf(vm8Var.l()));
                            break;
                        case 2:
                            wl7Var.d(new lm8(str), Float.valueOf(vm8Var.p()));
                            break;
                        case 3:
                            wl7Var.d(new lm8(str), Double.valueOf(vm8Var.o()));
                            break;
                        case 4:
                            wl7Var.d(new lm8(str), Integer.valueOf(vm8Var.q()));
                            break;
                        case 5:
                            wl7Var.d(new lm8(str), Long.valueOf(vm8Var.r()));
                            break;
                        case 6:
                            lm8 lm8Var = new lm8(str);
                            String s2 = vm8Var.s();
                            s2.getClass();
                            wl7Var.d(lm8Var, s2);
                            break;
                        case 7:
                            lm8 lm8Var2 = new lm8(str);
                            jt5 n2 = vm8Var.t().n();
                            n2.getClass();
                            wl7Var.d(lm8Var2, zm2.m(n2));
                            break;
                        case 8:
                            lm8 lm8Var3 = new lm8(str);
                            n61 m = vm8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = kt5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            wl7Var.d(lm8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new wl7(new LinkedHashMap(wl7Var.a()), true);
            }
            mm8 mm8Var = mm8VarArr[0];
            throw null;
        } catch (wt5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final shb r(np4 np4Var) {
        char c2;
        String str = np4Var.t;
        List list = np4Var.w;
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
                    n08 n08Var = new n08((byte[]) list.get(0));
                    int H = n08Var.H();
                    int H2 = n08Var.H();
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
                    obj.d = new qt3(719, 575, 0, 719, 0, 575);
                    obj.e = new pt3(0, new int[]{0, -1, -16777216, -8421505}, ds2.i(), ds2.j());
                    obj.f = new vt3(H, H2);
                    return obj;
                case 1:
                    return new nba((byte) 12);
                case 2:
                    return new dj4((byte) 19);
                case 3:
                    return new nmb((byte) 4);
                case 4:
                    return new sac(list);
                case 5:
                    return new tsa(list);
                case 6:
                    return new jqc(list);
                case 7:
                    return new fhb();
                case '\b':
                    return new q9c();
            }
        }
        no5.i(b10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void s(boolean z, float[] fArr) {
        o50 o50Var = brb.d5;
        if (o50Var == null) {
            o50Var = new o50();
            brb.d5 = o50Var;
        }
        o50Var.d(z, fArr);
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void u(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m11.u(bd2Var.getContext(), str);
    }

    @Override
    public final defpackage.rk0 v(java.lang.String r27, defpackage.bg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dmf.v(java.lang.String, bg0, java.util.EnumMap):rk0");
    }

    @Override
    public final void v1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int x(np4 np4Var) {
        if (np4Var.x != null) {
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
    public final int y(np4 np4Var) {
        String str = np4Var.t;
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
        no5.i(b10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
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

    private final void D1(bd2 bd2Var) {
    }

    private final void E1(bd2 bd2Var) {
    }

    private final void E2(bd2 bd2Var) {
    }

    private final void F0(bd2 bd2Var) {
    }

    private final void F2(bd2 bd2Var) {
    }

    private final void H0(bd2 bd2Var) {
    }

    private final void K2(bd2 bd2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(bd2 bd2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(bd2 bd2Var) {
    }

    private final void N2(bd2 bd2Var) {
    }

    private final void O2(bd2 bd2Var) {
    }

    private final void P1(bd2 bd2Var) {
    }

    private final void P2(bd2 bd2Var) {
    }

    private final void P3(s67 s67Var) {
    }

    private final void Q3(s67 s67Var) {
    }

    private final void R0(bd2 bd2Var) {
    }

    private final void S0(bd2 bd2Var) {
    }

    private final void S1(bd2 bd2Var) {
    }

    private final void S2(bd2 bd2Var) {
    }

    private final void T2(bd2 bd2Var) {
    }

    private final void c1(bd2 bd2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(bd2 bd2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(p67 p67Var) {
    }

    private final void g1(p67 p67Var) {
    }

    private final void g2(bd2 bd2Var) {
    }

    private final void i0(bd2 bd2Var) {
    }

    private final void i3(bd2 bd2Var) {
    }

    private final void j3(bd2 bd2Var) {
    }

    private final void m0(bd2 bd2Var) {
    }

    private final void m3(bd2 bd2Var) {
    }

    private final void n2(bd2 bd2Var) {
    }

    private final void n3(bd2 bd2Var) {
    }

    private final void o1(bd2 bd2Var) {
    }

    private final void o2(bd2 bd2Var) {
    }

    private final void o3(s67 s67Var) {
    }

    private final void p2(bd2 bd2Var) {
    }

    private final void p3(s67 s67Var) {
    }

    private final void q3(bd2 bd2Var) {
    }

    private final void r3(bd2 bd2Var) {
    }

    private final void s1(bd2 bd2Var) {
    }

    private final void t0(bd2 bd2Var) {
    }

    private final void u3(bd2 bd2Var) {
    }

    private final void v0(bd2 bd2Var) {
    }

    private final void v3(bd2 bd2Var) {
    }

    private final void A3(bd2 bd2Var, boolean z) {
    }

    private final void B1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void C1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void C3(bd2 bd2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(bd2 bd2Var, int i) {
    }

    private final void b2(bd2 bd2Var, int i) {
    }

    private final void c2(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(bd2 bd2Var, long j) {
    }

    private final void f2(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(bd2 bd2Var, long j) {
    }

    private final void s2(bd2 bd2Var, int i) {
    }

    private final void s3(bd2 bd2Var, z58 z58Var) {
    }

    private final void t2(bd2 bd2Var, int i) {
    }

    private final void t3(bd2 bd2Var, z58 z58Var) {
    }

    private final void w3(bd2 bd2Var, boolean z) {
    }

    private final void y3(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void w(Looper looper, ti8 ti8Var) {
    }

    private final void B3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void D(bd2 bd2Var, float f2, float f3) {
    }

    private final void D3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void I(bd2 bd2Var, float f2, float f3) {
    }

    private final void I2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(bd2 bd2Var, float f2, float f3) {
    }

    private final void R2(bd2 bd2Var, float f2, float f3) {
    }

    private final void W2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X1(bd2 bd2Var, int i, int i2) {
    }

    private final void X2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(bd2 bd2Var, int i, int i2) {
    }

    private final void a1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(bd2 bd2Var, float f2, float f3) {
    }

    private final void l3(bd2 bd2Var, float f2, float f3) {
    }

    private final void w2(bd2 bd2Var, float f2, float f3) {
    }

    private final void x2(bd2 bd2Var, float f2, float f3) {
    }

    private final void x3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void z3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void Y2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void r2(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void y2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
