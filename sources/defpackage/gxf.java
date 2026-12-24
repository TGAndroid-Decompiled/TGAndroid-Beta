package defpackage;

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
public final class gxf implements ct2, rja, xfc, v61, q88, drb, qu3, wsc, zhd, im0, c2b, rd2, zg8 {
    public static gxf b;
    public static final gxf c = new gxf((byte) 1);
    public static final gxf d = new gxf((byte) 2);
    public static final gxf e = new gxf((byte) 4);
    public static final gxf f = new gxf((byte) 5);
    public static final gxf h = new gxf((byte) 6);
    public static final gxf n = new gxf((byte) 7);
    public static final gxf r = new gxf((byte) 8);
    public static final gxf s = new gxf((byte) 9);
    public static final gxf w = new gxf((byte) 10);
    public static final gxf x = new gxf((byte) 11);
    public static final gxf y = new gxf((byte) 12);
    public final byte a;

    public gxf(byte b2) {
        this.a = b2;
    }

    public static al0 A(byte[][] bArr, int i) {
        int i2 = i << 1;
        al0 al0Var = new al0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = al0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (al0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    al0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return al0Var;
    }

    public static byte[][] M3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void P3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new wpb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new wpb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void S3(v6e v6eVar, df6 df6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        vb4[] vb4VarArr;
        IInterface iidVar;
        IInterface iidVar2;
        synchronized (v6eVar.G) {
            i5e i5eVar = (i5e) v6eVar.G.remove(df6Var);
            if (i5eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            vb4 vb4Var = null;
            i5eVar.b.j().b = null;
            if (z) {
                a6f a6fVar = v6eVar.B;
                if (a6fVar == null) {
                    vb4VarArr = null;
                } else {
                    vb4VarArr = a6fVar.b;
                }
                if (vb4VarArr != null) {
                    int length = vb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        vb4 vb4Var2 = vb4VarArr[i];
                        if ("location_updates_with_callback".equals(vb4Var2.a)) {
                            vb4Var = vb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (vb4Var != null && vb4Var.b() >= 1) {
                        cmf cmfVar = (cmf) v6eVar.k();
                        h3e h3eVar = new h3e(Boolean.TRUE, taskCompletionSource);
                        Parcel R = cmfVar.R();
                        int i2 = wzd.a;
                        R.writeInt(1);
                        int r2 = vcf.r(R, 20293);
                        vcf.q(R, 1, 4);
                        R.writeInt(2);
                        vcf.f(R, 3, i5eVar);
                        vcf.s(R, r2);
                        wzd.c(R, h3eVar);
                        cmfVar.V(R, 89);
                    }
                }
                cmf cmfVar2 = (cmf) v6eVar.k();
                t3e t3eVar = new t3e(taskCompletionSource);
                int i3 = i5e.c;
                IInterface queryLocalInterface = i5eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof duf) {
                    iidVar = (duf) queryLocalInterface;
                } else {
                    iidVar = new iid(i5eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = t3eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof jbf) {
                    iidVar2 = (jbf) queryLocalInterface2;
                } else {
                    iidVar2 = new iid(t3eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = cmfVar2.R();
                int i4 = wzd.a;
                R2.writeInt(1);
                int r3 = vcf.r(R2, 20293);
                vcf.q(R2, 1, 4);
                R2.writeInt(2);
                vcf.f(R2, 5, iidVar.asBinder());
                vcf.f(R2, 6, iidVar2.asBinder());
                vcf.s(R2, r3);
                cmfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final int B0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void C(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void D(boolean z, float[] fArr) {
        x50 x50Var = p0c.X4;
        if (x50Var == null) {
            x50Var = new x50();
            p0c.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void E1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int H0() {
        return 0;
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void J1() {
        byte b2 = this.a;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 1:
                Object j = ko2Var.j(new kb9(jlc.class, Executor.class));
                j.getClass();
                return new l84((Executor) j);
            case 4:
                return new iq7(ko2Var.F(hq7.class));
            default:
                return new hq7(ko2Var.d(o6e.class));
        }
    }

    @Override
    public final boolean K1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void L0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int P0() {
        return 0;
    }

    @Override
    public final int P1() {
        return 0;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final void S1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void U0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final qo8 V1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean X1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final jw1 Y() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Y0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void a1() {
        byte b2 = this.a;
    }

    @Override
    public final void a2(yd2 yd2Var) {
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
    public final void b0(yd2 yd2Var, n68 n68Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ku3 c(nu3 nu3Var, is4 is4Var) {
        if (is4Var.x == null) {
            return null;
        }
        return new q74(new ju3(6001, new Exception()));
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new ir7(true);
    }

    @Override
    public final void d0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final pu3 e(nu3 nu3Var, is4 is4Var) {
        return pu3.t;
    }

    @Override
    public final boolean e0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void e1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g(is4 is4Var) {
        String str = is4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void g1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void h(Object obj, llc llcVar) {
        gz4 a;
        Map a2 = ((ir7) obj).a();
        pu8 n2 = ru8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((mu8) entry.getKey()).a;
            if (value instanceof Boolean) {
                uu8 v = wu8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((wu8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                uu8 v2 = wu8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((wu8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                uu8 v3 = wu8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((wu8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                uu8 v4 = wu8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((wu8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                uu8 v5 = wu8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((wu8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                uu8 v6 = wu8.v();
                v6.c();
                ((wu8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                uu8 v7 = wu8.v();
                su8 o = tu8.o();
                o.c();
                ((tu8) o.b).l((Set) value);
                v7.c();
                ((wu8) v7.b).D((tu8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                uu8 v8 = wu8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((wu8) v8.b).x(j);
                a = v8.a();
            } else {
                cub.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((ru8) n2.b).m().put(str, (wu8) a);
        }
        ru8 ru8Var = (ru8) n2.a();
        int a3 = ru8Var.a(null);
        Logger logger = hn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        hn2 hn2Var = new hn2(llcVar, a3);
        ru8Var.b(hn2Var);
        if (hn2Var.d > 0) {
            hn2Var.j();
        }
    }

    @Override
    public final boolean h0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void i0(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k() {
        byte b2 = this.a;
    }

    @Override
    public final void k0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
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
    public final void l0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object m(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            ru8 o = ru8.o(fileInputStream);
            ir7 ir7Var = new ir7(false);
            nu8[] nu8VarArr = (nu8[]) Arrays.copyOf(new nu8[0], 0);
            ir7Var.b();
            if (nu8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    wu8 wu8Var = (wu8) entry.getValue();
                    str.getClass();
                    wu8Var.getClass();
                    int u = wu8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = ou8.a[vu8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            ir7Var.d(new mu8(str), Boolean.valueOf(wu8Var.l()));
                            break;
                        case 2:
                            ir7Var.d(new mu8(str), Float.valueOf(wu8Var.p()));
                            break;
                        case 3:
                            ir7Var.d(new mu8(str), Double.valueOf(wu8Var.o()));
                            break;
                        case 4:
                            ir7Var.d(new mu8(str), Integer.valueOf(wu8Var.q()));
                            break;
                        case 5:
                            ir7Var.d(new mu8(str), Long.valueOf(wu8Var.r()));
                            break;
                        case 6:
                            mu8 mu8Var = new mu8(str);
                            String s2 = wu8Var.s();
                            s2.getClass();
                            ir7Var.d(mu8Var, s2);
                            break;
                        case 7:
                            mu8 mu8Var2 = new mu8(str);
                            ly5 n2 = wu8Var.t().n();
                            n2.getClass();
                            ir7Var.d(mu8Var2, co2.m(n2));
                            break;
                        case 8:
                            mu8 mu8Var3 = new mu8(str);
                            w61 m = wu8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = my5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            ir7Var.d(mu8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new ir7(new LinkedHashMap(ir7Var.a()), true);
            }
            nu8 nu8Var = nu8VarArr[0];
            throw null;
        } catch (zy5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final frb n(is4 is4Var) {
        String str = is4Var.t;
        List list = is4Var.w;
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
                    return new gt2(list);
                case 1:
                    return new xcd((byte) 12);
                case 2:
                    return new pr4();
                case 3:
                    return new zob((byte) 7);
                case 4:
                    return new mkc(list);
                case 5:
                    return new o1b(list);
                case 6:
                    return new c1d(list);
                case 7:
                    return new sqb();
                case '\b':
                    return new pjc();
            }
        }
        vi6.i(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void n0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void o(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.al0 p(java.lang.String r27, defpackage.kg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxf.p(java.lang.String, kg0, java.util.EnumMap):al0");
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void p2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean q1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void q2() {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int r0() {
        return 0;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        byte b2 = this.a;
        return xr1.a(fc7Var);
    }

    @Override
    public final void r2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ba3 ba3Var) {
        return Long.valueOf(spc.W(new BufferedReader(new InputStreamReader(ba3Var)).readLine()));
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t() {
        byte b2 = this.a;
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean u() {
        x50 x50Var = p0c.X4;
        if (x50Var == null) {
            x50Var = new x50();
            p0c.X4 = x50Var;
        }
        if (x50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int v(is4 is4Var) {
        if (is4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void v1(cc7 cc7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void w0() {
        byte b2 = this.a;
    }

    @Override
    public final void w2() {
        byte b2 = this.a;
    }

    @Override
    public final Object x(cp9 cp9Var) {
        return null;
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    @Override
    public final ryb x2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int y(is4 is4Var) {
        String str = is4Var.t;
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
        vi6.i(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final int y1() {
        return 0;
    }

    @Override
    public final void y2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void Q() {
    }

    private final void Q3() {
    }

    private final void R() {
    }

    private final void R3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void l2() {
    }

    private final void m0() {
    }

    private final void m2() {
    }

    private final void o0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void E2(yd2 yd2Var) {
    }

    private final void F0(yd2 yd2Var) {
    }

    private final void F2(yd2 yd2Var) {
    }

    private final void H1(yd2 yd2Var) {
    }

    private final void I3(int i) {
    }

    private final void J3(int i) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L2(yd2 yd2Var) {
    }

    private final void M2(yd2 yd2Var) {
    }

    private final void N2(yd2 yd2Var) {
    }

    private final void N3(fc7 fc7Var) {
    }

    private final void O0(yd2 yd2Var) {
    }

    private final void O2(yd2 yd2Var) {
    }

    private final void O3(fc7 fc7Var) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void S(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void T(yd2 yd2Var) {
    }

    private final void T1(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void W0(yd2 yd2Var) {
    }

    private final void Y1(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void b2(yd2 yd2Var) {
    }

    private final void c3(String str) {
    }

    private final void d1(cc7 cc7Var) {
    }

    private final void d3(String str) {
    }

    private final void f1(cc7 cc7Var) {
    }

    private final void g0(yd2 yd2Var) {
    }

    private final void h1(yd2 yd2Var) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(yd2 yd2Var) {
    }

    private final void j0(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void m1(yd2 yd2Var) {
    }

    private final void m3(yd2 yd2Var) {
    }

    private final void n1(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(fc7 fc7Var) {
    }

    private final void p3(fc7 fc7Var) {
    }

    private final void q3(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void u0(yd2 yd2Var) {
    }

    private final void u3(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void y0(yd2 yd2Var) {
    }

    private final void z1(yd2 yd2Var) {
    }

    private final void A3(yd2 yd2Var, boolean z) {
    }

    private final void C0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void C3(yd2 yd2Var, boolean z) {
    }

    private final void D0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H2(String str, String str2) {
    }

    private final void J(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M1(yd2 yd2Var, int i) {
    }

    private final void N1(yd2 yd2Var, int i) {
    }

    private final void O1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void R1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void e3(yd2 yd2Var, long j) {
    }

    private final void f3(yd2 yd2Var, long j) {
    }

    private final void i2(yd2 yd2Var, int i) {
    }

    private final void k1(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void k2(yd2 yd2Var, int i) {
    }

    private final void l1(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void s3(yd2 yd2Var, n68 n68Var) {
    }

    private final void t3(yd2 yd2Var, n68 n68Var) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w3(yd2 yd2Var, boolean z) {
    }

    private final void y3(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void q(Looper looper, vq8 vq8Var) {
    }

    private final void B3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void D3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F(yd2 yd2Var, float f2, float f3) {
    }

    private final void I(yd2 yd2Var, float f2, float f3) {
    }

    private final void I1(yd2 yd2Var, int i, int i2) {
    }

    private final void I2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void L1(yd2 yd2Var, int i, int i2) {
    }

    private final void M0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void N0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void Q2(yd2 yd2Var, float f2, float f3) {
    }

    private final void R2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void k3(yd2 yd2Var, float f2, float f3) {
    }

    private final void l3(yd2 yd2Var, float f2, float f3) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3) {
    }

    private final void o2(yd2 yd2Var, float f2, float f3) {
    }

    private final void x3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void z3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void Y2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void Z2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void b3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void c2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void d2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void s2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void I0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void K0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void F3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
