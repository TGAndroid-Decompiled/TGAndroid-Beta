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
public final class ip3 implements iq3 {
    public static final n63 J0 = new n63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public oq3 F;
    public yu1 F0;
    public jq3 G;
    public float G0;
    public go3 H;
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
    public zm Z;
    public yp3 a;
    public long b;
    public tb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public zm e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final nvb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public lp3 s;
    public long s0;
    public xp3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final mp3 x = new mp3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public fo3 K = go3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final hc3 f0 = new hc3((byte) 21);
    public final d7 h0 = new d7(this, (byte) 17);
    public final cp3 l0 = new cp3(this, (byte) 6);
    public final cp3 n0 = new cp3(this, (byte) 7);
    public final p1 t0 = new p1(this, (byte) 23);
    public final cp3 u0 = new cp3(this, (byte) 8);
    public final cp3 v0 = new cp3(this, (byte) 9);
    public final cp3 w0 = new cp3(this, (byte) 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final cs I0 = new cs(this, (byte) 2);

    public ip3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        h41 Y = h41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624214, fg6.M0(2131754986, null), ul.U2(fg6.M0(2131754987, null))).j();
                return;
            }
        }
        if4.b("Dictation: style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        so3 V = DictationAsr.V(language);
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
            sb.append(h(str3));
        }
        String K02 = fg6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = fg6.D0().y;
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
            sb3.append(h(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String h(String str) {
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

    public static String[] j(String[] strArr, float[] fArr, int i) {
        String format;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int length = fArr.length;
            Integer[] numArr = new Integer[length];
            for (int i2 = 0; i2 < length; i2++) {
                numArr[i2] = Integer.valueOf(i2);
            }
            Arrays.sort(numArr, new jo3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = iq1.p(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = f10.k(sb, format, " of speech");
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
        Locale locale = fg6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String G0 = jbc.G0(language);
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
        for (int i7 = 1; i7 <= 20 && qo2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = qo2.f(i7 * 0.04f, i4, i3);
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
        jq3 jq3Var;
        DictationAsr.m0(str);
        DictationAsr.u(DictationAsr.V(str), str);
        this.w.setLanguage(L(str));
        if (this.r == 1 && (jq3Var = this.G) != null) {
            jq3Var.l(str);
        }
    }

    public final void E() {
        if4.b("Dictation: send from listening (" + z() + " chars)");
        jq3 jq3Var = this.G;
        if (jq3Var != null) {
            jq3Var.c();
        }
        this.G = null;
        ul.r(this.t0);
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
        tb2 tb2Var = this.b0;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
    }

    public final void H() {
        cs1 cs1Var;
        yu1 yu1Var;
        gw1 gw1Var = this.f.a.E3;
        if (gw1Var != null) {
            cs1Var = gw1Var.A0;
        } else {
            cs1Var = null;
        }
        if (cs1Var == null || (yu1Var = this.F0) == null) {
            return;
        }
        if (yu1Var != cs1Var) {
            cs csVar = this.I0;
            if (yu1Var != null) {
                yu1Var.t0(csVar);
            }
            this.F0 = cs1Var;
            cs1Var.i(csVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new ap3(this, (byte) 2));
        this.H0.addListener(new ji2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(n63.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        lp3 lp3Var = this.s;
        if (lp3Var != null && (lp3Var.a1 != f || lp3Var.Z0 != f2)) {
            lp3Var.a1 = f;
            lp3Var.Z0 = f2;
            lp3Var.invalidate();
        }
        xp3 xp3Var = this.w;
        if (xp3Var != null) {
            if (xp3Var.m0 != f || xp3Var.l0 != f2) {
                xp3Var.m0 = f;
                xp3Var.l0 = f2;
                xp3Var.invalidate();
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
        go3 go3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (go3Var = this.H) != null) {
                go3Var.b();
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
                oq3 oq3Var = this.F;
                if (oq3Var != null) {
                    oq3Var.f(false);
                }
            }
            this.J = null;
            this.K = go3.c;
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
            ul.r(this.l0);
            cp3 cp3Var = this.n0;
            DictationAsr.e0(cp3Var);
            DictationAsr.j(cp3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, n63.h);
            }
            ul.r(this.u0);
            lp3 lp3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            lp3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            lp3Var.R = z2;
            if (z2) {
                lp3Var.S = fArr[0] - lp3Var.getLeft();
                lp3Var.T = fArr[1] - lp3Var.getTop();
                lp3Var.U.setColor(i);
            }
            lp3 lp3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = lp3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            lp3Var2.A0 = z3;
            if (z3) {
                lp3Var2.getLocationInWindow(iArr);
                lp3Var2.B0 = fArr2[0] - iArr[0];
                lp3Var2.C0 = fArr2[1] - iArr[1];
                lp3Var2.D0 = fArr2[2];
                lp3Var2.E0 = i2;
                lp3Var2.F0 = 0L;
                Drawable drawable = lp3Var2.J0;
                if (drawable == null) {
                    drawable = lp3Var2.getResources().getDrawable(2131231514).mutate();
                    lp3Var2.J0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.j0 == null) {
                str = "null";
            } else {
                str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
            }
            if4.b("Dictation: commit morph from circle ".concat(str));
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
            xp3 xp3Var = this.w;
            if (q0 != null) {
                str2 = L(q0);
            } else {
                str2 = null;
            }
            xp3Var.setLanguage(str2);
            xp3 xp3Var2 = this.w;
            if (DictationAsr.L()) {
                strArr = K0;
            }
            xp3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                ul.f3(this.t0, 300L);
            }
            if (qh7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            jq3 jq3Var = new jq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            this.G = jq3Var;
            jq3Var.A = true;
            if4.b("Dictation: start simulated=" + z4);
            jq3 jq3Var2 = this.G;
            jq3Var2.i();
            aj3 aj3Var = new aj3(this, jq3Var2, (byte) 17);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            ul.f3(aj3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(go3.c);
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
            ArrayList arrayList = np3.g;
            hc3 hc3Var = this.f0;
            if (!arrayList.contains(hc3Var)) {
                arrayList.add(hc3Var);
            }
        }
        try {
            kua kuaVar = this.f.a.b2;
            if (kuaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = kuaVar.getBackgroundImage()) != null) {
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
        int i8 = svb.d6;
        nvb nvbVar = this.n;
        int w0 = svb.w0(i8, nvbVar);
        boolean c = mp3.c(w0);
        mp3 mp3Var = this.x;
        if (mp3Var.h != c) {
            mp3Var.h = c;
        }
        int i9 = svb.Pe;
        mp3.h(svb.w0(i9, nvbVar));
        mp3Var.g(this.e0, svb.w0(i9, nvbVar));
        int[] iArr = mp3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (b35.e != i10 || b35.f != i11) {
            b35.e = i10;
            b35.f = i11;
            Arrays.fill(b35.g[0], (Object) null);
        }
        if (this.s != null) {
            int w02 = svb.w0(i9, nvbVar) | (-16777216);
            lp3 lp3Var = this.s;
            int f = qo2.f(0.1f, w02, iArr[6]);
            int i12 = iArr[4];
            lp3Var.e1 = w02;
            lp3Var.f1 = f;
            lp3Var.g1 = i12;
            if (!lp3Var.p0) {
                lp3Var.q0 = w02;
                lp3Var.r0 = f;
                lp3Var.s0 = null;
                lp3Var.invalidate();
            }
            this.s.setDayIconBase(svb.w0(svb.Ll, nvbVar));
        }
        this.x0 = null;
        tb2 tb2Var = this.b0;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        lp3 lp3Var2 = this.s;
        if (lp3Var2 != null) {
            int i13 = svb.Ll;
            int w03 = svb.w0(i13, nvbVar);
            int w04 = svb.w0(i9, nvbVar);
            lp3Var2.d.setColor(w03);
            lp3Var2.e.setColor(w04);
            lp3Var2.f.setColor(w04);
            lp3Var2.invalidate();
            lp3 lp3Var3 = this.s;
            int w05 = svb.w0(i13, nvbVar);
            Paint paint = lp3Var3.d0;
            Paint paint2 = lp3Var3.c0;
            lp3Var3.p0 = c;
            if (c) {
                i = mp3.e(-13665281);
            } else {
                i = lp3Var3.e1;
            }
            lp3Var3.q0 = i;
            if (c) {
                i2 = mp3.e(-7447553);
            } else {
                i2 = lp3Var3.f1;
            }
            lp3Var3.r0 = i2;
            lp3Var3.s0 = null;
            Paint paint3 = lp3Var3.b0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(ul.O(0.66f));
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = ul.O(1.0f);
            float O2 = ul.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            lp3Var3.e0.setColor(w05);
            lp3Var3.invalidate();
            this.s.setSendIconColor(svb.w0(svb.Tf, nvbVar));
        }
        oq3 oq3Var = this.F;
        if (oq3Var != null) {
            oq3Var.c(x(svb.w0(i9, nvbVar), w0, c), svb.w0(svb.Le, nvbVar), c);
        }
        xp3 xp3Var = this.w;
        if (xp3Var != null) {
            xp3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.T(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(fg6.a0(null, null, 2131744927, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(fg6.M0(2131744912, null));
                return;
            }
            String M0 = fg6.M0(2131744926, null);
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
        oq3 oq3Var = this.F;
        Editable editableText = oq3Var.a.getEditableText();
        if (editableText != null) {
            oq3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        az1 az1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && az1Var != null) {
            inputMethodManager.restartInput(az1Var);
        }
        this.G = null;
        if (str2 != null) {
            if4.b("Dictation: stopped with error: ".concat(str2));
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
            k();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        ul.f3(this.u0, 460L);
        this.w.setStopMode(false);
        this.w.e(fg6.M0(2131744924, null), false);
        az1 az1Var2 = dVar.a.F0;
        az1Var2.setSelection(az1Var2.length());
        if (!this.p0) {
            az1Var2.requestFocus();
            ul.f3(new hf3(az1Var2, (byte) 17), 120L);
        }
        ul.f3(new cp3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, n63 n63Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new ap3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(n63Var);
        this.d0.start();
    }

    public final void c(fo3 fo3Var) {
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
            xp3 xp3Var = this.w;
            if (fo3Var.d) {
                a0 = fg6.M0(2131744923, null);
            } else {
                a0 = fg6.a0(null, null, 2131744936, fo3Var.a());
            }
            xp3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            lp3 lp3Var = this.s;
            if (lp3Var != null) {
                lp3Var.R0 = SystemClock.uptimeMillis();
                lp3Var.setVisibility(0);
                lp3Var.y = true;
                lp3Var.E = false;
                lp3Var.R = false;
                lp3Var.A0 = false;
                lp3Var.L0 = false;
                lp3Var.l0 = false;
                lp3Var.l1 = false;
                lp3Var.F.e(true, 1.0f);
                lp3Var.G.e(true, 0.0f);
                lp3Var.H.e(true, 0.0f);
                lp3Var.I.e(true, 0.0f);
                lp3Var.J.e(true, 1.0f);
                lp3Var.O0.e(true, 0.0f);
                lp3Var.b1 = 0L;
                lp3Var.N0.e(true, 1.0f);
                lp3Var.L = 3;
                lp3Var.invalidate();
            }
            tb2 tb2Var = this.b0;
            if (tb2Var != null) {
                tb2Var.invalidate();
            }
            fo3 fo3Var2 = this.K;
            this.K = fo3Var;
            this.H.a(fo3Var, str, new og(this, fo3Var2, z, fo3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        xp3 xp3Var = this.w;
        if (xp3Var != null) {
            xp3Var.setDetected(j(strArr, fArr, i));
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
        lp3 lp3Var = this.s;
        if (lp3Var != null) {
            lp3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void f(String str) {
        g(-1, str);
    }

    @Override
    public final void g(int i, String str) {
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
    public final void i(String str) {
        String L;
        xp3 xp3Var = this.w;
        if (xp3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            xp3Var.setLanguage(L);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new ap3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(n63.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        lp3 lp3Var = this.s;
        if (lp3Var == null) {
            return;
        }
        if (lp3Var.L == 3) {
            lp3Var.b1 = SystemClock.uptimeMillis() + j;
            lp3Var.c1 = Math.max(1L, j2);
            lp3Var.invalidate();
        }
        ul.f3(new cp3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        ul.r(this.t0);
        lp3 lp3Var = this.s;
        if (lp3Var != null) {
            lp3Var.setStopIsland(false);
        }
        ul.r(this.u0);
        ul.r(this.l0);
        cp3 cp3Var = this.v0;
        ul.r(cp3Var);
        cp3 cp3Var2 = this.w0;
        ul.r(cp3Var2);
        lp3 lp3Var2 = this.s;
        lp3Var2.L0 = true;
        lp3Var2.R = false;
        SystemClock.uptimeMillis();
        if (lp3Var2.J0 == null) {
            Drawable mutate = lp3Var2.getResources().getDrawable(2131231514).mutate();
            lp3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        lp3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        ul.f3(cp3Var, 30L);
        ul.f3(cp3Var2, 310L);
    }

    public final void n() {
        lm0 lm0Var;
        dm0 dm0Var;
        zm zmVar;
        d dVar = this.f;
        kua kuaVar = dVar.a.b2;
        lp3 lp3Var = this.s;
        Context context = this.h;
        if (lp3Var == null) {
            lp3 lp3Var2 = new lp3(context, this);
            this.s = lp3Var2;
            lp3Var2.setBorderColorSource(new bp3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        lp3 lp3Var3 = this.s;
        if (parent != kuaVar) {
            ul.D2(lp3Var3);
            kuaVar.addView(this.s, n0f.e(-1, -1, 80));
        } else {
            lp3Var3.bringToFront();
        }
        lp3 lp3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        ay1 ay1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        lp3Var4.b = ay1Var;
        lp3Var4.c = aVar;
        lp3Var4.setBubbleProvider(new in6(this));
        xp3 xp3Var = this.w;
        if (xp3Var == null) {
            xp3Var = new xp3(context, this.n, this);
            this.w = xp3Var;
        }
        ViewParent parent2 = xp3Var.getParent();
        xp3 xp3Var2 = this.w;
        if (parent2 != kuaVar) {
            ul.D2(xp3Var2);
            kuaVar.addView(this.w, n0f.e(-1, -1, 80));
        } else {
            xp3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.W7;
        tb2 F0 = chatActivityEnterView2.F0();
        tb2 tb2Var = this.b0;
        if (F0 != tb2Var) {
            zm zmVar2 = null;
            if (tb2Var != null) {
                tb2Var.f = null;
            }
            this.b0 = F0;
            if (F0 != null) {
                zmVar = new zm(F0, 0L, 380L, new n63(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                zmVar = null;
            }
            this.Z = zmVar;
            if (F0 != null) {
                zmVar2 = new zm(F0, 1L, 300L, n63.g);
            }
            this.e = zmVar2;
        }
        tb2 tb2Var2 = this.b0;
        if (tb2Var2 != null) {
            tb2Var2.f = new bp3(this, (byte) 1);
            nm0 nm0Var = dVar.a.K1;
            if (nm0Var != 0 && (lm0Var = tb2Var2.r) != null && (dm0Var = lm0Var.w) != null) {
                lm0 c = nm0Var.c(this.w, dm0Var, false);
                lm0 c2 = nm0Var.c(this.w, this.b0.r.w, false);
                xp3 xp3Var3 = this.w;
                lm0 c3 = nm0Var.c(xp3Var3, this.b0.r.w, false);
                xp3Var3.I = c;
                xp3Var3.J = c2;
                xp3Var3.K = c3;
                c.s(ul.M(18.0f));
                c2.s(ul.M(18.0f));
                c3.s(ul.M(18.0f));
                xp3 xp3Var4 = this.w;
                xp3Var4.setGearGlass(nm0Var.c(xp3Var4, this.b0.r.w, false));
                lp3 lp3Var5 = this.s;
                if (lp3Var5 != null) {
                    lp3Var5.setStopGlass(nm0Var.c(lp3Var5, new Object(), false));
                }
            }
        }
        az1 az1Var = dVar.a.F0;
        if (this.F == null) {
            oq3 oq3Var = new oq3(az1Var);
            this.F = oq3Var;
            oq3Var.h = new bp3(this, (byte) 2);
            this.a = new yp3(az1Var);
            az1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new go3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        jq3 jq3Var = this.G;
        if (jq3Var != null) {
            jq3Var.c();
        }
        this.G = null;
        go3 go3Var = this.H;
        if (go3Var != null) {
            go3Var.b();
        }
        if (s()) {
            m();
        }
        xp3 xp3Var = this.w;
        if (xp3Var != null) {
            xp3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        yp3 yp3Var = this.a;
        if (yp3Var != null) {
            yp3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        lp3 lp3Var = this.s;
        if (lp3Var != null && lp3Var.getRightMode() == 3) {
            this.s.e();
        }
        oq3 oq3Var = this.F;
        if (oq3Var != null) {
            oq3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        lm0 lm0Var;
        tb2 tb2Var = this.b0;
        if (tb2Var == null || (lm0Var = tb2Var.r) == null) {
            return false;
        }
        Rect rect = lm0Var.T.m;
        if (rect.isEmpty()) {
            return false;
        }
        tb2 tb2Var2 = this.b0;
        int[] iArr = this.E;
        tb2Var2.getLocationInWindow(iArr);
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
        tb2 tb2Var = this.b0;
        int[] iArr = this.C0;
        tb2Var.getLocationInWindow(iArr);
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
        jq3 jq3Var = this.G;
        if (jq3Var != null) {
            jq3Var.c();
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
            ul.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            jq3 jq3Var = this.G;
            if (jq3Var != null) {
                jq3Var.o();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
