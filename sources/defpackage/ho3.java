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
public final class ho3 implements hp3 {
    public static final q53 J0 = new q53(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public np3 F;
    public gu1 F0;
    public ip3 G;
    public float G0;
    public hn3 H;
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
    public yo3 a;
    public long b;
    public bb2 b0;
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
    public final vsb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public ko3 s;
    public long s0;
    public xo3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final mo3 x = new mo3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public gn3 K = hn3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final jb3 f0 = new jb3((byte) 21);
    public final b7 h0 = new b7(this, (byte) 17);
    public final ao3 l0 = new ao3(this, (byte) 6);
    public final ao3 n0 = new ao3(this, (byte) 7);
    public final p1 t0 = new p1(this, (byte) 23);
    public final ao3 u0 = new ao3(this, (byte) 8);
    public final ao3 v0 = new ao3(this, (byte) 9);
    public final ao3 w0 = new ao3(this, (byte) 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final jr I0 = new jr(this, (byte) 2);

    public ho3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        p31 Y = p31.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624213, ue6.M0(2131754986, null), gl.T2(ue6.M0(2131754987, null))).j();
                return;
            }
        }
        Log.d("Dictation", "style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        sn3 N = DictationAsr.N(language);
        if (N != null && N.d(language).length >= 2) {
            return R(DictationAsr.j0(N, language));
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
            sb.append(i(str3));
        }
        String K02 = ue6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = ue6.D0().y;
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
            sb3.append(i(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String i(String str) {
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
            Arrays.sort(numArr, new in3(fArr, (byte) 1));
            int min = Math.min(5, length);
            String[] strArr2 = new String[min + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = pp1.n(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = m00.k(sb, format, " of speech");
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
        Locale locale = ue6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String F0 = r8c.F0(language);
        if (F0 != null) {
            return F0;
        }
        return language;
    }

    public static int x(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && yn2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = yn2.f(i7 * 0.04f, i4, i3);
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
        ip3 ip3Var;
        DictationAsr.c0(str);
        DictationAsr.t(DictationAsr.N(str));
        this.w.setLanguage(L(str));
        if (this.r == 1 && (ip3Var = this.G) != null) {
            ip3Var.j(str);
        }
    }

    public final void E() {
        Log.d("Dictation", "send from listening (" + z() + " chars)");
        ip3 ip3Var = this.G;
        if (ip3Var != null) {
            ip3Var.c();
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
        iy1 iy1Var = this.f.a.F0;
        if (iy1Var != null && z && iy1Var != null) {
            iy1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        bb2 bb2Var = this.b0;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
    }

    public final void H() {
        jr1 jr1Var;
        gu1 gu1Var;
        ov1 ov1Var = this.f.a.E3;
        if (ov1Var != null) {
            jr1Var = ov1Var.A0;
        } else {
            jr1Var = null;
        }
        if (jr1Var == null || (gu1Var = this.F0) == null) {
            return;
        }
        if (gu1Var != jr1Var) {
            jr jrVar = this.I0;
            if (gu1Var != null) {
                gu1Var.t0(jrVar);
            }
            this.F0 = jr1Var;
            jr1Var.i(jrVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 2));
        this.H0.addListener(new rh2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(q53.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        ko3 ko3Var = this.s;
        if (ko3Var != null && (ko3Var.a1 != f || ko3Var.Z0 != f2)) {
            ko3Var.a1 = f;
            ko3Var.Z0 = f2;
            ko3Var.invalidate();
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            if (xo3Var.m0 != f || xo3Var.l0 != f2) {
                xo3Var.m0 = f;
                xo3Var.l0 = f2;
                xo3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        iy1 iy1Var = this.f.a.F0;
        if (iy1Var != null) {
            iy1Var.o1 = s();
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
        hn3 hn3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.p0 = z;
            if (b == 4 && (hn3Var = this.H) != null) {
                hn3Var.b();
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
                np3 np3Var = this.F;
                if (np3Var != null) {
                    np3Var.f(false);
                }
            }
            this.J = null;
            this.K = hn3.c;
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
            ao3 ao3Var = this.n0;
            DictationAsr.W(ao3Var);
            DictationAsr.i(ao3Var);
            Q(true);
            if (!z) {
                b(1.0f, 220L, q53.h);
            }
            gl.r(this.u0);
            ko3 ko3Var = this.s;
            float[] fArr = this.i0;
            int i = this.o0;
            ko3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ko3Var.R = z2;
            if (z2) {
                ko3Var.S = fArr[0] - ko3Var.getLeft();
                ko3Var.T = fArr[1] - ko3Var.getTop();
                ko3Var.U.setColor(i);
            }
            ko3 ko3Var2 = this.s;
            float[] fArr2 = this.j0;
            int i2 = this.k0;
            int[] iArr = ko3Var2.o0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ko3Var2.A0 = z3;
            if (z3) {
                ko3Var2.getLocationInWindow(iArr);
                ko3Var2.B0 = fArr2[0] - iArr[0];
                ko3Var2.C0 = fArr2[1] - iArr[1];
                ko3Var2.D0 = fArr2[2];
                ko3Var2.E0 = i2;
                ko3Var2.F0 = 0L;
                Drawable drawable = ko3Var2.J0;
                if (drawable == null) {
                    drawable = ko3Var2.getResources().getDrawable(2131231514).mutate();
                    ko3Var2.J0 = drawable;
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
            String f0 = DictationAsr.f0();
            xo3 xo3Var = this.w;
            if (f0 != null) {
                str2 = L(f0);
            } else {
                str2 = null;
            }
            xo3Var.setLanguage(str2);
            xo3 xo3Var2 = this.w;
            if (DictationAsr.E()) {
                strArr = K0;
            }
            xo3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.s0 = uptimeMillis;
            this.r0 = uptimeMillis;
            this.V = uptimeMillis;
            this.q0 = 0L;
            if (!z) {
                gl.e3(this.t0, 300L);
            }
            if (fg7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = dVar.a;
            this.G = new ip3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
            Log.d("Dictation", "start simulated=" + z4);
            ip3 ip3Var = this.G;
            ip3Var.h();
            bi3 bi3Var = new bi3(this, ip3Var, (byte) 17);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            gl.e3(bi3Var, j);
        }
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(hn3.c);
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
            ArrayList arrayList = no3.g;
            jb3 jb3Var = this.f0;
            if (!arrayList.contains(jb3Var)) {
                arrayList.add(jb3Var);
            }
        }
        try {
            sra sraVar = this.f.a.b2;
            if (sraVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = sraVar.getBackgroundImage()) != null) {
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
        int i8 = zsb.d6;
        vsb vsbVar = this.n;
        int v0 = zsb.v0(i8, vsbVar);
        boolean c = mo3.c(v0);
        mo3 mo3Var = this.x;
        if (mo3Var.h != c) {
            mo3Var.h = c;
        }
        int i9 = zsb.Pe;
        mo3.h(zsb.v0(i9, vsbVar));
        mo3Var.g(this.e0, zsb.v0(i9, vsbVar));
        int[] iArr = mo3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (r15.e != i10 || r15.f != i11) {
            r15.e = i10;
            r15.f = i11;
            Arrays.fill(r15.g[0], (Object) null);
        }
        if (this.s != null) {
            int v02 = zsb.v0(i9, vsbVar) | (-16777216);
            ko3 ko3Var = this.s;
            int f = yn2.f(0.1f, v02, iArr[6]);
            int i12 = iArr[4];
            ko3Var.e1 = v02;
            ko3Var.f1 = f;
            ko3Var.g1 = i12;
            if (!ko3Var.p0) {
                ko3Var.q0 = v02;
                ko3Var.r0 = f;
                ko3Var.s0 = null;
                ko3Var.invalidate();
            }
            this.s.setDayIconBase(zsb.v0(zsb.Nl, vsbVar));
        }
        this.x0 = null;
        bb2 bb2Var = this.b0;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
        ko3 ko3Var2 = this.s;
        if (ko3Var2 != null) {
            int i13 = zsb.Nl;
            int v03 = zsb.v0(i13, vsbVar);
            int v04 = zsb.v0(i9, vsbVar);
            ko3Var2.d.setColor(v03);
            ko3Var2.e.setColor(v04);
            ko3Var2.f.setColor(v04);
            ko3Var2.invalidate();
            ko3 ko3Var3 = this.s;
            int v05 = zsb.v0(i13, vsbVar);
            Paint paint = ko3Var3.d0;
            Paint paint2 = ko3Var3.c0;
            ko3Var3.p0 = c;
            if (c) {
                i = mo3.e(-13665281);
            } else {
                i = ko3Var3.e1;
            }
            ko3Var3.q0 = i;
            if (c) {
                i2 = mo3.e(-7447553);
            } else {
                i2 = ko3Var3.f1;
            }
            ko3Var3.r0 = i2;
            ko3Var3.s0 = null;
            Paint paint3 = ko3Var3.b0;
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
            ko3Var3.e0.setColor(v05);
            ko3Var3.invalidate();
            this.s.setSendIconColor(zsb.v0(zsb.Tf, vsbVar));
        }
        np3 np3Var = this.F;
        if (np3Var != null) {
            np3Var.c(x(zsb.v0(i9, vsbVar), v0, c), zsb.v0(zsb.Le, vsbVar), c);
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.L(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(ue6.a0(null, null, 2131744974, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(ue6.M0(2131744959, null));
                return;
            }
            String M0 = ue6.M0(2131744973, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.W1("", true);
            iy1 iy1Var = chatActivityEnterView.F0;
            if (iy1Var != null) {
                CharSequence concat2 = TextUtils.concat(M0, concat);
                px pxVar = iy1Var.n1;
                if (pxVar == null) {
                    if (!TextUtils.isEmpty(concat2)) {
                        pxVar = new px(iy1Var);
                        iy1Var.n1 = pxVar;
                    } else {
                        return;
                    }
                }
                pxVar.i(concat2, true);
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
        np3 np3Var = this.F;
        Editable editableText = np3Var.a.getEditableText();
        if (editableText != null) {
            np3Var.d(editableText, editableText.length());
        }
        d dVar = this.f;
        iy1 iy1Var = dVar.a.F0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && iy1Var != null) {
            inputMethodManager.restartInput(iy1Var);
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
        this.w.e(ue6.M0(2131744971, null), false);
        iy1 iy1Var2 = dVar.a.F0;
        iy1Var2.setSelection(iy1Var2.length());
        if (!this.p0) {
            iy1Var2.requestFocus();
            gl.e3(new ie3(iy1Var2, (byte) 18), 120L);
        }
        gl.e3(new ao3(this, (byte) 0), 90L);
    }

    public final void b(float f, long j, q53 q53Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(q53Var);
        this.d0.start();
    }

    public final void c(gn3 gn3Var) {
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
            xo3 xo3Var = this.w;
            if (gn3Var.d) {
                a0 = ue6.M0(2131744970, null);
            } else {
                a0 = ue6.a0(null, null, 2131744983, gn3Var.a());
            }
            xo3Var.e(a0, true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            ko3 ko3Var = this.s;
            if (ko3Var != null) {
                ko3Var.R0 = SystemClock.uptimeMillis();
                ko3Var.setVisibility(0);
                ko3Var.y = true;
                ko3Var.E = false;
                ko3Var.R = false;
                ko3Var.A0 = false;
                ko3Var.L0 = false;
                ko3Var.l0 = false;
                ko3Var.l1 = false;
                ko3Var.F.e(true, 1.0f);
                ko3Var.G.e(true, 0.0f);
                ko3Var.H.e(true, 0.0f);
                ko3Var.I.e(true, 0.0f);
                ko3Var.J.e(true, 1.0f);
                ko3Var.O0.e(true, 0.0f);
                ko3Var.b1 = 0L;
                ko3Var.N0.e(true, 1.0f);
                ko3Var.L = 3;
                ko3Var.invalidate();
            }
            bb2 bb2Var = this.b0;
            if (bb2Var != null) {
                bb2Var.invalidate();
            }
            gn3 gn3Var2 = this.K;
            this.K = gn3Var;
            this.H.a(gn3Var, str, new zf(this, gn3Var2, z, gn3Var, (byte) 4));
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.setDetected(j(strArr, fArr, i));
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
        ko3 ko3Var = this.s;
        if (ko3Var != null) {
            ko3Var.setLevel(f);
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
    public final void h(String str) {
        String L;
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            xo3Var.setLanguage(L);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(q53.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        ko3 ko3Var = this.s;
        if (ko3Var == null) {
            return;
        }
        if (ko3Var.L == 3) {
            ko3Var.b1 = SystemClock.uptimeMillis() + j;
            ko3Var.c1 = Math.max(1L, j2);
            ko3Var.invalidate();
        }
        gl.e3(new ao3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        gl.r(this.t0);
        ko3 ko3Var = this.s;
        if (ko3Var != null) {
            ko3Var.setStopIsland(false);
        }
        gl.r(this.u0);
        gl.r(this.l0);
        ao3 ao3Var = this.v0;
        gl.r(ao3Var);
        ao3 ao3Var2 = this.w0;
        gl.r(ao3Var2);
        ko3 ko3Var2 = this.s;
        ko3Var2.L0 = true;
        ko3Var2.R = false;
        SystemClock.uptimeMillis();
        if (ko3Var2.J0 == null) {
            Drawable mutate = ko3Var2.getResources().getDrawable(2131231514).mutate();
            ko3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        ko3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        gl.e3(ao3Var, 30L);
        gl.e3(ao3Var2, 310L);
    }

    public final void n() {
        ul0 ul0Var;
        ml0 ml0Var;
        lm lmVar;
        d dVar = this.f;
        sra sraVar = dVar.a.b2;
        ko3 ko3Var = this.s;
        Context context = this.h;
        if (ko3Var == null) {
            ko3 ko3Var2 = new ko3(context, this);
            this.s = ko3Var2;
            ko3Var2.setBorderColorSource(new zn3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        ko3 ko3Var3 = this.s;
        if (parent != sraVar) {
            gl.C2(ko3Var3);
            sraVar.addView(this.s, rxe.e(-1, -1, 80));
        } else {
            ko3Var3.bringToFront();
        }
        ko3 ko3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        ix1 ix1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        ko3Var4.b = ix1Var;
        ko3Var4.c = aVar;
        ko3Var4.setBubbleProvider(new eo3(this, (byte) 0));
        xo3 xo3Var = this.w;
        if (xo3Var == null) {
            xo3Var = new xo3(context, this.n, this);
            this.w = xo3Var;
        }
        ViewParent parent2 = xo3Var.getParent();
        xo3 xo3Var2 = this.w;
        if (parent2 != sraVar) {
            gl.C2(xo3Var2);
            sraVar.addView(this.w, rxe.e(-1, -1, 80));
        } else {
            xo3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.X7;
        bb2 G0 = chatActivityEnterView2.G0();
        bb2 bb2Var = this.b0;
        if (G0 != bb2Var) {
            lm lmVar2 = null;
            if (bb2Var != null) {
                bb2Var.f = null;
            }
            this.b0 = G0;
            if (G0 != null) {
                lmVar = new lm(G0, 0L, 380L, new q53(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                lmVar = null;
            }
            this.Z = lmVar;
            if (G0 != null) {
                lmVar2 = new lm(G0, 1L, 300L, q53.g);
            }
            this.e = lmVar2;
        }
        bb2 bb2Var2 = this.b0;
        if (bb2Var2 != null) {
            bb2Var2.f = new zn3(this, (byte) 1);
            wl0 wl0Var = dVar.a.K1;
            if (wl0Var != 0 && (ul0Var = bb2Var2.r) != null && (ml0Var = ul0Var.w) != null) {
                ul0 c = wl0Var.c(this.w, ml0Var, false);
                ul0 c2 = wl0Var.c(this.w, this.b0.r.w, false);
                xo3 xo3Var3 = this.w;
                ul0 c3 = wl0Var.c(xo3Var3, this.b0.r.w, false);
                xo3Var3.I = c;
                xo3Var3.J = c2;
                xo3Var3.K = c3;
                c.s(gl.M(18.0f));
                c2.s(gl.M(18.0f));
                c3.s(gl.M(18.0f));
                xo3 xo3Var4 = this.w;
                xo3Var4.setGearGlass(wl0Var.c(xo3Var4, this.b0.r.w, false));
                ko3 ko3Var5 = this.s;
                if (ko3Var5 != null) {
                    ko3Var5.setStopGlass(wl0Var.c(ko3Var5, new Object(), false));
                }
            }
        }
        iy1 iy1Var = dVar.a.F0;
        if (this.F == null) {
            np3 np3Var = new np3(iy1Var);
            this.F = np3Var;
            np3Var.h = new zn3(this, (byte) 2);
            this.a = new yo3(iy1Var);
            iy1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new hn3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        ip3 ip3Var = this.G;
        if (ip3Var != null) {
            ip3Var.c();
        }
        this.G = null;
        hn3 hn3Var = this.H;
        if (hn3Var != null) {
            hn3Var.b();
        }
        if (s()) {
            m();
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        yo3 yo3Var = this.a;
        if (yo3Var != null) {
            yo3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        ko3 ko3Var = this.s;
        if (ko3Var != null && ko3Var.getRightMode() == 3) {
            this.s.e();
        }
        np3 np3Var = this.F;
        if (np3Var != null) {
            np3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        ul0 ul0Var;
        bb2 bb2Var = this.b0;
        if (bb2Var == null || (ul0Var = bb2Var.r) == null) {
            return false;
        }
        Rect rect = ul0Var.S.m;
        if (rect.isEmpty()) {
            return false;
        }
        bb2 bb2Var2 = this.b0;
        int[] iArr = this.E;
        bb2Var2.getLocationInWindow(iArr);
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
        iy1 iy1Var = this.f.a.F0;
        if (this.b0 == null || iy1Var == null || iy1Var.getLayout() == null) {
            return false;
        }
        bb2 bb2Var = this.b0;
        int[] iArr = this.C0;
        bb2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.D0;
        iy1Var.getLocationInWindow(iArr2);
        fArr[0] = (iy1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - iy1Var.getScrollX();
        fArr[1] = (iy1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - iy1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        ip3 ip3Var = this.G;
        if (ip3Var != null) {
            ip3Var.c();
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
            ip3 ip3Var = this.G;
            if (ip3Var != null) {
                ip3Var.m();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
