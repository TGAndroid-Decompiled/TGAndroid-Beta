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
public final class jnf implements dr2, lca, w6c, n51, m18, nib, cs3, djc, b8d, bl0, gua, zb2, x98 {
    public static jnf b;
    public static final jnf c = new jnf((byte) 1);
    public static final jnf d = new jnf((byte) 2);
    public static final jnf e = new jnf((byte) 4);
    public static final jnf f = new jnf((byte) 5);
    public static final jnf h = new jnf((byte) 6);
    public static final jnf n = new jnf((byte) 7);
    public static final jnf r = new jnf((byte) 8);
    public static final jnf s = new jnf((byte) 9);
    public static final jnf w = new jnf((byte) 10);
    public static final jnf x = new jnf((byte) 11);
    public static final jnf y = new jnf((byte) 12);
    public final byte a;

    public jnf(byte b2) {
        this.a = b2;
    }

    public static rj0 C(byte[][] bArr, int i) {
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
            throw new ohb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new ohb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void U3(xwd xwdVar, ea6 ea6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        l94[] l94VarArr;
        IInterface k8dVar;
        IInterface k8dVar2;
        synchronized (xwdVar.G) {
            kvd kvdVar = (kvd) xwdVar.G.remove(ea6Var);
            if (kvdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            l94 l94Var = null;
            kvdVar.b.j().b = null;
            if (z) {
                ewe eweVar = xwdVar.B;
                if (eweVar == null) {
                    l94VarArr = null;
                } else {
                    l94VarArr = eweVar.b;
                }
                if (l94VarArr != null) {
                    int length = l94VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        l94 l94Var2 = l94VarArr[i];
                        if ("location_updates_with_callback".equals(l94Var2.a)) {
                            l94Var = l94Var2;
                            break;
                        }
                        i++;
                    }
                    if (l94Var != null && l94Var.b() >= 1) {
                        fcf fcfVar = (fcf) xwdVar.k();
                        htd htdVar = new htd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = fcfVar.R();
                        int i2 = xpd.a;
                        R.writeInt(1);
                        int r2 = u2f.r(R, 20293);
                        u2f.q(R, 1, 4);
                        R.writeInt(2);
                        u2f.f(R, 3, kvdVar);
                        u2f.s(R, r2);
                        xpd.c(R, htdVar);
                        fcfVar.V(R, 89);
                    }
                }
                fcf fcfVar2 = (fcf) xwdVar.k();
                ttd ttdVar = new ttd(taskCompletionSource);
                int i3 = kvd.c;
                IInterface queryLocalInterface = kvdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof gkf) {
                    k8dVar = (gkf) queryLocalInterface;
                } else {
                    k8dVar = new k8d(kvdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = ttdVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof n1f) {
                    k8dVar2 = (n1f) queryLocalInterface2;
                } else {
                    k8dVar2 = new k8d(ttdVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = fcfVar2.R();
                int i4 = xpd.a;
                R2.writeInt(1);
                int r3 = u2f.r(R2, 20293);
                u2f.q(R2, 1, 4);
                R2.writeInt(2);
                u2f.f(R2, 5, k8dVar.asBinder());
                u2f.f(R2, 6, k8dVar2.asBinder());
                u2f.s(R2, r3);
                fcfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(hm hmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int B(np4 np4Var) {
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
        wd6.i(b00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void C0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final nh8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(fc2 fc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(fc2 fc2Var) {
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
    public final boolean R1(a77 a77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(a77 a77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final Object V(zh9 zh9Var) {
        return null;
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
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
    public final void Y0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(fc2 fc2Var, float f2, float f3) {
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
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 1:
                Object h2 = km2Var.h(new y39(lcc.class, Executor.class));
                h2.getClass();
                return new a64((Executor) h2);
            case 4:
                return new dl7(km2Var.G(cl7.class));
            default:
                return new cl7(km2Var.d(qwd.class));
        }
    }

    @Override
    public final wr3 c(zr3 zr3Var, np4 np4Var) {
        if (np4Var.x == null) {
            return null;
        }
        return new f54(new vr3(6001, new Exception()));
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(a77 a77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final Object e() {
        return new dm7(true);
    }

    @Override
    public final void e2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final bs3 f(zr3 zr3Var, np4 np4Var) {
        return bs3.t;
    }

    @Override
    public final void f1(fc2 fc2Var, float f2, float f3) {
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
    public final void h0(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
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
    public final void j0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(a77 a77Var) {
        byte b2 = this.a;
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean l() {
        o40 o40Var = xrb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            xrb.d5 = o40Var;
        }
        if (o40Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final zpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void m2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(Object obj, ncc nccVar) {
        bw4 a;
        Map a2 = ((dm7) obj).a();
        nn8 n2 = pn8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((kn8) entry.getKey()).a;
            if (value instanceof Boolean) {
                sn8 v = un8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((un8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                sn8 v2 = un8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((un8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                sn8 v3 = un8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((un8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                sn8 v4 = un8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((un8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                sn8 v5 = un8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((un8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                sn8 v6 = un8.v();
                v6.c();
                ((un8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                sn8 v7 = un8.v();
                qn8 o = rn8.o();
                o.c();
                ((rn8) o.b).l((Set) value);
                v7.c();
                ((un8) v7.b).D((rn8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                sn8 v8 = un8.v();
                byte[] bArr = (byte[]) value;
                o51 j = o51.j(0, bArr.length, bArr);
                v8.c();
                ((un8) v8.b).x(j);
                a = v8.a();
            } else {
                llb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((pn8) n2.b).m().put(str, (un8) a);
        }
        pn8 pn8Var = (pn8) n2.a();
        int a3 = pn8Var.a(null);
        Logger logger = hl2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        hl2 hl2Var = new hl2(nccVar, a3);
        pn8Var.b(hl2Var);
        if (hl2Var.d > 0) {
            hl2Var.j();
        }
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(x67 x67Var) {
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
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            pn8 o = pn8.o(fileInputStream);
            dm7 dm7Var = new dm7(false);
            ln8[] ln8VarArr = (ln8[]) Arrays.copyOf(new ln8[0], 0);
            dm7Var.b();
            if (ln8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    un8 un8Var = (un8) entry.getValue();
                    str.getClass();
                    un8Var.getClass();
                    int u = un8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = mn8.a[tn8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            dm7Var.d(new kn8(str), Boolean.valueOf(un8Var.l()));
                            break;
                        case 2:
                            dm7Var.d(new kn8(str), Float.valueOf(un8Var.p()));
                            break;
                        case 3:
                            dm7Var.d(new kn8(str), Double.valueOf(un8Var.o()));
                            break;
                        case 4:
                            dm7Var.d(new kn8(str), Integer.valueOf(un8Var.q()));
                            break;
                        case 5:
                            dm7Var.d(new kn8(str), Long.valueOf(un8Var.r()));
                            break;
                        case 6:
                            kn8 kn8Var = new kn8(str);
                            String s2 = un8Var.s();
                            s2.getClass();
                            dm7Var.d(kn8Var, s2);
                            break;
                        case 7:
                            kn8 kn8Var2 = new kn8(str);
                            rt5 n2 = un8Var.t().n();
                            n2.getClass();
                            dm7Var.d(kn8Var2, cm2.m(n2));
                            break;
                        case 8:
                            kn8 kn8Var3 = new kn8(str);
                            o51 m = un8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = st5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            dm7Var.d(kn8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new dm7(new LinkedHashMap(dm7Var.a()), true);
            }
            ln8 ln8Var = ln8VarArr[0];
            throw null;
        } catch (eu5 e2) {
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
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final pib r(np4 np4Var) {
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
                    i18 i18Var = new i18((byte[]) list.get(0));
                    int H = i18Var.H();
                    int H2 = i18Var.H();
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
                    obj.d = new vs3(719, 575, 0, 719, 0, 575);
                    obj.e = new us3(0, new int[]{0, -1, -16777216, -8421505}, hr2.j(), hr2.k());
                    obj.f = new at3(H, H2);
                    return obj;
                case 1:
                    return new nca((byte) 12);
                case 2:
                    return new bj4((byte) 19);
                case 3:
                    return new ylc((byte) 2);
                case 4:
                    return new obc(list);
                case 5:
                    return new sta(list);
                case 6:
                    return new jrc(list);
                case 7:
                    return new cib();
                case '\b':
                    return new mac();
            }
        }
        wd6.i(b00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void u(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final defpackage.rj0 v(java.lang.String r27, defpackage.bf0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnf.v(java.lang.String, bf0, java.util.EnumMap):rj0");
    }

    @Override
    public final void v1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(Uri uri, x73 x73Var) {
        return Long.valueOf(egc.W(new BufferedReader(new InputStreamReader(x73Var)).readLine()));
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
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
    public final void y(boolean z, float[] fArr) {
        o40 o40Var = xrb.d5;
        if (o40Var == null) {
            o40Var = new o40();
            xrb.d5 = o40Var;
        }
        o40Var.d(z, fArr);
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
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

    private final void D1(fc2 fc2Var) {
    }

    private final void E1(fc2 fc2Var) {
    }

    private final void E2(fc2 fc2Var) {
    }

    private final void F0(fc2 fc2Var) {
    }

    private final void F2(fc2 fc2Var) {
    }

    private final void H0(fc2 fc2Var) {
    }

    private final void K2(fc2 fc2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(fc2 fc2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(fc2 fc2Var) {
    }

    private final void N2(fc2 fc2Var) {
    }

    private final void O2(fc2 fc2Var) {
    }

    private final void P1(fc2 fc2Var) {
    }

    private final void P2(fc2 fc2Var) {
    }

    private final void P3(a77 a77Var) {
    }

    private final void Q3(a77 a77Var) {
    }

    private final void R0(fc2 fc2Var) {
    }

    private final void S0(fc2 fc2Var) {
    }

    private final void S1(fc2 fc2Var) {
    }

    private final void S2(fc2 fc2Var) {
    }

    private final void T2(fc2 fc2Var) {
    }

    private final void b1(fc2 fc2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(fc2 fc2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(x67 x67Var) {
    }

    private final void g1(x67 x67Var) {
    }

    private final void g2(fc2 fc2Var) {
    }

    private final void i0(fc2 fc2Var) {
    }

    private final void i3(fc2 fc2Var) {
    }

    private final void j3(fc2 fc2Var) {
    }

    private final void m0(fc2 fc2Var) {
    }

    private final void m3(fc2 fc2Var) {
    }

    private final void n2(fc2 fc2Var) {
    }

    private final void n3(fc2 fc2Var) {
    }

    private final void o1(fc2 fc2Var) {
    }

    private final void o2(fc2 fc2Var) {
    }

    private final void o3(a77 a77Var) {
    }

    private final void p2(fc2 fc2Var) {
    }

    private final void p3(a77 a77Var) {
    }

    private final void q3(fc2 fc2Var) {
    }

    private final void r3(fc2 fc2Var) {
    }

    private final void s1(fc2 fc2Var) {
    }

    private final void t0(fc2 fc2Var) {
    }

    private final void u3(fc2 fc2Var) {
    }

    private final void v0(fc2 fc2Var) {
    }

    private final void v3(fc2 fc2Var) {
    }

    private final void A3(fc2 fc2Var, boolean z) {
    }

    private final void B1(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void C1(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void C3(fc2 fc2Var, boolean z) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void R(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Z1(fc2 fc2Var, int i) {
    }

    private final void b2(fc2 fc2Var, int i) {
    }

    private final void c2(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(fc2 fc2Var, long j) {
    }

    private final void f2(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void f3(fc2 fc2Var, long j) {
    }

    private final void s2(fc2 fc2Var, int i) {
    }

    private final void s3(fc2 fc2Var, x68 x68Var) {
    }

    private final void t2(fc2 fc2Var, int i) {
    }

    private final void t3(fc2 fc2Var, x68 x68Var) {
    }

    private final void w3(fc2 fc2Var, boolean z) {
    }

    private final void y3(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void s(Looper looper, sj8 sj8Var) {
    }

    private final void B3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void D(fc2 fc2Var, float f2, float f3) {
    }

    private final void D3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void I(fc2 fc2Var, float f2, float f3) {
    }

    private final void I2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(fc2 fc2Var, float f2, float f3) {
    }

    private final void R2(fc2 fc2Var, float f2, float f3) {
    }

    private final void W2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void X1(fc2 fc2Var, int i, int i2) {
    }

    private final void X2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y1(fc2 fc2Var, int i, int i2) {
    }

    private final void Z0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(fc2 fc2Var, float f2, float f3) {
    }

    private final void l3(fc2 fc2Var, float f2, float f3) {
    }

    private final void w2(fc2 fc2Var, float f2, float f3) {
    }

    private final void x2(fc2 fc2Var, float f2, float f3) {
    }

    private final void x3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void z3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void Y2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void q2(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void r2(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void y2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void T0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
