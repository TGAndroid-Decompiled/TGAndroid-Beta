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
public final class lof implements wr2, pda, b8c, y51, q28, sjb, xs3, ikc, e9d, ml0, kva, sc2, bb8 {
    public static lof b;
    public static final lof c = new lof((byte) 1);
    public static final lof d = new lof((byte) 2);
    public static final lof e = new lof((byte) 4);
    public static final lof f = new lof((byte) 5);
    public static final lof h = new lof((byte) 6);
    public static final lof n = new lof((byte) 7);
    public static final lof r = new lof((byte) 8);
    public static final lof s = new lof((byte) 9);
    public static final lof w = new lof((byte) 10);
    public static final lof x = new lof((byte) 11);
    public static final lof y = new lof((byte) 12);
    public final byte a;

    public lof(byte b2) {
        this.a = b2;
    }

    public static ck0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        ck0 ck0Var = new ck0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = ck0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (ck0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    ck0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return ck0Var;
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
            throw new tib("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new tib("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void U3(ayd aydVar, cb6 cb6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        ha4[] ha4VarArr;
        IInterface n9dVar;
        IInterface n9dVar2;
        synchronized (aydVar.G) {
            nwd nwdVar = (nwd) aydVar.G.remove(cb6Var);
            if (nwdVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ha4 ha4Var = null;
            nwdVar.b.j().b = null;
            if (z) {
                gxe gxeVar = aydVar.B;
                if (gxeVar == null) {
                    ha4VarArr = null;
                } else {
                    ha4VarArr = gxeVar.b;
                }
                if (ha4VarArr != null) {
                    int length = ha4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ha4 ha4Var2 = ha4VarArr[i];
                        if ("location_updates_with_callback".equals(ha4Var2.a)) {
                            ha4Var = ha4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ha4Var != null && ha4Var.b() >= 1) {
                        hdf hdfVar = (hdf) aydVar.k();
                        lud ludVar = new lud(Boolean.TRUE, taskCompletionSource);
                        Parcel R = hdfVar.R();
                        int i2 = ard.a;
                        R.writeInt(1);
                        int r2 = x3f.r(R, 20293);
                        x3f.q(R, 1, 4);
                        R.writeInt(2);
                        x3f.f(R, 3, nwdVar);
                        x3f.s(R, r2);
                        ard.c(R, ludVar);
                        hdfVar.V(R, 89);
                    }
                }
                hdf hdfVar2 = (hdf) aydVar.k();
                xud xudVar = new xud(taskCompletionSource);
                int i3 = nwd.c;
                IInterface queryLocalInterface = nwdVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof ilf) {
                    n9dVar = (ilf) queryLocalInterface;
                } else {
                    n9dVar = new n9d(nwdVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = xudVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof p2f) {
                    n9dVar2 = (p2f) queryLocalInterface2;
                } else {
                    n9dVar2 = new n9d(xudVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = hdfVar2.R();
                int i4 = ard.a;
                R2.writeInt(1);
                int r3 = x3f.r(R2, 20293);
                x3f.q(R2, 1, 4);
                R2.writeInt(2);
                x3f.f(R2, 5, n9dVar.asBinder());
                x3f.f(R2, 6, n9dVar2.asBinder());
                x3f.s(R2, r3);
                hdfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final void A(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int B(kq4 kq4Var) {
        String str = kq4Var.t;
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
        ue6.j(m00.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1() {
        byte b2 = this.a;
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean D1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object J(dj9 dj9Var) {
        return null;
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ri8 M1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N0(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void P(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(yc2 yc2Var, a88 a88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final xv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(a87 a87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0() {
        byte b2 = this.a;
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(a87 a87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new a59(qdc.class, Executor.class));
                f2.getClass();
                return new w64((Executor) f2);
            case 4:
                return new dm7(dn2Var.H(cm7.class));
            default:
                return new cm7(dn2Var.c(txd.class));
        }
    }

    @Override
    public final void X0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        byte b2 = this.a;
        return null;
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
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final rs3 c(us3 us3Var, kq4 kq4Var) {
        if (kq4Var.x == null) {
            return null;
        }
        return new b64(new qs3(6001, new Exception()));
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d2(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Object e() {
        return new dn7(true);
    }

    @Override
    public final void e0(a87 a87Var) {
        byte b2 = this.a;
    }

    @Override
    public final ws3 f(us3 us3Var, kq4 kq4Var) {
        return ws3.t;
    }

    @Override
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float g1() {
        return 0.0f;
    }

    @Override
    public final void g2() {
        byte b2 = this.a;
    }

    @Override
    public final void h() {
        byte b2 = this.a;
    }

    @Override
    public final void h0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final boolean i(kq4 kq4Var) {
        String str = kq4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void i1(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void i2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] j(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void k(Object obj, sdc sdcVar) {
        yw4 a;
        Map a2 = ((dn7) obj).a();
        so8 n2 = uo8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((po8) entry.getKey()).a;
            if (value instanceof Boolean) {
                xo8 v = zo8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((zo8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                xo8 v2 = zo8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((zo8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                xo8 v3 = zo8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((zo8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                xo8 v4 = zo8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((zo8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                xo8 v5 = zo8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((zo8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                xo8 v6 = zo8.v();
                v6.c();
                ((zo8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                xo8 v7 = zo8.v();
                vo8 o = wo8.o();
                o.c();
                ((wo8) o.b).l((Set) value);
                v7.c();
                ((zo8) v7.b).D((wo8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                xo8 v8 = zo8.v();
                byte[] bArr = (byte[]) value;
                z51 j = z51.j(0, bArr.length, bArr);
                v8.c();
                ((zo8) v8.b).x(j);
                a = v8.a();
            } else {
                qmb.g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((uo8) n2.b).m().put(str, (zo8) a);
        }
        uo8 uo8Var = (uo8) n2.a();
        int a3 = uo8Var.a(null);
        Logger logger = am2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        am2 am2Var = new am2(sdcVar, a3);
        uo8Var.b(am2Var);
        if (am2Var.d > 0) {
            am2Var.j();
        }
    }

    @Override
    public final void k0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(a87 a87Var) {
        byte b2 = this.a;
        return pp1.a(a87Var);
    }

    @Override
    public final boolean m2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final StackTraceElement[] n(StackTraceElement[] stackTraceElementArr) {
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
    public final boolean n1(yc2 yc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object o(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            uo8 o = uo8.o(fileInputStream);
            dn7 dn7Var = new dn7(false);
            qo8[] qo8VarArr = (qo8[]) Arrays.copyOf(new qo8[0], 0);
            dn7Var.b();
            if (qo8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    zo8 zo8Var = (zo8) entry.getValue();
                    str.getClass();
                    zo8Var.getClass();
                    int u = zo8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = ro8.a[yo8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            dn7Var.d(new po8(str), Boolean.valueOf(zo8Var.l()));
                            break;
                        case 2:
                            dn7Var.d(new po8(str), Float.valueOf(zo8Var.p()));
                            break;
                        case 3:
                            dn7Var.d(new po8(str), Double.valueOf(zo8Var.o()));
                            break;
                        case 4:
                            dn7Var.d(new po8(str), Integer.valueOf(zo8Var.q()));
                            break;
                        case 5:
                            dn7Var.d(new po8(str), Long.valueOf(zo8Var.r()));
                            break;
                        case 6:
                            po8 po8Var = new po8(str);
                            String s2 = zo8Var.s();
                            s2.getClass();
                            dn7Var.d(po8Var, s2);
                            break;
                        case 7:
                            po8 po8Var2 = new po8(str);
                            pu5 n2 = zo8Var.t().n();
                            n2.getClass();
                            dn7Var.d(po8Var2, vm2.m(n2));
                            break;
                        case 8:
                            po8 po8Var3 = new po8(str);
                            z51 m = zo8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = qu5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            dn7Var.d(po8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new dn7(new LinkedHashMap(dn7Var.a()), true);
            }
            qo8 qo8Var = qo8VarArr[0];
            throw null;
        } catch (cv5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void o2() {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.ck0 p(java.lang.String r27, defpackage.lf0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lof.p(java.lang.String, lf0, java.util.EnumMap):ck0");
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final frb p2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q1(x77 x77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean r() {
        y40 y40Var = ctb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            ctb.d5 = y40Var;
        }
        if (y40Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void s(boolean z, float[] fArr) {
        y40 y40Var = ctb.d5;
        if (y40Var == null) {
            y40Var = new y40();
            ctb.d5 = y40Var;
        }
        y40Var.d(z, fArr);
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int u0() {
        return 0;
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final ujb v(kq4 kq4Var) {
        char c2;
        String str = kq4Var.t;
        List list = kq4Var.w;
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
                    m28 m28Var = new m28((byte[]) list.get(0));
                    int H = m28Var.H();
                    int H2 = m28Var.H();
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
                    obj.e = new pt3(0, new int[]{0, -1, -16777216, -8421505}, as2.i(), as2.j());
                    obj.f = new vt3(H, H2);
                    return obj;
                case 1:
                    return new rda((byte) 12);
                case 2:
                    return new uh4((byte) 21);
                case 3:
                    return new pob((byte) 4);
                case 4:
                    return new tcc(list);
                case 5:
                    return new wua(list);
                case 6:
                    return new msc(list);
                case 7:
                    return new hjb();
                case '\b':
                    return new rbc();
            }
        }
        ue6.j(m00.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final float w0() {
        return -1.0f;
    }

    @Override
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final int x(kq4 kq4Var) {
        if (kq4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final Object y(Uri uri, r83 r83Var) {
        return Long.valueOf(jhc.W(new BufferedReader(new InputStreamReader(r83Var)).readLine()));
    }

    @Override
    public final float y0() {
        return -1.0f;
    }

    @Override
    public final void y1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    private final void B0() {
    }

    private final void C0() {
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

    private final void c0() {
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

    private final void A1(yc2 yc2Var) {
    }

    private final void E0(yc2 yc2Var) {
    }

    private final void E1(yc2 yc2Var) {
    }

    private final void E2(yc2 yc2Var) {
    }

    private final void F2(yc2 yc2Var) {
    }

    private final void G0(yc2 yc2Var) {
    }

    private final void H1(yc2 yc2Var) {
    }

    private final void K0(yc2 yc2Var) {
    }

    private final void K2(yc2 yc2Var) {
    }

    private final void K3(int i) {
    }

    private final void L2(yc2 yc2Var) {
    }

    private final void L3(int i) {
    }

    private final void M2(yc2 yc2Var) {
    }

    private final void N2(yc2 yc2Var) {
    }

    private final void O0(yc2 yc2Var) {
    }

    private final void O2(yc2 yc2Var) {
    }

    private final void P2(yc2 yc2Var) {
    }

    private final void P3(a87 a87Var) {
    }

    private final void Q3(a87 a87Var) {
    }

    private final void R1(yc2 yc2Var) {
    }

    private final void S2(yc2 yc2Var) {
    }

    private final void T2(yc2 yc2Var) {
    }

    private final void c1(yc2 yc2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(yc2 yc2Var) {
    }

    private final void d3(String str) {
    }

    private final void e1(x77 x77Var) {
    }

    private final void e2(yc2 yc2Var) {
    }

    private final void f1(x77 x77Var) {
    }

    private final void f2(yc2 yc2Var) {
    }

    private final void h2(yc2 yc2Var) {
    }

    private final void i3(yc2 yc2Var) {
    }

    private final void j0(yc2 yc2Var) {
    }

    private final void j1(yc2 yc2Var) {
    }

    private final void j2(yc2 yc2Var) {
    }

    private final void j3(yc2 yc2Var) {
    }

    private final void m3(yc2 yc2Var) {
    }

    private final void n0(yc2 yc2Var) {
    }

    private final void n3(yc2 yc2Var) {
    }

    private final void o3(a87 a87Var) {
    }

    private final void p1(yc2 yc2Var) {
    }

    private final void p3(a87 a87Var) {
    }

    private final void q0(yc2 yc2Var) {
    }

    private final void q3(yc2 yc2Var) {
    }

    private final void r3(yc2 yc2Var) {
    }

    private final void u3(yc2 yc2Var) {
    }

    private final void v3(yc2 yc2Var) {
    }

    private final void z0(yc2 yc2Var) {
    }

    private final void A3(yc2 yc2Var, boolean z) {
    }

    private final void C3(yc2 yc2Var, boolean z) {
    }

    private final void F1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void G1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void H2(String str, String str2) {
    }

    private final void I0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void V1(yc2 yc2Var, int i) {
    }

    private final void a2(yc2 yc2Var, int i) {
    }

    private final void b0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void b2(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void c2(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(yc2 yc2Var, long j) {
    }

    private final void f3(yc2 yc2Var, long j) {
    }

    private final void s1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void s2(yc2 yc2Var, int i) {
    }

    private final void s3(yc2 yc2Var, a88 a88Var) {
    }

    private final void t2(yc2 yc2Var, int i) {
    }

    private final void t3(yc2 yc2Var, a88 a88Var) {
    }

    private final void v1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void w3(yc2 yc2Var, boolean z) {
    }

    private final void y3(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void w(Looper looper, wk8 wk8Var) {
    }

    private final void B3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void D(yc2 yc2Var, float f2, float f3) {
    }

    private final void D3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void I(yc2 yc2Var, float f2, float f3) {
    }

    private final void I2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void Q2(yc2 yc2Var, float f2, float f3) {
    }

    private final void R2(yc2 yc2Var, float f2, float f3) {
    }

    private final void S1(yc2 yc2Var, int i, int i2) {
    }

    private final void T1(yc2 yc2Var, int i, int i2) {
    }

    private final void W2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y0(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void a1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void k3(yc2 yc2Var, float f2, float f3) {
    }

    private final void l3(yc2 yc2Var, float f2, float f3) {
    }

    private final void w2(yc2 yc2Var, float f2, float f3) {
    }

    private final void x2(yc2 yc2Var, float f2, float f3) {
    }

    private final void x3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void z3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void Y2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void k2(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void r2(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void y2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void R0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void W0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void G3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void H3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
