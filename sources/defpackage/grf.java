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
public final class grf implements os2, xfa, qac, q61, v48, hmb, wt3, cnc, ybd, dm0, aya, kd2, hd8 {
    public static grf b;
    public static final grf c = new grf((byte) 1);
    public static final grf d = new grf((byte) 2);
    public static final grf e = new grf((byte) 4);
    public static final grf f = new grf((byte) 5);
    public static final grf h = new grf((byte) 6);
    public static final grf n = new grf((byte) 7);
    public static final grf r = new grf((byte) 8);
    public static final grf s = new grf((byte) 9);
    public static final grf w = new grf((byte) 10);
    public static final grf x = new grf((byte) 11);
    public static final grf y = new grf((byte) 12);
    public final byte a;

    public grf(byte b2) {
        this.a = b2;
    }

    public static vk0 B(byte[][] bArr, int i) {
        int i2 = i << 1;
        vk0 vk0Var = new vk0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = vk0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (vk0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    vk0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return vk0Var;
    }

    public static byte[][] Q3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void T3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new ilb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new ilb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void W3(u0e u0eVar, mc6 mc6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        eb4[] eb4VarArr;
        IInterface hcdVar;
        IInterface hcdVar2;
        synchronized (u0eVar.G) {
            hzd hzdVar = (hzd) u0eVar.G.remove(mc6Var);
            if (hzdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            eb4 eb4Var = null;
            hzdVar.b.j().b = null;
            if (z) {
                zze zzeVar = u0eVar.B;
                if (zzeVar == null) {
                    eb4VarArr = null;
                } else {
                    eb4VarArr = zzeVar.b;
                }
                if (eb4VarArr != null) {
                    int length = eb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        eb4 eb4Var2 = eb4VarArr[i];
                        if ("location_updates_with_callback".equals(eb4Var2.a)) {
                            eb4Var = eb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (eb4Var != null && eb4Var.b() >= 1) {
                        cgf cgfVar = (cgf) u0eVar.k();
                        fxd fxdVar = new fxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = cgfVar.R();
                        int i2 = vtd.a;
                        R.writeInt(1);
                        int r2 = u6f.r(R, 20293);
                        u6f.q(R, 1, 4);
                        R.writeInt(2);
                        u6f.f(R, 3, hzdVar);
                        u6f.s(R, r2);
                        vtd.c(R, fxdVar);
                        cgfVar.V(R, 89);
                    }
                }
                cgf cgfVar2 = (cgf) u0eVar.k();
                rxd rxdVar = new rxd(taskCompletionSource);
                int i3 = hzd.c;
                IInterface queryLocalInterface = hzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof dof) {
                    hcdVar = (dof) queryLocalInterface;
                } else {
                    hcdVar = new hcd(hzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = rxdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof i5f) {
                    hcdVar2 = (i5f) queryLocalInterface2;
                } else {
                    hcdVar2 = new hcd(rxdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = cgfVar2.R();
                int i4 = vtd.a;
                R2.writeInt(1);
                int r3 = u6f.r(R2, 20293);
                u6f.q(R2, 1, 4);
                R2.writeInt(2);
                u6f.f(R2, 5, hcdVar.asBinder());
                u6f.f(R2, 6, hcdVar2.asBinder());
                u6f.s(R2, r3);
                cgfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean C1(um umVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final int D1() {
        return 0;
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void H1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final xk8 I1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
        byte b2 = this.a;
    }

    @Override
    public final int M() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void M0(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void O0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void P(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final pw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void a1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int a2() {
        return 0;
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
    public final qt3 c(tt3 tt3Var, or4 or4Var) {
        if (or4Var.x == null) {
            return null;
        }
        return new z64(new pt3(6001, new Exception()));
    }

    @Override
    public final void c0(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c2() {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new ko7(true);
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object j = vn2Var.j(new l79(jgc.class, Executor.class));
                j.getClass();
                return new u74((Executor) j);
            case 4:
                return new kn7(vn2Var.G(jn7.class));
            default:
                return new jn7(vn2Var.e(n0e.class));
        }
    }

    @Override
    public final void d2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final vt3 e(tt3 tt3Var, or4 or4Var) {
        return vt3.t;
    }

    @Override
    public final Object e0(kl9 kl9Var) {
        return null;
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h() {
        r50 r50Var = svb.d5;
        if (r50Var == null) {
            r50Var = new r50();
            svb.d5 = r50Var;
        }
        if (r50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean h2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void i0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void i1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j(or4 or4Var) {
        String str = or4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j2() {
        byte b2 = this.a;
    }

    @Override
    public final void k(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final utb k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void l(Object obj, lgc lgcVar) {
        hy4 a;
        Map a2 = ((ko7) obj).a();
        yq8 n2 = ar8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((vq8) entry.getKey()).a;
            if (value instanceof Boolean) {
                dr8 v = fr8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((fr8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                dr8 v2 = fr8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((fr8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                dr8 v3 = fr8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((fr8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                dr8 v4 = fr8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((fr8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                dr8 v5 = fr8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((fr8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                dr8 v6 = fr8.v();
                v6.c();
                ((fr8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                dr8 v7 = fr8.v();
                br8 o = cr8.o();
                o.c();
                ((cr8) o.b).l((Set) value);
                v7.c();
                ((fr8) v7.b).D((cr8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                dr8 v8 = fr8.v();
                byte[] bArr = (byte[]) value;
                r61 j = r61.j(0, bArr.length, bArr);
                v8.c();
                ((fr8) v8.b).x(j);
                a = v8.a();
            } else {
                fpb.c("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ar8) n2.b).m().put(str, (fr8) a);
        }
        ar8 ar8Var = (ar8) n2.a();
        int a3 = ar8Var.a(null);
        Logger logger = sm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        sm2 sm2Var = new sm2(lgcVar, a3);
        ar8Var.b(sm2Var);
        if (sm2Var.d > 0) {
            sm2Var.j();
        }
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(k97 k97Var) {
        byte b2 = this.a;
        return iq1.a(k97Var);
    }

    @Override
    public final defpackage.vk0 n(java.lang.String r27, defpackage.eg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grf.n(java.lang.String, eg0, java.util.EnumMap):vk0");
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        byte b2 = this.a;
        return false;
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
    public final void o1(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            ar8 o = ar8.o(fileInputStream);
            ko7 ko7Var = new ko7(false);
            wq8[] wq8VarArr = (wq8[]) Arrays.copyOf(new wq8[0], 0);
            ko7Var.b();
            if (wq8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    fr8 fr8Var = (fr8) entry.getValue();
                    str.getClass();
                    fr8Var.getClass();
                    int u = fr8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = xq8.a[er8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            ko7Var.d(new vq8(str), Boolean.valueOf(fr8Var.l()));
                            break;
                        case 2:
                            ko7Var.d(new vq8(str), Float.valueOf(fr8Var.p()));
                            break;
                        case 3:
                            ko7Var.d(new vq8(str), Double.valueOf(fr8Var.o()));
                            break;
                        case 4:
                            ko7Var.d(new vq8(str), Integer.valueOf(fr8Var.q()));
                            break;
                        case 5:
                            ko7Var.d(new vq8(str), Long.valueOf(fr8Var.r()));
                            break;
                        case 6:
                            vq8 vq8Var = new vq8(str);
                            String s2 = fr8Var.s();
                            s2.getClass();
                            ko7Var.d(vq8Var, s2);
                            break;
                        case 7:
                            vq8 vq8Var2 = new vq8(str);
                            xv5 n2 = fr8Var.t().n();
                            n2.getClass();
                            ko7Var.d(vq8Var2, nn2.m(n2));
                            break;
                        case 8:
                            vq8 vq8Var3 = new vq8(str);
                            r61 m = fr8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = yv5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            ko7Var.d(vq8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new ko7(new LinkedHashMap(ko7Var.a()), true);
            }
            wq8 wq8Var = wq8VarArr[0];
            throw null;
        } catch (kw5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void p1(h97 h97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0() {
        byte b2 = this.a;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void s(boolean z, float[] fArr) {
        r50 r50Var = svb.d5;
        if (r50Var == null) {
            r50Var = new r50();
            svb.d5 = r50Var;
        }
        r50Var.d(z, fArr);
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final jmb v(or4 or4Var) {
        char c2;
        String str = or4Var.t;
        List list = or4Var.w;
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
                    r48 r48Var = new r48((byte[]) list.get(0));
                    int H = r48Var.H();
                    int H2 = r48Var.H();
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
                    obj.d = new pu3(719, 575, 0, 719, 0, 575);
                    obj.e = new ou3(0, new int[]{0, -1, -16777216, -8421505}, ss2.f(), ss2.g());
                    obj.f = new uu3(H, H2);
                    return obj;
                case 1:
                    return new zfa((byte) 12);
                case 2:
                    return new kt4((byte) 17);
                case 3:
                    return new bec((byte) 5);
                case 4:
                    return new mfc(list);
                case 5:
                    return new mxa(list);
                case 6:
                    return new fvc(list);
                case 7:
                    return new wlb();
                case '\b':
                    return new iec();
            }
        }
        eg6.i(f10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final int w(or4 or4Var) {
        if (or4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final Object x(Uri uri, p93 p93Var) {
        return Long.valueOf(dkc.W(new BufferedReader(new InputStreamReader(p93Var)).readLine()));
    }

    @Override
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int y(or4 or4Var) {
        String str = or4Var.t;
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
        eg6.i(f10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    private final void I0() {
    }

    private final void K0() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void U3() {
    }

    private final void V3() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void h0() {
    }

    private final void o0() {
    }

    private final void y2() {
    }

    private final void z2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void A0(qd2 qd2Var) {
    }

    private final void C0(qd2 qd2Var) {
    }

    private final void G1(qd2 qd2Var) {
    }

    private final void I2(qd2 qd2Var) {
    }

    private final void J2(qd2 qd2Var) {
    }

    private final void L0(qd2 qd2Var) {
    }

    private final void M3(int i) {
    }

    private final void N3(int i) {
    }

    private final void O2(qd2 qd2Var) {
    }

    private final void P0(qd2 qd2Var) {
    }

    private final void P1(qd2 qd2Var) {
    }

    private final void P2(qd2 qd2Var) {
    }

    private final void Q2(qd2 qd2Var) {
    }

    private final void R1(qd2 qd2Var) {
    }

    private final void R2(qd2 qd2Var) {
    }

    private final void R3(k97 k97Var) {
    }

    private final void S2(qd2 qd2Var) {
    }

    private final void S3(k97 k97Var) {
    }

    private final void T2(qd2 qd2Var) {
    }

    private final void U0(qd2 qd2Var) {
    }

    private final void V0(qd2 qd2Var) {
    }

    private final void W2(qd2 qd2Var) {
    }

    private final void X2(qd2 qd2Var) {
    }

    private final void Y1(qd2 qd2Var) {
    }

    private final void b2(qd2 qd2Var) {
    }

    private final void f1(qd2 qd2Var) {
    }

    private final void g1(qd2 qd2Var) {
    }

    private final void g3(String str) {
    }

    private final void h3(String str) {
    }

    private final void k1(h97 h97Var) {
    }

    private final void m3(qd2 qd2Var) {
    }

    private final void n3(qd2 qd2Var) {
    }

    private final void q2(qd2 qd2Var) {
    }

    private final void q3(qd2 qd2Var) {
    }

    private final void r2(qd2 qd2Var) {
    }

    private final void r3(qd2 qd2Var) {
    }

    private final void s1(h97 h97Var) {
    }

    private final void s2(qd2 qd2Var) {
    }

    private final void s3(k97 k97Var) {
    }

    private final void t2(qd2 qd2Var) {
    }

    private final void t3(k97 k97Var) {
    }

    private final void u3(qd2 qd2Var) {
    }

    private final void v3(qd2 qd2Var) {
    }

    private final void w0(qd2 qd2Var) {
    }

    private final void y0(qd2 qd2Var) {
    }

    private final void y3(qd2 qd2Var) {
    }

    private final void z1(qd2 qd2Var) {
    }

    private final void z3(qd2 qd2Var) {
    }

    private final void A3(qd2 qd2Var, boolean z) {
    }

    private final void C3(qd2 qd2Var, boolean z) {
    }

    private final void E3(qd2 qd2Var, boolean z) {
    }

    private final void G3(qd2 qd2Var, boolean z) {
    }

    private final void I(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void K2(String str, String str2) {
    }

    private final void L2(String str, String str2) {
    }

    private final void N1(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void O1(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void Q(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Q0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void W1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void X1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void i3(qd2 qd2Var, long j) {
    }

    private final void j3(qd2 qd2Var, long j) {
    }

    private final void m2(qd2 qd2Var, int i) {
    }

    private final void n2(qd2 qd2Var, int i) {
    }

    private final void o2(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void p2(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w2(qd2 qd2Var, int i) {
    }

    private final void w3(qd2 qd2Var, ga8 ga8Var) {
    }

    private final void x2(qd2 qd2Var, int i) {
    }

    private final void x3(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override
    public final void r(Looper looper, cn8 cn8Var) {
    }

    private final void A2(qd2 qd2Var, float f2, float f3) {
    }

    private final void B2(qd2 qd2Var, float f2, float f3) {
    }

    private final void B3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void C(qd2 qd2Var, float f2, float f3) {
    }

    private final void D(qd2 qd2Var, float f2, float f3) {
    }

    private final void D3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void F3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void H3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void M2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void U2(qd2 qd2Var, float f2, float f3) {
    }

    private final void V2(qd2 qd2Var, float f2, float f3) {
    }

    private final void a3(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void b3(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void d1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void e2(qd2 qd2Var, int i, int i2) {
    }

    private final void f2(qd2 qd2Var, int i, int i2) {
    }

    private final void o3(qd2 qd2Var, float f2, float f3) {
    }

    private final void p3(qd2 qd2Var, float f2, float f3) {
    }

    private final void C2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void c3(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void f3(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void u2(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void v2(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void E2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void H2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void k3(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void l3(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Y0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void Z0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void I3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void J3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
