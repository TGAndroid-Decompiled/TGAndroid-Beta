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
public final class rrf implements ss2, kga, ebc, v61, s58, zmb, yt3, nnc, jcd, jm0, qya, nd2, de8 {
    public static rrf b;
    public static final rrf c = new rrf((byte) 1);
    public static final rrf d = new rrf((byte) 2);
    public static final rrf e = new rrf((byte) 4);
    public static final rrf f = new rrf((byte) 5);
    public static final rrf h = new rrf((byte) 6);
    public static final rrf n = new rrf((byte) 7);
    public static final rrf r = new rrf((byte) 8);
    public static final rrf s = new rrf((byte) 9);
    public static final rrf w = new rrf((byte) 10);
    public static final rrf x = new rrf((byte) 11);
    public static final rrf y = new rrf((byte) 12);
    public final byte a;

    public rrf(byte b2) {
        this.a = b2;
    }

    public static bl0 C(byte[][] bArr, int i) {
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
            throw new zlb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new zlb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void X3(g1e g1eVar, qd6 qd6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        hb4[] hb4VarArr;
        IInterface tcdVar;
        IInterface tcdVar2;
        synchronized (g1eVar.G) {
            tzd tzdVar = (tzd) g1eVar.G.remove(qd6Var);
            if (tzdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            hb4 hb4Var = null;
            tzdVar.b.j().b = null;
            if (z) {
                k0f k0fVar = g1eVar.B;
                if (k0fVar == null) {
                    hb4VarArr = null;
                } else {
                    hb4VarArr = k0fVar.b;
                }
                if (hb4VarArr != null) {
                    int length = hb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        hb4 hb4Var2 = hb4VarArr[i];
                        if ("location_updates_with_callback".equals(hb4Var2.a)) {
                            hb4Var = hb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (hb4Var != null && hb4Var.b() >= 1) {
                        ngf ngfVar = (ngf) g1eVar.k();
                        rxd rxdVar = new rxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = ngfVar.R();
                        int i2 = hud.a;
                        R.writeInt(1);
                        int r2 = i7f.r(R, 20293);
                        i7f.q(R, 1, 4);
                        R.writeInt(2);
                        i7f.f(R, 3, tzdVar);
                        i7f.s(R, r2);
                        hud.c(R, rxdVar);
                        ngfVar.V(R, 89);
                    }
                }
                ngf ngfVar2 = (ngf) g1eVar.k();
                dyd dydVar = new dyd(taskCompletionSource);
                int i3 = tzd.c;
                IInterface queryLocalInterface = tzdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof oof) {
                    tcdVar = (oof) queryLocalInterface;
                } else {
                    tcdVar = new tcd(tzdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = dydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof t5f) {
                    tcdVar2 = (t5f) queryLocalInterface2;
                } else {
                    tcdVar2 = new tcd(dydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = ngfVar2.R();
                int i4 = hud.a;
                R2.writeInt(1);
                int r3 = i7f.r(R2, 20293);
                i7f.q(R2, 1, 4);
                R2.writeInt(2);
                i7f.f(R2, 5, tcdVar.asBinder());
                i7f.f(R2, 6, tcdVar2.asBinder());
                i7f.s(R2, r3);
                ngfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final int A(sr4 sr4Var) {
        String str = sr4Var.t;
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
        ih6.i(j10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object B(wl9 wl9Var) {
        return null;
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int F0() {
        return 0;
    }

    @Override
    public final int F1() {
        return 0;
    }

    @Override
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final void H1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final ul8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void K0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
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
    public final void M1(td2 td2Var, cb8 cb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String O0(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final qw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void S(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T0() {
        byte b2 = this.a;
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(td2 td2Var, float f2, float f3) {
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int b2() {
        return 0;
    }

    @Override
    public final st3 c(vt3 vt3Var, sr4 sr4Var) {
        if (sr4Var.x == null) {
            return null;
        }
        return new c74(new rt3(6001, new Exception()));
    }

    @Override
    public final void c0(ca7 ca7Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new ep7(true);
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(rgc.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            case 4:
                return new eo7(ao2Var.G(do7.class));
            default:
                return new do7(ao2Var.c(z0e.class));
        }
    }

    @Override
    public final void d1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final xt3 e(vt3 vt3Var, sr4 sr4Var) {
        return xt3.t;
    }

    @Override
    public final void e2(td2 td2Var) {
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
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void i0(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j(sr4 sr4Var) {
        String str = sr4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j1(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean l() {
        w50 w50Var = jwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            jwb.d5 = w50Var;
        }
        if (w50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final mub l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final defpackage.bl0 m(java.lang.String r27, defpackage.jg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrf.m(java.lang.String, jg0, java.util.EnumMap):bl0");
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void m2(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        byte b2 = this.a;
        return kq1.a(ca7Var);
    }

    @Override
    public final void o(Object obj, tgc tgcVar) {
        jy4 a;
        Map a2 = ((ep7) obj).a();
        tr8 n2 = vr8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((qr8) entry.getKey()).a;
            if (value instanceof Boolean) {
                yr8 v = as8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((as8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                yr8 v2 = as8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((as8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                yr8 v3 = as8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((as8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                yr8 v4 = as8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((as8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                yr8 v5 = as8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((as8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                yr8 v6 = as8.v();
                v6.c();
                ((as8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                yr8 v7 = as8.v();
                wr8 o = xr8.o();
                o.c();
                ((xr8) o.b).l((Set) value);
                v7.c();
                ((as8) v7.b).D((xr8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                yr8 v8 = as8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((as8) v8.b).x(j);
                a = v8.a();
            } else {
                xpb.d("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((vr8) n2.b).m().put(str, (as8) a);
        }
        vr8 vr8Var = (vr8) n2.a();
        int a3 = vr8Var.a(null);
        Logger logger = xm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        xm2 xm2Var = new xm2(tgcVar, a3);
        vr8Var.b(xm2Var);
        if (xm2Var.d > 0) {
            xm2Var.j();
        }
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        byte b2 = this.a;
        return false;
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
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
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
    public final void q1(z97 z97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void r(boolean z, float[] fArr) {
        w50 w50Var = jwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            jwb.d5 = w50Var;
        }
        w50Var.d(z, fArr);
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final Object s(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            vr8 o = vr8.o(fileInputStream);
            ep7 ep7Var = new ep7(false);
            rr8[] rr8VarArr = (rr8[]) Arrays.copyOf(new rr8[0], 0);
            ep7Var.b();
            if (rr8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    as8 as8Var = (as8) entry.getValue();
                    str.getClass();
                    as8Var.getClass();
                    int u = as8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = sr8.a[zr8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            ep7Var.d(new qr8(str), Boolean.valueOf(as8Var.l()));
                            break;
                        case 2:
                            ep7Var.d(new qr8(str), Float.valueOf(as8Var.p()));
                            break;
                        case 3:
                            ep7Var.d(new qr8(str), Double.valueOf(as8Var.o()));
                            break;
                        case 4:
                            ep7Var.d(new qr8(str), Integer.valueOf(as8Var.q()));
                            break;
                        case 5:
                            ep7Var.d(new qr8(str), Long.valueOf(as8Var.r()));
                            break;
                        case 6:
                            qr8 qr8Var = new qr8(str);
                            String s2 = as8Var.s();
                            s2.getClass();
                            ep7Var.d(qr8Var, s2);
                            break;
                        case 7:
                            qr8 qr8Var2 = new qr8(str);
                            zw5 n2 = as8Var.t().n();
                            n2.getClass();
                            ep7Var.d(qr8Var2, sn2.m(n2));
                            break;
                        case 8:
                            qr8 qr8Var3 = new qr8(str);
                            w61 m = as8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = ax5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            ep7Var.d(qr8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new ep7(new LinkedHashMap(ep7Var.a()), true);
            }
            rr8 rr8Var = rr8VarArr[0];
            throw null;
        } catch (nx5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void s0(td2 td2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final void u(td2 td2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u1(td2 td2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final bnb v(sr4 sr4Var) {
        char c2;
        String str = sr4Var.t;
        List list = sr4Var.w;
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
                    o58 o58Var = new o58((byte[]) list.get(0));
                    int H = o58Var.H();
                    int H2 = o58Var.H();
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
                    obj.d = new ru3(719, 575, 0, 719, 0, 575);
                    obj.e = new qu3(0, new int[]{0, -1, -16777216, -8421505}, ws2.j(), ws2.k());
                    obj.f = new wu3(H, H2);
                    return obj;
                case 1:
                    return new k7d((byte) 12);
                case 2:
                    return new dd3();
                case 3:
                    return new qec((byte) 5);
                case 4:
                    return new ufc(list);
                case 5:
                    return new cya(list);
                case 6:
                    return new pvc(list);
                case 7:
                    return new nmb();
                case '\b':
                    return new xec();
            }
        }
        ih6.i(j10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(Uri uri, s93 s93Var) {
        return Long.valueOf(nkc.W(new BufferedReader(new InputStreamReader(s93Var)).readLine()));
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final int x(sr4 sr4Var) {
        if (sr4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(td2 td2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    private final void A2() {
    }

    private final void E0() {
    }

    private final void L0() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void h0() {
    }

    private final void o0() {
    }

    private final void z2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void A1(td2 td2Var) {
    }

    private final void A3(td2 td2Var) {
    }

    private final void D0(td2 td2Var) {
    }

    private final void E1(td2 td2Var) {
    }

    private final void J2(td2 td2Var) {
    }

    private final void K2(td2 td2Var) {
    }

    private final void M0(td2 td2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(td2 td2Var) {
    }

    private final void Q0(td2 td2Var) {
    }

    private final void Q1(td2 td2Var) {
    }

    private final void Q2(td2 td2Var) {
    }

    private final void R2(td2 td2Var) {
    }

    private final void S1(td2 td2Var) {
    }

    private final void S2(td2 td2Var) {
    }

    private final void S3(ca7 ca7Var) {
    }

    private final void T2(td2 td2Var) {
    }

    private final void T3(ca7 ca7Var) {
    }

    private final void U2(td2 td2Var) {
    }

    private final void V0(td2 td2Var) {
    }

    private final void W0(td2 td2Var) {
    }

    private final void X2(td2 td2Var) {
    }

    private final void Y2(td2 td2Var) {
    }

    private final void Z1(td2 td2Var) {
    }

    private final void c2(td2 td2Var) {
    }

    private final void g1(td2 td2Var) {
    }

    private final void h1(td2 td2Var) {
    }

    private final void h3(String str) {
    }

    private final void i3(String str) {
    }

    private final void l1(z97 z97Var) {
    }

    private final void n3(td2 td2Var) {
    }

    private final void o3(td2 td2Var) {
    }

    private final void r2(td2 td2Var) {
    }

    private final void r3(td2 td2Var) {
    }

    private final void s2(td2 td2Var) {
    }

    private final void s3(td2 td2Var) {
    }

    private final void t1(z97 z97Var) {
    }

    private final void t2(td2 td2Var) {
    }

    private final void t3(ca7 ca7Var) {
    }

    private final void u2(td2 td2Var) {
    }

    private final void u3(ca7 ca7Var) {
    }

    private final void v3(td2 td2Var) {
    }

    private final void w0(td2 td2Var) {
    }

    private final void w3(td2 td2Var) {
    }

    private final void y0(td2 td2Var) {
    }

    private final void z0(td2 td2Var) {
    }

    private final void z3(td2 td2Var) {
    }

    private final void B3(td2 td2Var, boolean z) {
    }

    private final void D3(td2 td2Var, boolean z) {
    }

    private final void F3(td2 td2Var, boolean z) {
    }

    private final void H3(td2 td2Var, boolean z) {
    }

    private final void K(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void O1(td2 td2Var, rr0 rr0Var) {
    }

    private final void P1(td2 td2Var, rr0 rr0Var) {
    }

    private final void R0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void U0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void X1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void Y1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void a0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void j3(td2 td2Var, long j) {
    }

    private final void k3(td2 td2Var, long j) {
    }

    private final void n2(td2 td2Var, int i) {
    }

    private final void o2(td2 td2Var, int i) {
    }

    private final void p2(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void q2(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void x2(td2 td2Var, int i) {
    }

    private final void x3(td2 td2Var, cb8 cb8Var) {
    }

    private final void y2(td2 td2Var, int i) {
    }

    private final void y3(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void h(Looper looper, zn8 zn8Var) {
    }

    private final void B2(td2 td2Var, float f2, float f3) {
    }

    private final void C2(td2 td2Var, float f2, float f3) {
    }

    private final void C3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void E3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void G3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void H(td2 td2Var, float f2, float f3) {
    }

    private final void I(td2 td2Var, float f2, float f3) {
    }

    private final void I3(td2 td2Var, boolean z, boolean z2) {
    }

    private final void N2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O2(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void V2(td2 td2Var, float f2, float f3) {
    }

    private final void W2(td2 td2Var, float f2, float f3) {
    }

    private final void b3(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void c3(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void e1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    private final void f2(td2 td2Var, int i, int i2) {
    }

    private final void g2(td2 td2Var, int i, int i2) {
    }

    private final void p3(td2 td2Var, float f2, float f3) {
    }

    private final void q3(td2 td2Var, float f2, float f3) {
    }

    private final void D2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void E2(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void v2(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void w2(td2 td2Var, float f2, float f3, boolean z) {
    }

    private final void F2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Z0(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void a1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
