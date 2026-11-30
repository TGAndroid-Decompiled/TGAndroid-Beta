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
import android.util.Log;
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
public final class ln3 implements lo3 {
    public static final t43 J0 = new t43(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public ro3 F;
    public ut1 F0;
    public mo3 G;
    public float G0;
    public nm3 H;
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
    public lm Z;
    public co3 a;
    public long b;
    public ga2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public lm e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final kqb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public on3 s;
    public long s0;
    public bo3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final qn3 x = new qn3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public mm3 K = nm3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final ma3 f0 = new ma3((byte) 19);
    public final b7 h0 = new b7(this, (byte) 17);
    public final fn3 l0 = new fn3(this, (byte) 6);
    public final fn3 n0 = new fn3(this, (byte) 7);
    public final p1 t0 = new p1(this, (byte) 21);
    public final fn3 u0 = new fn3(this, (byte) 8);
    public final fn3 v0 = new fn3(this, (byte) 9);
    public final fn3 w0 = new fn3(this, (byte) 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final kr I0 = new kr(this, (byte) 2);

    public ln3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        e31 Y = e31.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624213, sc6.M0(2131754986, null), gl.T2(sc6.M0(2131754987, null))).j();
                return;
            }
        }
        Log.d("Dictation", "style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        xm3 N = DictationAsr.N(language);
        if (N != null && N.d(language).length >= 2) {
            return R(DictationAsr.i0(N, language));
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
            sb.append(g(str3));
        }
        String K02 = sc6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = sc6.D0().y;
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
            sb3.append(g(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String g(String str) {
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
            Arrays.sort(numArr, new qm3(fArr, (byte) 1));
            int min = Math.min(5, length);
            String[] strArr2 = new String[min + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = dp1.n(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = b00.k(sb, format, " of speech");
            int i3 = 0;
            while (i3 < min) {
                int i4 = i3 + 1;
                strArr2[i4] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i3].intValue()], Float.valueOf(fArr[numArr[i3].intValue()] * 100.0f));
                i3 = i4;
            }
            return strArr2;
        }
        return K0;
    }

    public static String t(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = sc6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String L0 = i6c.L0(language);
        if (L0 != null) {
            return L0;
        }
        return language;
    }

    public static int x(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && en2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = en2.f(i7 * 0.04f, i4, i3);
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
        mo3 mo3Var;
        DictationAsr.b0(str);
        DictationAsr.t(DictationAsr.N(str));
        this.w.setLanguage(L(str));
        if (this.r == 1 && (mo3Var = this.G) != null) {
            mo3Var.j(str);
        }
    }

    public final void E() {
        Log.d("Dictation", "send from listening (" + z() + " chars)");
        mo3 mo3Var = this.G;
        if (mo3Var != null) {
            mo3Var.c();
        }
        this.G = null;
        gl.r(this.t0);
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
        dVar.a.E1();
    }

    public final void F(boolean z) {
        wx1 wx1Var = this.f.a.F0;
        if (wx1Var != null && z && wx1Var != null) {
            wx1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        ga2 ga2Var = this.b0;
        if (ga2Var != null) {
            ga2Var.invalidate();
        }
    }

    public final void H() {
        yq1 yq1Var;
        ut1 ut1Var;
        cv1 cv1Var = this.f.a.E3;
        if (cv1Var != null) {
            yq1Var = cv1Var.A0;
        } else {
            yq1Var = null;
        }
        if (yq1Var == null || (ut1Var = this.F0) == null) {
            return;
        }
        if (ut1Var != yq1Var) {
            kr krVar = this.I0;
            if (ut1Var != null) {
                ut1Var.t0(krVar);
            }
            this.F0 = yq1Var;
            yq1Var.i(krVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new dn3(this, (byte) 2));
        this.H0.addListener(new ln2(this, (byte) 13));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(t43.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        on3 on3Var = this.s;
        if (on3Var != null && (on3Var.a1 != f || on3Var.Z0 != f2)) {
            on3Var.a1 = f;
            on3Var.Z0 = f2;
            on3Var.invalidate();
        }
        bo3 bo3Var = this.w;
        if (bo3Var != null) {
            if (bo3Var.m0 != f || bo3Var.l0 != f2) {
                bo3Var.m0 = f;
                bo3Var.l0 = f2;
                bo3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        wx1 wx1Var = this.f.a.F0;
        if (wx1Var != null) {
            wx1Var.o1 = s();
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
        nm3 nm3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (nm3Var = this.H) != null) {
                nm3Var.b();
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
            chatActivityEnterView.x2();
            Editable text = dVar.a.F0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                H();
                ro3 ro3Var = this.F;
                if (ro3Var != null) {
                    ro3Var.f(false);
                }
            }
            this.J = null;
            this.K = nm3.c;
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
            gl.r(this.l0);
            fn3 fn3Var = this.n0;
            DictationAsr.V(fn3Var);
            DictationAsr.i(fn3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, t43.h);
            }
            gl.r(this.u0);
            on3 on3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            on3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            on3Var.R = z2;
            if (z2) {
                on3Var.S = fArr[0] - on3Var.getLeft();
                on3Var.T = fArr[1] - on3Var.getTop();
                on3Var.U.setColor(i);
            }
            on3 on3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = on3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            on3Var2.A0 = z3;
            if (z3) {
                on3Var2.getLocationInWindow(iArr);
                on3Var2.B0 = fArr2[0] - iArr[0];
                on3Var2.C0 = fArr2[1] - iArr[1];
                on3Var2.D0 = fArr2[2];
                on3Var2.E0 = i2;
                on3Var2.F0 = 0L;
                Drawable drawable = on3Var2.J0;
                if (drawable == null) {
                    drawable = on3Var2.getResources().getDrawable(2131231514).mutate();
                    on3Var2.J0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.j0 == null) {
                str = "null";
            } else {
                str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
            }
            Log.d("Dictation", "commit morph from circle ".concat(str));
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
            String e0 = DictationAsr.e0();
            bo3 bo3Var = this.w;
            if (e0 != null) {
                str2 = L(e0);
            } else {
                str2 = null;
            }
            bo3Var.setLanguage(str2);
            bo3 bo3Var2 = this.w;
            if (DictationAsr.E()) {
                strArr = K0;
            }
            bo3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                gl.e3(this.t0, 300L);
            }
            if (ce7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            this.G = new mo3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            Log.d("Dictation", "start simulated=" + z4);
            mo3 mo3Var = this.G;
            mo3Var.h();
            fe3 fe3Var = new fe3(this, mo3Var, (byte) 18);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            gl.e3(fe3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nm3.c);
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
            ArrayList arrayList = rn3.g;
            ma3 ma3Var = this.f0;
            if (!arrayList.contains(ma3Var)) {
                arrayList.add(ma3Var);
            }
        }
        try {
            jpa jpaVar = this.f.a.b2;
            if (jpaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = jpaVar.getBackgroundImage()) != null) {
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
        int i8 = pqb.d6;
        kqb kqbVar = this.n;
        int v0 = pqb.v0(i8, kqbVar);
        boolean c = qn3.c(v0);
        qn3 qn3Var = this.x;
        if (qn3Var.h != c) {
            qn3Var.h = c;
        }
        int i9 = pqb.Pe;
        qn3.h(pqb.v0(i9, kqbVar));
        qn3Var.g(this.e0, pqb.v0(i9, kqbVar));
        int[] iArr = qn3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (a05.e != i10 || a05.f != i11) {
            a05.e = i10;
            a05.f = i11;
            Arrays.fill(a05.g[0], (Object) null);
        }
        if (this.s != null) {
            int v02 = pqb.v0(i9, kqbVar) | (-16777216);
            on3 on3Var = this.s;
            int f = en2.f(0.1f, v02, iArr[6]);
            int i12 = iArr[4];
            on3Var.e1 = v02;
            on3Var.f1 = f;
            on3Var.g1 = i12;
            if (!on3Var.p0) {
                on3Var.q0 = v02;
                on3Var.r0 = f;
                on3Var.s0 = null;
                on3Var.invalidate();
            }
            this.s.setDayIconBase(pqb.v0(pqb.Nl, kqbVar));
        }
        this.x0 = null;
        ga2 ga2Var = this.b0;
        if (ga2Var != null) {
            ga2Var.invalidate();
        }
        on3 on3Var2 = this.s;
        if (on3Var2 != null) {
            int i13 = pqb.Nl;
            int v03 = pqb.v0(i13, kqbVar);
            int v04 = pqb.v0(i9, kqbVar);
            on3Var2.d.setColor(v03);
            on3Var2.e.setColor(v04);
            on3Var2.f.setColor(v04);
            on3Var2.invalidate();
            on3 on3Var3 = this.s;
            int v05 = pqb.v0(i13, kqbVar);
            Paint paint = on3Var3.d0;
            Paint paint2 = on3Var3.c0;
            on3Var3.p0 = c;
            if (c) {
                i = qn3.e(-13665281);
            } else {
                i = on3Var3.e1;
            }
            on3Var3.q0 = i;
            if (c) {
                i2 = qn3.e(-7447553);
            } else {
                i2 = on3Var3.f1;
            }
            on3Var3.r0 = i2;
            on3Var3.s0 = null;
            Paint paint3 = on3Var3.b0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(gl.O(0.66f));
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = gl.O(1.0f);
            float O2 = gl.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            on3Var3.e0.setColor(v05);
            on3Var3.invalidate();
            this.s.setSendIconColor(pqb.v0(pqb.Tf, kqbVar));
        }
        ro3 ro3Var = this.F;
        if (ro3Var != null) {
            ro3Var.c(x(pqb.v0(i9, kqbVar), v0, c), pqb.v0(pqb.Le, kqbVar), c);
        }
        bo3 bo3Var = this.w;
        if (bo3Var != null) {
            bo3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.L(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(sc6.a0(null, null, 2131744974, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(sc6.M0(2131744959, null));
                return;
            }
            String M0 = sc6.M0(2131744973, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.W1("", true);
            wx1 wx1Var = chatActivityEnterView.F0;
            if (wx1Var != null) {
                CharSequence concat2 = TextUtils.concat(M0, concat);
                qx qxVar = wx1Var.n1;
                if (qxVar == null) {
                    if (!TextUtils.isEmpty(concat2)) {
                        qxVar = new qx(wx1Var);
                        wx1Var.n1 = qxVar;
                    } else {
                        return;
                    }
                }
                qxVar.i(concat2, true);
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
        ro3 ro3Var = this.F;
        Editable editableText = ro3Var.a.getEditableText();
        if (editableText != null) {
            ro3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        wx1 wx1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && wx1Var != null) {
            inputMethodManager.restartInput(wx1Var);
        }
        this.G = null;
        if (str2 != null) {
            Log.d("Dictation", "stopped with error: ".concat(str2));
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
        gl.e3(this.u0, 460L);
        this.w.setStopMode(false);
        this.w.e(sc6.M0(2131744971, null), false);
        wx1 wx1Var2 = dVar.a.F0;
        wx1Var2.setSelection(wx1Var2.length());
        if (!this.p0) {
            wx1Var2.requestFocus();
            gl.e3(new ih3(wx1Var2, (byte) 16), 120L);
        }
        gl.e3(new fn3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, t43 t43Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new dn3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(t43Var);
        this.d0.start();
    }

    public final void c(mm3 mm3Var) {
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
            bo3 bo3Var = this.w;
            if (mm3Var.d) {
                a0 = sc6.M0(2131744970, null);
            } else {
                a0 = sc6.a0(null, null, 2131744983, mm3Var.a());
            }
            bo3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            on3 on3Var = this.s;
            if (on3Var != null) {
                on3Var.R0 = SystemClock.uptimeMillis();
                on3Var.setVisibility(0);
                on3Var.y = true;
                on3Var.E = false;
                on3Var.R = false;
                on3Var.A0 = false;
                on3Var.L0 = false;
                on3Var.l0 = false;
                on3Var.l1 = false;
                on3Var.F.e(true, 1.0f);
                on3Var.G.e(true, 0.0f);
                on3Var.H.e(true, 0.0f);
                on3Var.I.e(true, 0.0f);
                on3Var.J.e(true, 1.0f);
                on3Var.O0.e(true, 0.0f);
                on3Var.b1 = 0L;
                on3Var.N0.e(true, 1.0f);
                on3Var.L = 3;
                on3Var.invalidate();
            }
            ga2 ga2Var = this.b0;
            if (ga2Var != null) {
                ga2Var.invalidate();
            }
            mm3 mm3Var2 = this.K;
            this.K = mm3Var;
            this.H.a(mm3Var, str, new zf(this, mm3Var2, z, mm3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        bo3 bo3Var = this.w;
        if (bo3Var != null) {
            bo3Var.setDetected(j(strArr, fArr, i));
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
        on3 on3Var = this.s;
        if (on3Var != null) {
            on3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void f(String str) {
        h(-1, str);
    }

    @Override
    public final void h(int i, String str) {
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
        bo3 bo3Var = this.w;
        if (bo3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            bo3Var.setLanguage(L);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new dn3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(t43.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        on3 on3Var = this.s;
        if (on3Var == null) {
            return;
        }
        if (on3Var.L == 3) {
            on3Var.b1 = SystemClock.uptimeMillis() + j;
            on3Var.c1 = Math.max(1L, j2);
            on3Var.invalidate();
        }
        gl.e3(new fn3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        gl.r(this.t0);
        on3 on3Var = this.s;
        if (on3Var != null) {
            on3Var.setStopIsland(false);
        }
        gl.r(this.u0);
        gl.r(this.l0);
        fn3 fn3Var = this.v0;
        gl.r(fn3Var);
        fn3 fn3Var2 = this.w0;
        gl.r(fn3Var2);
        on3 on3Var2 = this.s;
        on3Var2.L0 = true;
        on3Var2.R = false;
        SystemClock.uptimeMillis();
        if (on3Var2.J0 == null) {
            Drawable mutate = on3Var2.getResources().getDrawable(2131231514).mutate();
            on3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        on3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        gl.e3(fn3Var, 30L);
        gl.e3(fn3Var2, 310L);
    }

    public final void n() {
        jl0 jl0Var;
        bl0 bl0Var;
        lm lmVar;
        d dVar = this.f;
        jpa jpaVar = dVar.a.b2;
        on3 on3Var = this.s;
        Context context = this.h;
        if (on3Var == null) {
            on3 on3Var2 = new on3(context, this);
            this.s = on3Var2;
            on3Var2.setBorderColorSource(new en3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        on3 on3Var3 = this.s;
        if (parent != jpaVar) {
            gl.C2(on3Var3);
            jpaVar.addView(this.s, que.e(-1, -1, 80));
        } else {
            on3Var3.bringToFront();
        }
        on3 on3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        ww1 ww1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        on3Var4.b = ww1Var;
        on3Var4.c = aVar;
        on3Var4.setBubbleProvider(new t05(this));
        bo3 bo3Var = this.w;
        if (bo3Var == null) {
            bo3Var = new bo3(context, this.n, this);
            this.w = bo3Var;
        }
        ViewParent parent2 = bo3Var.getParent();
        bo3 bo3Var2 = this.w;
        if (parent2 != jpaVar) {
            gl.C2(bo3Var2);
            jpaVar.addView(this.w, que.e(-1, -1, 80));
        } else {
            bo3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.X7;
        ga2 G0 = chatActivityEnterView2.G0();
        ga2 ga2Var = this.b0;
        if (G0 != ga2Var) {
            lm lmVar2 = null;
            if (ga2Var != null) {
                ga2Var.f = null;
            }
            this.b0 = G0;
            if (G0 != null) {
                lmVar = new lm(G0, 0L, 380L, new t43(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                lmVar = null;
            }
            this.Z = lmVar;
            if (G0 != null) {
                lmVar2 = new lm(G0, 1L, 300L, t43.g);
            }
            this.e = lmVar2;
        }
        ga2 ga2Var2 = this.b0;
        if (ga2Var2 != null) {
            ga2Var2.f = new en3(this, (byte) 1);
            ll0 ll0Var = dVar.a.K1;
            if (ll0Var != 0 && (jl0Var = ga2Var2.r) != null && (bl0Var = jl0Var.w) != null) {
                jl0 c = ll0Var.c(this.w, bl0Var, false);
                jl0 c2 = ll0Var.c(this.w, this.b0.r.w, false);
                bo3 bo3Var3 = this.w;
                jl0 c3 = ll0Var.c(bo3Var3, this.b0.r.w, false);
                bo3Var3.I = c;
                bo3Var3.J = c2;
                bo3Var3.K = c3;
                c.s(gl.M(18.0f));
                c2.s(gl.M(18.0f));
                c3.s(gl.M(18.0f));
                bo3 bo3Var4 = this.w;
                bo3Var4.setGearGlass(ll0Var.c(bo3Var4, this.b0.r.w, false));
                on3 on3Var5 = this.s;
                if (on3Var5 != null) {
                    on3Var5.setStopGlass(ll0Var.c(on3Var5, new Object(), false));
                }
            }
        }
        wx1 wx1Var = dVar.a.F0;
        if (this.F == null) {
            ro3 ro3Var = new ro3(wx1Var);
            this.F = ro3Var;
            ro3Var.h = new en3(this, (byte) 2);
            this.a = new co3(wx1Var);
            wx1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new nm3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        mo3 mo3Var = this.G;
        if (mo3Var != null) {
            mo3Var.c();
        }
        this.G = null;
        nm3 nm3Var = this.H;
        if (nm3Var != null) {
            nm3Var.b();
        }
        if (s()) {
            m();
        }
        bo3 bo3Var = this.w;
        if (bo3Var != null) {
            bo3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        co3 co3Var = this.a;
        if (co3Var != null) {
            co3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        on3 on3Var = this.s;
        if (on3Var != null && on3Var.getRightMode() == 3) {
            this.s.e();
        }
        ro3 ro3Var = this.F;
        if (ro3Var != null) {
            ro3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        jl0 jl0Var;
        ga2 ga2Var = this.b0;
        if (ga2Var == null || (jl0Var = ga2Var.r) == null) {
            return false;
        }
        Rect rect = jl0Var.S.m;
        if (rect.isEmpty()) {
            return false;
        }
        ga2 ga2Var2 = this.b0;
        int[] iArr = this.E;
        ga2Var2.getLocationInWindow(iArr);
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
        wx1 wx1Var = this.f.a.F0;
        if (this.b0 == null || wx1Var == null || wx1Var.getLayout() == null) {
            return false;
        }
        ga2 ga2Var = this.b0;
        int[] iArr = this.C0;
        ga2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.D0;
        wx1Var.getLocationInWindow(iArr2);
        fArr[0] = (wx1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - wx1Var.getScrollX();
        fArr[1] = (wx1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - wx1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        mo3 mo3Var = this.G;
        if (mo3Var != null) {
            mo3Var.c();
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
            gl.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            mo3 mo3Var = this.G;
            if (mo3Var != null) {
                mo3Var.m();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
