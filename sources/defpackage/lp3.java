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
public final class lp3 implements lq3 {
    public static final t63 J0 = new t63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public rq3 F;
    public cv1 F0;
    public mq3 G;
    public float G0;
    public jo3 H;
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
    public gn Z;
    public bq3 a;
    public long b;
    public yb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public gn e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final iwb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public op3 s;
    public long s0;
    public aq3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final pp3 x = new pp3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public io3 K = jo3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final mc3 f0 = new mc3((byte) 21);
    public final d7 h0 = new d7(this, (byte) 17);
    public final fp3 l0 = new fp3(this, (byte) 6);
    public final fp3 n0 = new fp3(this, (byte) 7);
    public final p1 t0 = new p1(this, (byte) 23);
    public final fp3 u0 = new fp3(this, (byte) 8);
    public final fp3 v0 = new fp3(this, (byte) 9);
    public final fp3 w0 = new fp3(this, (byte) 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final js I0 = new js(this, (byte) 2);

    public lp3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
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
                Y.I(2131624214, kh6.M0(2131754986, null), bm.V2(kh6.M0(2131754987, null))).j();
                return;
            }
        }
        mf4.b("Dictation: style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        vo3 V = DictationAsr.V(language);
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
        String K02 = kh6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = kh6.D0().y;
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
            Arrays.sort(numArr, new mo3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = nq1.p(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = k10.k(sb, format, " of speech");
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
        Locale locale = kh6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String G0 = dcc.G0(language);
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
        mq3 mq3Var;
        DictationAsr.m0(str);
        DictationAsr.u(DictationAsr.V(str), str);
        this.w.setLanguage(L(str));
        if (this.r == 1 && (mq3Var = this.G) != null) {
            mq3Var.l(str);
        }
    }

    public final void E() {
        mf4.b("Dictation: send from listening (" + z() + " chars)");
        mq3 mq3Var = this.G;
        if (mq3Var != null) {
            mq3Var.c();
        }
        this.G = null;
        bm.r(this.t0);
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
        ez1 ez1Var = this.f.a.F0;
        if (ez1Var != null && z && ez1Var != null) {
            ez1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        yb2 yb2Var = this.b0;
        if (yb2Var != null) {
            yb2Var.invalidate();
        }
    }

    public final void H() {
        hs1 hs1Var;
        cv1 cv1Var;
        kw1 kw1Var = this.f.a.E3;
        if (kw1Var != null) {
            hs1Var = kw1Var.A0;
        } else {
            hs1Var = null;
        }
        if (hs1Var == null || (cv1Var = this.F0) == null) {
            return;
        }
        if (cv1Var != hs1Var) {
            js jsVar = this.I0;
            if (cv1Var != null) {
                cv1Var.t0(jsVar);
            }
            this.F0 = hs1Var;
            hs1Var.i(jsVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new dp3(this, (byte) 2));
        this.H0.addListener(new ni2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(t63.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        op3 op3Var = this.s;
        if (op3Var != null && (op3Var.a1 != f || op3Var.Z0 != f2)) {
            op3Var.a1 = f;
            op3Var.Z0 = f2;
            op3Var.invalidate();
        }
        aq3 aq3Var = this.w;
        if (aq3Var != null) {
            if (aq3Var.m0 != f || aq3Var.l0 != f2) {
                aq3Var.m0 = f;
                aq3Var.l0 = f2;
                aq3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        ez1 ez1Var = this.f.a.F0;
        if (ez1Var != null) {
            ez1Var.o1 = s();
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
        jo3 jo3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (jo3Var = this.H) != null) {
                jo3Var.b();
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
                rq3 rq3Var = this.F;
                if (rq3Var != null) {
                    rq3Var.f(false);
                }
            }
            this.J = null;
            this.K = jo3.c;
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
            bm.r(this.l0);
            fp3 fp3Var = this.n0;
            DictationAsr.e0(fp3Var);
            DictationAsr.j(fp3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, t63.h);
            }
            bm.r(this.u0);
            op3 op3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            op3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            op3Var.R = z2;
            if (z2) {
                op3Var.S = fArr[0] - op3Var.getLeft();
                op3Var.T = fArr[1] - op3Var.getTop();
                op3Var.U.setColor(i);
            }
            op3 op3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = op3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            op3Var2.A0 = z3;
            if (z3) {
                op3Var2.getLocationInWindow(iArr);
                op3Var2.B0 = fArr2[0] - iArr[0];
                op3Var2.C0 = fArr2[1] - iArr[1];
                op3Var2.D0 = fArr2[2];
                op3Var2.E0 = i2;
                op3Var2.F0 = 0L;
                Drawable drawable = op3Var2.J0;
                if (drawable == null) {
                    drawable = op3Var2.getResources().getDrawable(2131231514).mutate();
                    op3Var2.J0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.j0 == null) {
                str = "null";
            } else {
                str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
            }
            mf4.b("Dictation: commit morph from circle ".concat(str));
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
            aq3 aq3Var = this.w;
            if (q0 != null) {
                str2 = L(q0);
            } else {
                str2 = null;
            }
            aq3Var.setLanguage(str2);
            aq3 aq3Var2 = this.w;
            if (DictationAsr.L()) {
                strArr = K0;
            }
            aq3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                bm.g3(this.t0, 300L);
            }
            if (xi7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            mq3 mq3Var = new mq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            this.G = mq3Var;
            mq3Var.A = true;
            mf4.b("Dictation: start simulated=" + z4);
            mq3 mq3Var2 = this.G;
            mq3Var2.i();
            gg3 gg3Var = new gg3(this, mq3Var2, (byte) 18);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            bm.g3(gg3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(jo3.c);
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
            ArrayList arrayList = qp3.g;
            mc3 mc3Var = this.f0;
            if (!arrayList.contains(mc3Var)) {
                arrayList.add(mc3Var);
            }
        }
        try {
            hva hvaVar = this.f.a.b2;
            if (hvaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = hvaVar.getBackgroundImage()) != null) {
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
        int i8 = nwb.d6;
        iwb iwbVar = this.n;
        int w0 = nwb.w0(i8, iwbVar);
        boolean c = pp3.c(w0);
        pp3 pp3Var = this.x;
        if (pp3Var.h != c) {
            pp3Var.h = c;
        }
        int i9 = nwb.Pe;
        pp3.h(nwb.w0(i9, iwbVar));
        pp3Var.g(this.e0, nwb.w0(i9, iwbVar));
        int[] iArr = pp3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (g45.e != i10 || g45.f != i11) {
            g45.e = i10;
            g45.f = i11;
            Arrays.fill(g45.g[0], (Object) null);
        }
        if (this.s != null) {
            int w02 = nwb.w0(i9, iwbVar) | (-16777216);
            op3 op3Var = this.s;
            int f = vo2.f(0.1f, w02, iArr[6]);
            int i12 = iArr[4];
            op3Var.e1 = w02;
            op3Var.f1 = f;
            op3Var.g1 = i12;
            if (!op3Var.p0) {
                op3Var.q0 = w02;
                op3Var.r0 = f;
                op3Var.s0 = null;
                op3Var.invalidate();
            }
            this.s.setDayIconBase(nwb.w0(nwb.Ll, iwbVar));
        }
        this.x0 = null;
        yb2 yb2Var = this.b0;
        if (yb2Var != null) {
            yb2Var.invalidate();
        }
        op3 op3Var2 = this.s;
        if (op3Var2 != null) {
            int i13 = nwb.Ll;
            int w03 = nwb.w0(i13, iwbVar);
            int w04 = nwb.w0(i9, iwbVar);
            op3Var2.d.setColor(w03);
            op3Var2.e.setColor(w04);
            op3Var2.f.setColor(w04);
            op3Var2.invalidate();
            op3 op3Var3 = this.s;
            int w05 = nwb.w0(i13, iwbVar);
            Paint paint = op3Var3.d0;
            Paint paint2 = op3Var3.c0;
            op3Var3.p0 = c;
            if (c) {
                i = pp3.e(-13665281);
            } else {
                i = op3Var3.e1;
            }
            op3Var3.q0 = i;
            if (c) {
                i2 = pp3.e(-7447553);
            } else {
                i2 = op3Var3.f1;
            }
            op3Var3.r0 = i2;
            op3Var3.s0 = null;
            Paint paint3 = op3Var3.b0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(bm.O(0.66f));
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = bm.O(1.0f);
            float O2 = bm.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            op3Var3.e0.setColor(w05);
            op3Var3.invalidate();
            this.s.setSendIconColor(nwb.w0(nwb.Tf, iwbVar));
        }
        rq3 rq3Var = this.F;
        if (rq3Var != null) {
            rq3Var.c(x(nwb.w0(i9, iwbVar), w0, c), nwb.w0(nwb.Le, iwbVar), c);
        }
        aq3 aq3Var = this.w;
        if (aq3Var != null) {
            aq3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.T(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(kh6.a0(null, null, 2131744918, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(kh6.M0(2131744903, null));
                return;
            }
            String M0 = kh6.M0(2131744917, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.V1("", true);
            ez1 ez1Var = chatActivityEnterView.F0;
            if (ez1Var != null) {
                ez1Var.r(TextUtils.concat(M0, concat));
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
        rq3 rq3Var = this.F;
        Editable editableText = rq3Var.a.getEditableText();
        if (editableText != null) {
            rq3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        ez1 ez1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && ez1Var != null) {
            inputMethodManager.restartInput(ez1Var);
        }
        this.G = null;
        if (str2 != null) {
            mf4.b("Dictation: stopped with error: ".concat(str2));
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
        bm.g3(this.u0, 460L);
        this.w.setStopMode(false);
        this.w.e(kh6.M0(2131744915, null), false);
        ez1 ez1Var2 = dVar.a.F0;
        ez1Var2.setSelection(ez1Var2.length());
        if (!this.p0) {
            ez1Var2.requestFocus();
            bm.g3(new ed3(ez1Var2, (byte) 19), 120L);
        }
        bm.g3(new fp3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, t63 t63Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new dp3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(t63Var);
        this.d0.start();
    }

    public final void c(io3 io3Var) {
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
            aq3 aq3Var = this.w;
            if (io3Var.d) {
                a0 = kh6.M0(2131744914, null);
            } else {
                a0 = kh6.a0(null, null, 2131744927, io3Var.a());
            }
            aq3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            op3 op3Var = this.s;
            if (op3Var != null) {
                op3Var.R0 = SystemClock.uptimeMillis();
                op3Var.setVisibility(0);
                op3Var.y = true;
                op3Var.E = false;
                op3Var.R = false;
                op3Var.A0 = false;
                op3Var.L0 = false;
                op3Var.l0 = false;
                op3Var.l1 = false;
                op3Var.F.e(true, 1.0f);
                op3Var.G.e(true, 0.0f);
                op3Var.H.e(true, 0.0f);
                op3Var.I.e(true, 0.0f);
                op3Var.J.e(true, 1.0f);
                op3Var.O0.e(true, 0.0f);
                op3Var.b1 = 0L;
                op3Var.N0.e(true, 1.0f);
                op3Var.L = 3;
                op3Var.invalidate();
            }
            yb2 yb2Var = this.b0;
            if (yb2Var != null) {
                yb2Var.invalidate();
            }
            io3 io3Var2 = this.K;
            this.K = io3Var;
            this.H.a(io3Var, str, new ug(this, io3Var2, z, io3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        aq3 aq3Var = this.w;
        if (aq3Var != null) {
            aq3Var.setDetected(h(strArr, fArr, i));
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
        op3 op3Var = this.s;
        if (op3Var != null) {
            op3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override
    public final void g(String str) {
        i(-1, str);
    }

    @Override
    public final void i(int i, String str) {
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
    public final void j(String str) {
        String L;
        aq3 aq3Var = this.w;
        if (aq3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            aq3Var.setLanguage(L);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new dp3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(t63.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        op3 op3Var = this.s;
        if (op3Var == null) {
            return;
        }
        if (op3Var.L == 3) {
            op3Var.b1 = SystemClock.uptimeMillis() + j;
            op3Var.c1 = Math.max(1L, j2);
            op3Var.invalidate();
        }
        bm.g3(new fp3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        bm.r(this.t0);
        op3 op3Var = this.s;
        if (op3Var != null) {
            op3Var.setStopIsland(false);
        }
        bm.r(this.u0);
        bm.r(this.l0);
        fp3 fp3Var = this.v0;
        bm.r(fp3Var);
        fp3 fp3Var2 = this.w0;
        bm.r(fp3Var2);
        op3 op3Var2 = this.s;
        op3Var2.L0 = true;
        op3Var2.R = false;
        SystemClock.uptimeMillis();
        if (op3Var2.J0 == null) {
            Drawable mutate = op3Var2.getResources().getDrawable(2131231514).mutate();
            op3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        op3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        bm.g3(fp3Var, 30L);
        bm.g3(fp3Var2, 310L);
    }

    public final void n() {
        qm0 qm0Var;
        im0 im0Var;
        gn gnVar;
        d dVar = this.f;
        hva hvaVar = dVar.a.b2;
        op3 op3Var = this.s;
        Context context = this.h;
        if (op3Var == null) {
            op3 op3Var2 = new op3(context, this);
            this.s = op3Var2;
            op3Var2.setBorderColorSource(new ep3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        op3 op3Var3 = this.s;
        if (parent != hvaVar) {
            bm.E2(op3Var3);
            hvaVar.addView(this.s, k1f.e(-1, -1, 80));
        } else {
            op3Var3.bringToFront();
        }
        op3 op3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        fy1 fy1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        op3Var4.b = fy1Var;
        op3Var4.c = aVar;
        op3Var4.setBubbleProvider(new oo6(this));
        aq3 aq3Var = this.w;
        if (aq3Var == null) {
            aq3Var = new aq3(context, this.n, this);
            this.w = aq3Var;
        }
        ViewParent parent2 = aq3Var.getParent();
        aq3 aq3Var2 = this.w;
        if (parent2 != hvaVar) {
            bm.E2(aq3Var2);
            hvaVar.addView(this.w, k1f.e(-1, -1, 80));
        } else {
            aq3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.W7;
        yb2 F0 = chatActivityEnterView2.F0();
        yb2 yb2Var = this.b0;
        if (F0 != yb2Var) {
            gn gnVar2 = null;
            if (yb2Var != null) {
                yb2Var.f = null;
            }
            this.b0 = F0;
            if (F0 != null) {
                gnVar = new gn(F0, 0L, 380L, new t63(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                gnVar = null;
            }
            this.Z = gnVar;
            if (F0 != null) {
                gnVar2 = new gn(F0, 1L, 300L, t63.g);
            }
            this.e = gnVar2;
        }
        yb2 yb2Var2 = this.b0;
        if (yb2Var2 != null) {
            yb2Var2.f = new ep3(this, (byte) 1);
            sm0 sm0Var = dVar.a.K1;
            if (sm0Var != 0 && (qm0Var = yb2Var2.r) != null && (im0Var = qm0Var.w) != null) {
                qm0 c = sm0Var.c(this.w, im0Var, false);
                qm0 c2 = sm0Var.c(this.w, this.b0.r.w, false);
                aq3 aq3Var3 = this.w;
                qm0 c3 = sm0Var.c(aq3Var3, this.b0.r.w, false);
                aq3Var3.I = c;
                aq3Var3.J = c2;
                aq3Var3.K = c3;
                c.s(bm.M(18.0f));
                c2.s(bm.M(18.0f));
                c3.s(bm.M(18.0f));
                aq3 aq3Var4 = this.w;
                aq3Var4.setGearGlass(sm0Var.c(aq3Var4, this.b0.r.w, false));
                op3 op3Var5 = this.s;
                if (op3Var5 != null) {
                    op3Var5.setStopGlass(sm0Var.c(op3Var5, new Object(), false));
                }
            }
        }
        ez1 ez1Var = dVar.a.F0;
        if (this.F == null) {
            rq3 rq3Var = new rq3(ez1Var);
            this.F = rq3Var;
            rq3Var.h = new ep3(this, (byte) 2);
            this.a = new bq3(ez1Var);
            ez1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new jo3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        mq3 mq3Var = this.G;
        if (mq3Var != null) {
            mq3Var.c();
        }
        this.G = null;
        jo3 jo3Var = this.H;
        if (jo3Var != null) {
            jo3Var.b();
        }
        if (s()) {
            m();
        }
        aq3 aq3Var = this.w;
        if (aq3Var != null) {
            aq3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        bq3 bq3Var = this.a;
        if (bq3Var != null) {
            bq3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        op3 op3Var = this.s;
        if (op3Var != null && op3Var.getRightMode() == 3) {
            this.s.e();
        }
        rq3 rq3Var = this.F;
        if (rq3Var != null) {
            rq3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        qm0 qm0Var;
        yb2 yb2Var = this.b0;
        if (yb2Var == null || (qm0Var = yb2Var.r) == null) {
            return false;
        }
        Rect rect = qm0Var.T.m;
        if (rect.isEmpty()) {
            return false;
        }
        yb2 yb2Var2 = this.b0;
        int[] iArr = this.E;
        yb2Var2.getLocationInWindow(iArr);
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
        ez1 ez1Var = this.f.a.F0;
        if (this.b0 == null || ez1Var == null || ez1Var.getLayout() == null) {
            return false;
        }
        yb2 yb2Var = this.b0;
        int[] iArr = this.C0;
        yb2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.D0;
        ez1Var.getLocationInWindow(iArr2);
        fArr[0] = (ez1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - ez1Var.getScrollX();
        fArr[1] = (ez1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - ez1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        mq3 mq3Var = this.G;
        if (mq3Var != null) {
            mq3Var.c();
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
            bm.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            mq3 mq3Var = this.G;
            if (mq3Var != null) {
                mq3Var.o();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
