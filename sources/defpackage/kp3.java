package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;
public final class kp3 implements kq3 {
    public static final r63 J0 = new r63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public qq3 F;
    public zu1 F0;
    public lq3 G;
    public float G0;
    public io3 H;
    public ValueAnimator H0;
    public int I;
    public String J;
    public String L;
    public boolean M;
    public int O;
    public boolean P;
    public float Q;
    public float R;
    public long S;
    public float U;
    public long V;
    public long W;
    public long X;
    public boolean Y;
    public fn Z;
    public aq3 a;
    public long b;
    public wb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public fn e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final ewb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public np3 s;
    public long s0;
    public zp3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final op3 x = new op3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public ho3 K = io3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final kc3 f0 = new kc3((byte) 21);
    public final d7 h0 = new d7(this, (byte) 16);
    public final ep3 l0 = new ep3(this, (byte) 6);
    public final ep3 n0 = new ep3(this, (byte) 7);
    public final p1 t0 = new p1(this, (byte) 23);
    public final ep3 u0 = new ep3(this, (byte) 8);
    public final ep3 v0 = new ep3(this, (byte) 9);
    public final ep3 w0 = new ep3(this, (byte) 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final js I0 = new js(this, (byte) 2);

    public kp3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        m41 Y = m41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624214, jh6.M0(2131754986, null), am.V2(jh6.M0(2131754987, null))).j();
                return;
            }
        }
        lf4.b("Dictation: style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        uo3 V = DictationAsr.V(language);
        if (V != null && V.d(language).length >= 2) {
            return R(DictationAsr.v0(V, language));
        }
        return t(str);
    }

    public static String R(String str) {
        String S = S(str);
        if (S == null) {
            return t(str);
        }
        return t(str) + " (" + S + ")";
    }

    public static String S(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(f(str3));
        }
        String K02 = jh6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = jh6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = C(split[0], split[i], locale);
            } else {
                if (split[i].matches("[A-Za-z]{2}|[0-9]{3}")) {
                    str2 = new Locale.Builder().setRegion(split[i]).build().getDisplayCountry(locale);
                }
                str2 = null;
            }
            z = (TextUtils.isEmpty(str2) || str2.equalsIgnoreCase(split[i])) ? false : false;
            if (i > 1) {
                sb2.append(", ");
                sb3.append(", ");
            }
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(str2.substring(0, 1).toUpperCase(locale));
                sb2.append(str2.substring(1));
            }
            sb3.append(f(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String f(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb.append(substring.toUpperCase(locale));
        sb.append(str.substring(1).toLowerCase(locale));
        return sb.toString();
    }

    public static String[] h(String[] strArr, float[] fArr, int i) {
        String format;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int length = fArr.length;
            Integer[] numArr = new Integer[length];
            for (int i2 = 0; i2 < length; i2++) {
                numArr[i2] = Integer.valueOf(i2);
            }
            Arrays.sort(numArr, new lo3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = kq1.p(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = j10.k(sb, format, " of speech");
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
                i4 = i5;
            }
            return strArr2;
        }
        return K0;
    }

    public static String t(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = jh6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String G0 = xbc.G0(language);
        if (G0 != null) {
            return G0;
        }
        return language;
    }

    public static int x(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && vo2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = vo2.f(i7 * 0.04f, i4, i3);
        }
        return i6;
    }

    public final String A(String str) {
        String str2;
        String str3 = "";
        if (str == null) {
            str = "";
        }
        this.N = str;
        if (this.O <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.O;
        if (length <= i) {
            str2 = "";
        } else {
            str2 = str.substring(i);
        }
        int i2 = 0;
        while (i2 < str2.length() && Character.isWhitespace(str2.charAt(i2))) {
            i2++;
        }
        String substring = str2.substring(i2);
        if (substring.isEmpty()) {
            return "";
        }
        if (this.P) {
            str3 = " ";
        }
        return str3.concat(substring);
    }

    public final String B() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return "";
        }
        return text.subSequence(Math.min(this.I, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        lq3 lq3Var;
        DictationAsr.m0(str);
        DictationAsr.u(DictationAsr.V(str), str);
        this.w.setLanguage(L(str));
        if (this.r == 1 && (lq3Var = this.G) != null) {
            lq3Var.l(str);
        }
    }

    public final void E() {
        lf4.b("Dictation: send from listening (" + z() + " chars)");
        lq3 lq3Var = this.G;
        if (lq3Var != null) {
            lq3Var.c();
        }
        this.G = null;
        am.r(this.t0);
        this.F.a();
        this.s.setStopIsland(false);
        d dVar = this.f;
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.c0 = 0.0f;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dVar.e(0.0f);
        this.s.e();
        dVar.b();
        dVar.a.D1();
    }

    public final void F(boolean z) {
        az1 az1Var = this.f.a.F0;
        if (az1Var != null && z && az1Var != null) {
            az1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        wb2 wb2Var = this.b0;
        if (wb2Var != null) {
            wb2Var.invalidate();
        }
    }

    public final void H() {
        fs1 fs1Var;
        zu1 zu1Var;
        hw1 hw1Var = this.f.a.E3;
        if (hw1Var != null) {
            fs1Var = hw1Var.A0;
        } else {
            fs1Var = null;
        }
        if (fs1Var == null || (zu1Var = this.F0) == null) {
            return;
        }
        if (zu1Var != fs1Var) {
            js jsVar = this.I0;
            if (zu1Var != null) {
                zu1Var.t0(jsVar);
            }
            this.F0 = fs1Var;
            fs1Var.i(jsVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new cp3(this, (byte) 2));
        this.H0.addListener(new ni2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(r63.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        np3 np3Var = this.s;
        if (np3Var != null && (np3Var.a1 != f || np3Var.Z0 != f2)) {
            np3Var.a1 = f;
            np3Var.Z0 = f2;
            np3Var.invalidate();
        }
        zp3 zp3Var = this.w;
        if (zp3Var != null) {
            if (zp3Var.m0 != f || zp3Var.l0 != f2) {
                zp3Var.m0 = f;
                zp3Var.l0 = f2;
                zp3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        az1 az1Var = this.f.a.F0;
        if (az1Var != null) {
            az1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        int length;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        boolean z4;
        long j;
        io3 io3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (io3Var = this.H) != null) {
                io3Var.b();
            }
            n();
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            String[] strArr = null;
            this.B0 = null;
            d dVar = this.f;
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.A1 = 0.0f;
            chatActivityEnterView.v2();
            Editable text = dVar.a.F0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                H();
                qq3 qq3Var = this.F;
                if (qq3Var != null) {
                    qq3Var.f(false);
                }
            }
            this.J = null;
            this.K = io3.c;
            if (text == null) {
                length = 0;
            } else {
                length = text.length();
            }
            if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                this.M = true;
                text.append(' ');
                this.M = false;
                length++;
            }
            this.I = length;
            this.N = "";
            this.O = 0;
            this.P = false;
            J(1);
            dVar.b();
            this.V = SystemClock.uptimeMillis();
            am.r(this.l0);
            ep3 ep3Var = this.n0;
            DictationAsr.e0(ep3Var);
            DictationAsr.j(ep3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, r63.h);
            }
            am.r(this.u0);
            np3 np3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            np3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            np3Var.R = z2;
            if (z2) {
                np3Var.S = fArr[0] - np3Var.getLeft();
                np3Var.T = fArr[1] - np3Var.getTop();
                np3Var.U.setColor(i);
            }
            np3 np3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = np3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            np3Var2.A0 = z3;
            if (z3) {
                np3Var2.getLocationInWindow(iArr);
                np3Var2.B0 = fArr2[0] - iArr[0];
                np3Var2.C0 = fArr2[1] - iArr[1];
                np3Var2.D0 = fArr2[2];
                np3Var2.E0 = i2;
                np3Var2.F0 = 0L;
                Drawable drawable = np3Var2.J0;
                if (drawable == null) {
                    drawable = np3Var2.getResources().getDrawable(2131231514).mutate();
                    np3Var2.J0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.j0 == null) {
                str = "null";
            } else {
                str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
            }
            lf4.b("Dictation: commit morph from circle ".concat(str));
            this.j0 = null;
            this.i0 = null;
            if (!z) {
                this.s.setShown(true);
                this.s.setRightMode(0);
            }
            this.x.f();
            G(true);
            F(true);
            if (!z) {
                this.s.setStopIsland(true);
            }
            String q0 = DictationAsr.q0();
            zp3 zp3Var = this.w;
            if (q0 != null) {
                str2 = L(q0);
            } else {
                str2 = null;
            }
            zp3Var.setLanguage(str2);
            zp3 zp3Var2 = this.w;
            if (DictationAsr.L()) {
                strArr = K0;
            }
            zp3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                am.g3(this.t0, 300L);
            }
            if (li7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            lq3 lq3Var = new lq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            this.G = lq3Var;
            lq3Var.A = true;
            lf4.b("Dictation: start simulated=" + z4);
            lq3 lq3Var2 = this.G;
            lq3Var2.i();
            fg3 fg3Var = new fg3(this, lq3Var2, (byte) 18);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            am.g3(fg3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(io3.c);
        arrayList.addAll(this.H.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.F0.getText();
        if (text != null && text.length() > 0 && text.length() == this.I && Character.isWhitespace(text.charAt(text.length() - 1))) {
            this.M = true;
            text.delete(text.length() - 1, text.length());
            this.M = false;
        }
    }

    public final void P() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        Drawable backgroundImage;
        if (!this.g0) {
            this.g0 = true;
            ArrayList arrayList = pp3.g;
            kc3 kc3Var = this.f0;
            if (!arrayList.contains(kc3Var)) {
                arrayList.add(kc3Var);
            }
        }
        try {
            bva bvaVar = this.f.a.b2;
            if (bvaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = bvaVar.getBackgroundImage()) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Rect rect = new Rect(backgroundImage.getBounds());
                backgroundImage.setBounds(0, 0, 8, 8);
                backgroundImage.draw(canvas);
                backgroundImage.setBounds(rect);
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                for (int i6 = 0; i6 < 8; i6++) {
                    for (int i7 = 0; i7 < 8; i7++) {
                        int pixel = createBitmap.getPixel(i7, i6);
                        j += Color.red(pixel);
                        j2 += Color.green(pixel);
                        j3 += Color.blue(pixel);
                    }
                }
                createBitmap.recycle();
                this.e0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i8 = jwb.d6;
        ewb ewbVar = this.n;
        int w0 = jwb.w0(i8, ewbVar);
        boolean c = op3.c(w0);
        op3 op3Var = this.x;
        if (op3Var.h != c) {
            op3Var.h = c;
        }
        int i9 = jwb.Pe;
        op3.h(jwb.w0(i9, ewbVar));
        op3Var.g(this.e0, jwb.w0(i9, ewbVar));
        int[] iArr = op3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (g45.e != i10 || g45.f != i11) {
            g45.e = i10;
            g45.f = i11;
            Arrays.fill(g45.g[0], (Object) null);
        }
        if (this.s != null) {
            int w02 = jwb.w0(i9, ewbVar) | (-16777216);
            np3 np3Var = this.s;
            int f = vo2.f(0.1f, w02, iArr[6]);
            int i12 = iArr[4];
            np3Var.e1 = w02;
            np3Var.f1 = f;
            np3Var.g1 = i12;
            if (!np3Var.p0) {
                np3Var.q0 = w02;
                np3Var.r0 = f;
                np3Var.s0 = null;
                np3Var.invalidate();
            }
            this.s.setDayIconBase(jwb.w0(jwb.Ll, ewbVar));
        }
        this.x0 = null;
        wb2 wb2Var = this.b0;
        if (wb2Var != null) {
            wb2Var.invalidate();
        }
        np3 np3Var2 = this.s;
        if (np3Var2 != null) {
            int i13 = jwb.Ll;
            int w03 = jwb.w0(i13, ewbVar);
            int w04 = jwb.w0(i9, ewbVar);
            np3Var2.d.setColor(w03);
            np3Var2.e.setColor(w04);
            np3Var2.f.setColor(w04);
            np3Var2.invalidate();
            np3 np3Var3 = this.s;
            int w05 = jwb.w0(i13, ewbVar);
            Paint paint = np3Var3.d0;
            Paint paint2 = np3Var3.c0;
            np3Var3.p0 = c;
            if (c) {
                i = op3.e(-13665281);
            } else {
                i = np3Var3.e1;
            }
            np3Var3.q0 = i;
            if (c) {
                i2 = op3.e(-7447553);
            } else {
                i2 = np3Var3.f1;
            }
            np3Var3.r0 = i2;
            np3Var3.s0 = null;
            Paint paint3 = np3Var3.b0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(am.O(0.66f));
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = am.O(1.0f);
            float O2 = am.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            np3Var3.e0.setColor(w05);
            np3Var3.invalidate();
            this.s.setSendIconColor(jwb.w0(jwb.Tf, ewbVar));
        }
        qq3 qq3Var = this.F;
        if (qq3Var != null) {
            qq3Var.c(x(jwb.w0(i9, ewbVar), w0, c), jwb.w0(jwb.Le, ewbVar), c);
        }
        zp3 zp3Var = this.w;
        if (zp3Var != null) {
            zp3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.T(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(jh6.a0(null, null, 2131744904, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(jh6.M0(2131744889, null));
                return;
            }
            String M0 = jh6.M0(2131744903, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.V1("", true);
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null) {
                az1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override
    public final void a(String str, String str2) {
        if (!s()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String A = A(str);
            if (this.O <= 0 || !A.isEmpty()) {
                this.M = true;
                this.F.e(this.I, -1, A);
                this.M = false;
            }
        }
        qq3 qq3Var = this.F;
        Editable editableText = qq3Var.a.getEditableText();
        if (editableText != null) {
            qq3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        az1 az1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && az1Var != null) {
            inputMethodManager.restartInput(az1Var);
        }
        this.G = null;
        if (str2 != null) {
            lf4.b("Dictation: stopped with error: ".concat(str2));
        }
        if (z() <= 0 && (this.O <= 0 || dVar.a.F0.getText().toString().trim().length() <= 0)) {
            m();
            O();
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            dVar.b();
            return;
        }
        J(3);
        dVar.b();
        this.I = 0;
        this.s.setCancelShown(false);
        if (!this.p0) {
            i();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        am.g3(this.u0, 460L);
        this.w.setStopMode(false);
        this.w.e(jh6.M0(2131744901, null), false);
        az1 az1Var2 = dVar.a.F0;
        az1Var2.setSelection(az1Var2.length());
        if (!this.p0) {
            az1Var2.requestFocus();
            am.g3(new kf3(az1Var2, (byte) 17), 120L);
        }
        am.g3(new ep3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, r63 r63Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new cp3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(r63Var);
        this.d0.start();
    }

    public final void c(ho3 ho3Var) {
        boolean z;
        String a0;
        if (this.r == 3) {
            if (this.I > this.f.a.F0.length()) {
                this.I = 0;
            }
            String str = this.J;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.J = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (!z) {
                    this.J = null;
                    return;
                }
                return;
            }
            J(4);
            this.b = 0L;
            this.W = SystemClock.uptimeMillis();
            zp3 zp3Var = this.w;
            if (ho3Var.d) {
                a0 = jh6.M0(2131744900, null);
            } else {
                a0 = jh6.a0(null, null, 2131744913, ho3Var.a());
            }
            zp3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            np3 np3Var = this.s;
            if (np3Var != null) {
                np3Var.R0 = SystemClock.uptimeMillis();
                np3Var.setVisibility(0);
                np3Var.y = true;
                np3Var.E = false;
                np3Var.R = false;
                np3Var.A0 = false;
                np3Var.L0 = false;
                np3Var.l0 = false;
                np3Var.l1 = false;
                np3Var.F.e(true, 1.0f);
                np3Var.G.e(true, 0.0f);
                np3Var.H.e(true, 0.0f);
                np3Var.I.e(true, 0.0f);
                np3Var.J.e(true, 1.0f);
                np3Var.O0.e(true, 0.0f);
                np3Var.b1 = 0L;
                np3Var.N0.e(true, 1.0f);
                np3Var.L = 3;
                np3Var.invalidate();
            }
            wb2 wb2Var = this.b0;
            if (wb2Var != null) {
                wb2Var.invalidate();
            }
            ho3 ho3Var2 = this.K;
            this.K = ho3Var;
            this.H.a(ho3Var, str, new tg(this, ho3Var2, z, ho3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        zp3 zp3Var = this.w;
        if (zp3Var != null) {
            zp3Var.setDetected(h(strArr, fArr, i));
        }
    }

    @Override
    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.Q = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.q0;
            if (j == 0) {
                this.q0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.V = uptimeMillis;
            }
        } else {
            this.q0 = 0L;
        }
        np3 np3Var = this.s;
        if (np3Var != null) {
            np3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void g(String str) {
        j(-1, str);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new cp3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(r63.g);
        this.B0.start();
    }

    @Override
    public final void j(int i, String str) {
        int max;
        if (!s()) {
            return;
        }
        this.r0 = SystemClock.uptimeMillis();
        if (str == null) {
            str = "";
        }
        String A = A(str);
        if (i < 0) {
            max = -1;
        } else {
            max = Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
        }
        this.M = true;
        this.F.e(this.I, max, A);
        this.M = false;
    }

    @Override
    public final void k(String str) {
        String L;
        zp3 zp3Var = this.w;
        if (zp3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            zp3Var.setLanguage(L);
        }
    }

    public final void l(long j, long j2) {
        np3 np3Var = this.s;
        if (np3Var == null) {
            return;
        }
        if (np3Var.L == 3) {
            np3Var.b1 = SystemClock.uptimeMillis() + j;
            np3Var.c1 = Math.max(1L, j2);
            np3Var.invalidate();
        }
        am.g3(new ep3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        am.r(this.t0);
        np3 np3Var = this.s;
        if (np3Var != null) {
            np3Var.setStopIsland(false);
        }
        am.r(this.u0);
        am.r(this.l0);
        ep3 ep3Var = this.v0;
        am.r(ep3Var);
        ep3 ep3Var2 = this.w0;
        am.r(ep3Var2);
        np3 np3Var2 = this.s;
        np3Var2.L0 = true;
        np3Var2.R = false;
        SystemClock.uptimeMillis();
        if (np3Var2.J0 == null) {
            Drawable mutate = np3Var2.getResources().getDrawable(2131231514).mutate();
            np3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        np3Var2.invalidate();
        if (!this.p0) {
            i();
        }
        G(false);
        this.Q = 0.0f;
        am.g3(ep3Var, 30L);
        am.g3(ep3Var2, 310L);
    }

    public final void n() {
        rm0 rm0Var;
        jm0 jm0Var;
        fn fnVar;
        d dVar = this.f;
        bva bvaVar = dVar.a.b2;
        np3 np3Var = this.s;
        Context context = this.h;
        if (np3Var == null) {
            np3 np3Var2 = new np3(context, this);
            this.s = np3Var2;
            np3Var2.setBorderColorSource(new dp3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        np3 np3Var3 = this.s;
        if (parent != bvaVar) {
            am.E2(np3Var3);
            bvaVar.addView(this.s, b1f.e(-1, -1, 80));
        } else {
            np3Var3.bringToFront();
        }
        np3 np3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        by1 by1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        np3Var4.b = by1Var;
        np3Var4.c = aVar;
        np3Var4.setBubbleProvider(new xhd(this));
        zp3 zp3Var = this.w;
        if (zp3Var == null) {
            zp3Var = new zp3(context, this.n, this);
            this.w = zp3Var;
        }
        ViewParent parent2 = zp3Var.getParent();
        zp3 zp3Var2 = this.w;
        if (parent2 != bvaVar) {
            am.E2(zp3Var2);
            bvaVar.addView(this.w, b1f.e(-1, -1, 80));
        } else {
            zp3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.W7;
        wb2 F0 = chatActivityEnterView2.F0();
        wb2 wb2Var = this.b0;
        if (F0 != wb2Var) {
            fn fnVar2 = null;
            if (wb2Var != null) {
                wb2Var.f = null;
            }
            this.b0 = F0;
            if (F0 != null) {
                fnVar = new fn(F0, 0L, 380L, new r63(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                fnVar = null;
            }
            this.Z = fnVar;
            if (F0 != null) {
                fnVar2 = new fn(F0, 1L, 300L, r63.g);
            }
            this.e = fnVar2;
        }
        wb2 wb2Var2 = this.b0;
        if (wb2Var2 != null) {
            wb2Var2.f = new dp3(this, (byte) 1);
            tm0 tm0Var = dVar.a.K1;
            if (tm0Var != 0 && (rm0Var = wb2Var2.r) != null && (jm0Var = rm0Var.w) != null) {
                rm0 c = tm0Var.c(this.w, jm0Var, false);
                rm0 c2 = tm0Var.c(this.w, this.b0.r.w, false);
                zp3 zp3Var3 = this.w;
                rm0 c3 = tm0Var.c(zp3Var3, this.b0.r.w, false);
                zp3Var3.I = c;
                zp3Var3.J = c2;
                zp3Var3.K = c3;
                c.s(am.M(18.0f));
                c2.s(am.M(18.0f));
                c3.s(am.M(18.0f));
                zp3 zp3Var4 = this.w;
                zp3Var4.setGearGlass(tm0Var.c(zp3Var4, this.b0.r.w, false));
                np3 np3Var5 = this.s;
                if (np3Var5 != null) {
                    np3Var5.setStopGlass(tm0Var.c(np3Var5, new Object(), false));
                }
            }
        }
        az1 az1Var = dVar.a.F0;
        if (this.F == null) {
            qq3 qq3Var = new qq3(az1Var);
            this.F = qq3Var;
            qq3Var.h = new dp3(this, (byte) 2);
            this.a = new aq3(az1Var);
            az1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new io3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        lq3 lq3Var = this.G;
        if (lq3Var != null) {
            lq3Var.c();
        }
        this.G = null;
        io3 io3Var = this.H;
        if (io3Var != null) {
            io3Var.b();
        }
        if (s()) {
            m();
        }
        zp3 zp3Var = this.w;
        if (zp3Var != null) {
            zp3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        aq3 aq3Var = this.a;
        if (aq3Var != null) {
            aq3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        np3 np3Var = this.s;
        if (np3Var != null && np3Var.getRightMode() == 3) {
            this.s.e();
        }
        qq3 qq3Var = this.F;
        if (qq3Var != null) {
            qq3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        rm0 rm0Var;
        wb2 wb2Var = this.b0;
        if (wb2Var == null || (rm0Var = wb2Var.r) == null) {
            return false;
        }
        Rect rect = rm0Var.T.m;
        if (rect.isEmpty()) {
            return false;
        }
        wb2 wb2Var2 = this.b0;
        int[] iArr = this.E;
        wb2Var2.getLocationInWindow(iArr);
        rectF.set(rect);
        rectF.offset(iArr[0], iArr[1]);
        return true;
    }

    public final boolean q() {
        if (this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        if (this.p0 && this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        byte b = this.r;
        if (b == 1 || b == 2) {
            return true;
        }
        return false;
    }

    public final boolean u(float[] fArr) {
        az1 az1Var = this.f.a.F0;
        if (this.b0 == null || az1Var == null || az1Var.getLayout() == null) {
            return false;
        }
        wb2 wb2Var = this.b0;
        int[] iArr = this.C0;
        wb2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.D0;
        az1Var.getLocationInWindow(iArr2);
        fArr[0] = (az1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - az1Var.getScrollX();
        fArr[1] = (az1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - az1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        lq3 lq3Var = this.G;
        if (lq3Var != null) {
            lq3Var.c();
        }
        this.G = null;
        d dVar = this.f;
        Editable text = dVar.a.F0.getText();
        if (text != null && this.I <= text.length()) {
            this.M = true;
            this.F.a();
            text.delete(this.I, text.length());
            this.M = false;
        }
        O();
        m();
        F(false);
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        J(0);
        dVar.b();
    }

    public final void w() {
        if (this.r == 1) {
            am.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            lq3 lq3Var = this.G;
            if (lq3Var != null) {
                lq3Var.o();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
