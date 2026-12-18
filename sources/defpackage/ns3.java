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
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class ns3 implements pt3 {
    public static final i83 M0 = new i83(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public vt3 I;
    public rv1 I0;
    public qt3 J;
    public float J0;
    public kr3 K;
    public ValueAnimator K0;
    public int L;
    public String M;
    public String O;
    public boolean P;
    public int R;
    public boolean S;
    public float T;
    public float U;
    public long V;
    public float X;
    public long Y;
    public long Z;
    public et3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public hn c0;
    public boolean d;
    public hn e;
    public dd2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final f6c n;
    public int n0;
    public String p0;
    public int r0;
    public qs3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public dt3 w;
    public byte r = 0;
    public final rs3 x = new rs3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public jr3 N = kr3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final ie3 i0 = new ie3((byte) 26);
    public final d7 k0 = new d7(this, (byte) 16);
    public final hs3 o0 = new hs3(this, (byte) 7);
    public final hs3 q0 = new hs3(this, (byte) 8);
    public final o1 w0 = new o1(this, (byte) 23);
    public final hs3 x0 = new hs3(this, (byte) 9);
    public final hs3 y0 = new hs3(this, (byte) 10);
    public final hs3 z0 = new hs3(this, (byte) 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ls L0 = new ls(this, (byte) 3);

    static {
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU"};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 < 200) {
                N0.put(strArr[i], strArr[i2]);
                i += 2;
            } else {
                O0 = new String[]{"tinylid: no verdict yet"};
                return;
            }
        }
    }

    public ns3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
    }

    public static java.lang.String C(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns3.C(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void K(TLRPC.TL_error tL_error) {
        d51 Y = d51.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624227, on6.M0(2131754986, null), cm.V2(on6.M0(2131754987, null))).j();
                return;
            }
        }
        pj4.b("Dictation: style request failed (no error from the server)");
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        yr3 Z = DictationAsr.Z(language);
        if (Z != null && Z.d(language).length >= 2) {
            return R(DictationAsr.A0(Z, language));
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
            sb.append(c(str3));
        }
        String K0 = on6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = on6.D0().y;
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
            sb3.append(c(split[i]));
        }
        if (z) {
            return sb2.toString();
        }
        return sb3.toString();
    }

    public static String c(String str) {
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

    public static String[] d(String[] strArr, float[] fArr, int i) {
        String format;
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            int length = fArr.length;
            Integer[] numArr = new Integer[length];
            for (int i2 = 0; i2 < length; i2++) {
                numArr[i2] = Integer.valueOf(i2);
            }
            Arrays.sort(numArr, new nr3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = fr1.o(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = y40.k(sb, format, " of speech");
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
                i4 = i5;
            }
            return strArr2;
        }
        return O0;
    }

    public static String t(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = on6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String G0 = rmc.G0(language);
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
        for (int i7 = 1; i7 <= 20 && lq2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = lq2.f(i7 * 0.04f, i4, i3);
        }
        return i6;
    }

    public final String A(String str) {
        String str2;
        String str3 = "";
        if (str == null) {
            str = "";
        }
        this.Q = str;
        if (this.R <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.R;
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
        if (this.S) {
            str3 = " ";
        }
        return str3.concat(substring);
    }

    public final String B() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return "";
        }
        return text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        qt3 qt3Var;
        DictationAsr.r0(str);
        DictationAsr.v(DictationAsr.Z(str), str);
        this.w.setLanguage(L(str));
        if (this.r == 1 && (qt3Var = this.J) != null) {
            qt3Var.m(str);
        }
    }

    public final void E() {
        pj4.b("Dictation: send from listening (" + z() + " chars)");
        qt3 qt3Var = this.J;
        if (qt3Var != null) {
            qt3Var.c();
        }
        this.J = null;
        cm.r(this.w0);
        this.I.a();
        this.s.setStopIsland(false);
        e eVar = this.f;
        eVar.d(null);
        G(false);
        this.T = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.f0 = 0.0f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eVar.e(0.0f);
        this.s.e();
        eVar.b();
        eVar.a.G1();
    }

    public final void F(boolean z) {
        yz1 yz1Var = this.f.a.I0;
        if (yz1Var != null && z && yz1Var != null) {
            yz1Var.invalidate();
        }
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        dd2 dd2Var = this.e0;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
    }

    public final void H() {
        xs1 xs1Var;
        rv1 rv1Var;
        zw1 zw1Var = this.f.a.H3;
        if (zw1Var != null) {
            xs1Var = zw1Var.D0;
        } else {
            xs1Var = null;
        }
        if (xs1Var == null || (rv1Var = this.I0) == null) {
            return;
        }
        if (rv1Var != xs1Var) {
            ls lsVar = this.L0;
            if (rv1Var != null) {
                rv1Var.v0(lsVar);
            }
            this.I0 = xs1Var;
            xs1Var.i(lsVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new fs3(this, (byte) 2));
        this.K0.addListener(new bk2(this, (byte) 16));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(i83.h);
        this.K0.start();
    }

    public final void I(float f, float f2) {
        qs3 qs3Var = this.s;
        if (qs3Var != null && (qs3Var.d1 != f || qs3Var.c1 != f2)) {
            qs3Var.d1 = f;
            qs3Var.c1 = f2;
            qs3Var.invalidate();
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            if (dt3Var.p0 != f || dt3Var.o0 != f2) {
                dt3Var.p0 = f;
                dt3Var.o0 = f2;
                dt3Var.invalidate();
            }
        }
    }

    public final void J(int i) {
        this.r = i;
        yz1 yz1Var = this.f.a.I0;
        if (yz1Var != null) {
            yz1Var.r1 = s();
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
        kr3 kr3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.s0 = z;
            if (b == 4 && (kr3Var = this.K) != null) {
                kr3Var.b();
            }
            l();
            ValueAnimator valueAnimator = this.E0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            String[] strArr = null;
            this.E0 = null;
            e eVar = this.f;
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.D1 = 0.0f;
            chatActivityEnterView.y2();
            Editable text = eVar.a.I0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                H();
                vt3 vt3Var = this.I;
                if (vt3Var != null) {
                    vt3Var.f(false);
                }
            }
            this.M = null;
            this.N = kr3.c;
            if (text == null) {
                length = 0;
            } else {
                length = text.length();
            }
            if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                this.P = true;
                text.append(' ');
                this.P = false;
                length++;
            }
            this.L = length;
            this.Q = "";
            this.R = 0;
            this.S = false;
            J(1);
            eVar.b();
            this.Y = SystemClock.uptimeMillis();
            cm.r(this.o0);
            hs3 hs3Var = this.q0;
            DictationAsr.i0(hs3Var);
            DictationAsr.j(hs3Var);
            Q(true);
            if (!z) {
                a(1.0f, 220L, i83.h);
            }
            cm.r(this.x0);
            qs3 qs3Var = this.s;
            float[] fArr = this.l0;
            int i = this.r0;
            qs3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            qs3Var.U = z2;
            if (z2) {
                qs3Var.V = fArr[0] - qs3Var.getLeft();
                qs3Var.W = fArr[1] - qs3Var.getTop();
                qs3Var.a0.setColor(i);
            }
            qs3 qs3Var2 = this.s;
            float[] fArr2 = this.m0;
            int i2 = this.n0;
            int[] iArr = qs3Var2.r0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            qs3Var2.D0 = z3;
            if (z3) {
                qs3Var2.getLocationInWindow(iArr);
                qs3Var2.E0 = fArr2[0] - iArr[0];
                qs3Var2.F0 = fArr2[1] - iArr[1];
                qs3Var2.G0 = fArr2[2];
                qs3Var2.H0 = i2;
                qs3Var2.I0 = 0L;
                Drawable drawable = qs3Var2.M0;
                if (drawable == null) {
                    drawable = qs3Var2.getResources().getDrawable(2131231516).mutate();
                    qs3Var2.M0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.m0 == null) {
                str = "null";
            } else {
                str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
            }
            pj4.b("Dictation: commit morph from circle ".concat(str));
            this.m0 = null;
            this.l0 = null;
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
            String v0 = DictationAsr.v0();
            dt3 dt3Var = this.w;
            if (v0 != null) {
                str2 = L(v0);
            } else {
                str2 = null;
            }
            dt3Var.setLanguage(str2);
            dt3 dt3Var2 = this.w;
            if (DictationAsr.O()) {
                strArr = O0;
            }
            dt3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.v0 = uptimeMillis;
            this.u0 = uptimeMillis;
            this.Y = uptimeMillis;
            this.t0 = 0L;
            if (!z) {
                cm.g3(this.w0, 300L);
            }
            if (ep7.e1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = eVar.a;
            qt3 qt3Var = new qt3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
            this.J = qt3Var;
            qt3Var.A = true;
            pj4.b("Dictation: start simulated=" + z4);
            qt3 qt3Var2 = this.J;
            qt3Var2.i();
            gj3 gj3Var = new gj3(this, qt3Var2, (byte) 18);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            cm.g3(gj3Var, j);
        }
    }

    public final ArrayList N() {
        l();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kr3.c);
        arrayList.addAll(this.K.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.I0.getText();
        if (text != null && text.length() > 0 && text.length() == this.L && Character.isWhitespace(text.charAt(text.length() - 1))) {
            this.P = true;
            text.delete(text.length() - 1, text.length());
            this.P = false;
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
        if (!this.j0) {
            this.j0 = true;
            ArrayList arrayList = ss3.g;
            ie3 ie3Var = this.i0;
            if (!arrayList.contains(ie3Var)) {
                arrayList.add(ie3Var);
            }
        }
        try {
            l4b l4bVar = this.f.a.e2;
            if (l4bVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = l4bVar.getBackgroundImage()) != null) {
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
                this.h0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i8 = j6c.X5;
        f6c f6cVar = this.n;
        int u0 = j6c.u0(i8, f6cVar);
        boolean c = rs3.c(u0);
        rs3 rs3Var = this.x;
        if (rs3Var.h != c) {
            rs3Var.h = c;
        }
        int i9 = j6c.Je;
        rs3.h(j6c.u0(i9, f6cVar));
        rs3Var.g(this.h0, j6c.u0(i9, f6cVar));
        int[] iArr = rs3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (j95.e != i10 || j95.f != i11) {
            j95.e = i10;
            j95.f = i11;
            Arrays.fill(j95.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = j6c.u0(i9, f6cVar) | (-16777216);
            qs3 qs3Var = this.s;
            int f = lq2.f(0.1f, u02, iArr[6]);
            int i12 = iArr[4];
            qs3Var.h1 = u02;
            qs3Var.i1 = f;
            qs3Var.j1 = i12;
            if (!qs3Var.s0) {
                qs3Var.t0 = u02;
                qs3Var.u0 = f;
                qs3Var.v0 = null;
                qs3Var.invalidate();
            }
            this.s.setDayIconBase(j6c.u0(j6c.Fl, f6cVar));
        }
        this.A0 = null;
        dd2 dd2Var = this.e0;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
        qs3 qs3Var2 = this.s;
        if (qs3Var2 != null) {
            int i13 = j6c.Fl;
            int u03 = j6c.u0(i13, f6cVar);
            int u04 = j6c.u0(i9, f6cVar);
            qs3Var2.d.setColor(u03);
            qs3Var2.e.setColor(u04);
            qs3Var2.f.setColor(u04);
            qs3Var2.invalidate();
            qs3 qs3Var3 = this.s;
            int u05 = j6c.u0(i13, f6cVar);
            Paint paint = qs3Var3.g0;
            Paint paint2 = qs3Var3.f0;
            qs3Var3.s0 = c;
            if (c) {
                i = rs3.e(-13665281);
            } else {
                i = qs3Var3.h1;
            }
            qs3Var3.t0 = i;
            if (c) {
                i2 = rs3.e(-7447553);
            } else {
                i2 = qs3Var3.i1;
            }
            qs3Var3.u0 = i2;
            qs3Var3.v0 = null;
            Paint paint3 = qs3Var3.e0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            fr1.r(paint2, Paint.Style.STROKE, 0.66f);
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = cm.O(1.0f);
            float O2 = cm.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            qs3Var3.h0.setColor(u05);
            qs3Var3.invalidate();
            this.s.setSendIconColor(j6c.u0(j6c.Nf, f6cVar));
        }
        vt3 vt3Var = this.I;
        if (vt3Var != null) {
            vt3Var.c(x(j6c.u0(i9, f6cVar), u0, c), j6c.u0(j6c.Fe, f6cVar), c);
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.f();
        }
    }

    public final void Q(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.X(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(on6.a0(null, null, 2131744852, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(on6.M0(2131744837, null));
                return;
            }
            String M02 = on6.M0(2131744851, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.Y1("", true);
            yz1 yz1Var = chatActivityEnterView.I0;
            if (yz1Var != null) {
                yz1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, i83 i83Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new fs3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(i83Var);
        this.g0.start();
    }

    public final void b(jr3 jr3Var) {
        boolean z;
        String a0;
        if (this.r == 3) {
            if (this.L > this.f.a.I0.length()) {
                this.L = 0;
            }
            String str = this.M;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.M = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (!z) {
                    this.M = null;
                    return;
                }
                return;
            }
            J(4);
            this.b = 0L;
            this.Z = SystemClock.uptimeMillis();
            dt3 dt3Var = this.w;
            if (jr3Var.d) {
                a0 = on6.M0(2131744848, null);
            } else {
                a0 = on6.a0(null, null, 2131744861, jr3Var.a());
            }
            dt3Var.e(a0, true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            qs3 qs3Var = this.s;
            if (qs3Var != null) {
                qs3Var.U0 = SystemClock.uptimeMillis();
                qs3Var.setVisibility(0);
                qs3Var.y = true;
                qs3Var.H = false;
                qs3Var.U = false;
                qs3Var.D0 = false;
                qs3Var.O0 = false;
                qs3Var.o0 = false;
                qs3Var.o1 = false;
                qs3Var.I.e(true, 1.0f);
                qs3Var.J.e(true, 0.0f);
                qs3Var.K.e(true, 0.0f);
                qs3Var.L.e(true, 0.0f);
                qs3Var.M.e(true, 1.0f);
                qs3Var.R0.e(true, 0.0f);
                qs3Var.e1 = 0L;
                qs3Var.Q0.e(true, 1.0f);
                qs3Var.O = 3;
                qs3Var.invalidate();
            }
            dd2 dd2Var = this.e0;
            if (dd2Var != null) {
                dd2Var.invalidate();
            }
            jr3 jr3Var2 = this.N;
            this.N = jr3Var;
            this.K.a(jr3Var, str, new vg(this, jr3Var2, z, jr3Var, (byte) 4));
        }
    }

    @Override
    public final void e(String str, String str2) {
        if (!s()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String A = A(str);
            if (this.R <= 0 || !A.isEmpty()) {
                this.P = true;
                this.I.e(this.L, -1, A);
                this.P = false;
            }
        }
        vt3 vt3Var = this.I;
        Editable editableText = vt3Var.a.getEditableText();
        if (editableText != null) {
            vt3Var.d(editableText, editableText.length());
        }
        e eVar = this.f;
        yz1 yz1Var = eVar.a.I0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && yz1Var != null) {
            inputMethodManager.restartInput(yz1Var);
        }
        this.J = null;
        if (str2 != null) {
            pj4.b("Dictation: stopped with error: ".concat(str2));
        }
        if (z() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
            k();
            O();
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            eVar.b();
            return;
        }
        J(3);
        eVar.b();
        this.L = 0;
        this.s.setCancelShown(false);
        if (!this.s0) {
            h();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        eVar.d(null);
        G(false);
        this.T = 0.0f;
        cm.g3(this.x0, 460L);
        this.w.setStopMode(false);
        this.w.e(on6.M0(2131744849, null), false);
        yz1 yz1Var2 = eVar.a.I0;
        yz1Var2.setSelection(yz1Var2.length());
        if (!this.s0) {
            yz1Var2.requestFocus();
            cm.g3(new pi3(yz1Var2, (byte) 16), 120L);
        }
        cm.g3(new hs3(this, (byte) 0), 90L);
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.setDetected(d(strArr, fArr, i));
        }
    }

    @Override
    public final void g(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.T = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.t0;
            if (j == 0) {
                this.t0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.Y = uptimeMillis;
            }
        } else {
            this.t0 = 0L;
        }
        qs3 qs3Var = this.s;
        if (qs3Var != null) {
            qs3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    public final void h() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new fs3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(i83.g);
        this.E0.start();
    }

    @Override
    public final void i(String str) {
        m(-1, str);
    }

    public final void j(long j, long j2) {
        qs3 qs3Var = this.s;
        if (qs3Var == null) {
            return;
        }
        if (qs3Var.O == 3) {
            qs3Var.e1 = SystemClock.uptimeMillis() + j;
            qs3Var.f1 = Math.max(1L, j2);
            qs3Var.invalidate();
        }
        cm.g3(new hs3(this, (byte) 6), j + j2 + 60);
    }

    public final void k() {
        cm.r(this.w0);
        qs3 qs3Var = this.s;
        if (qs3Var != null) {
            qs3Var.setStopIsland(false);
        }
        cm.r(this.x0);
        cm.r(this.o0);
        hs3 hs3Var = this.y0;
        cm.r(hs3Var);
        hs3 hs3Var2 = this.z0;
        cm.r(hs3Var2);
        qs3 qs3Var2 = this.s;
        qs3Var2.O0 = true;
        qs3Var2.U = false;
        SystemClock.uptimeMillis();
        if (qs3Var2.M0 == null) {
            Drawable mutate = qs3Var2.getResources().getDrawable(2131231516).mutate();
            qs3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        qs3Var2.invalidate();
        if (!this.s0) {
            h();
        }
        G(false);
        this.T = 0.0f;
        cm.g3(hs3Var, 30L);
        cm.g3(hs3Var2, 310L);
    }

    public final void l() {
        hn0 hn0Var;
        zm0 zm0Var;
        hn hnVar;
        e eVar = this.f;
        l4b l4bVar = eVar.a.e2;
        qs3 qs3Var = this.s;
        Context context = this.h;
        if (qs3Var == null) {
            qs3 qs3Var2 = new qs3(context, this);
            this.s = qs3Var2;
            qs3Var2.setBorderColorSource(new gs3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        qs3 qs3Var3 = this.s;
        if (parent != l4bVar) {
            cm.E2(qs3Var3);
            l4bVar.addView(this.s, zdf.e(-1, -1, 80));
        } else {
            qs3Var3.bringToFront();
        }
        qs3 qs3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        xy1 xy1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        qs3Var4.b = xy1Var;
        qs3Var4.c = aVar;
        qs3Var4.setBubbleProvider(new ah3(this));
        dt3 dt3Var = this.w;
        if (dt3Var == null) {
            dt3Var = new dt3(context, this.n, this);
            this.w = dt3Var;
        }
        ViewParent parent2 = dt3Var.getParent();
        dt3 dt3Var2 = this.w;
        if (parent2 != l4bVar) {
            cm.E2(dt3Var2);
            l4bVar.addView(this.w, zdf.e(-1, -1, 80));
        } else {
            dt3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.j9;
        dd2 H0 = chatActivityEnterView2.H0();
        dd2 dd2Var = this.e0;
        if (H0 != dd2Var) {
            hn hnVar2 = null;
            if (dd2Var != null) {
                dd2Var.f = null;
            }
            this.e0 = H0;
            if (H0 != null) {
                hnVar = new hn(H0, 0L, 380L, new i83(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                hnVar = null;
            }
            this.c0 = hnVar;
            if (H0 != null) {
                hnVar2 = new hn(H0, 1L, 300L, i83.g);
            }
            this.e = hnVar2;
        }
        dd2 dd2Var2 = this.e0;
        if (dd2Var2 != null) {
            dd2Var2.f = new gs3(this, (byte) 1);
            jn0 jn0Var = eVar.a.N1;
            if (jn0Var != 0 && (hn0Var = dd2Var2.r) != null && (zm0Var = hn0Var.w) != null) {
                hn0 c = jn0Var.c(this.w, zm0Var, false);
                hn0 c2 = jn0Var.c(this.w, this.e0.r.w, false);
                dt3 dt3Var3 = this.w;
                hn0 c3 = jn0Var.c(dt3Var3, this.e0.r.w, false);
                dt3Var3.L = c;
                dt3Var3.M = c2;
                dt3Var3.N = c3;
                c.s(cm.M(18.0f));
                c2.s(cm.M(18.0f));
                c3.s(cm.M(18.0f));
                dt3 dt3Var4 = this.w;
                dt3Var4.setGearGlass(jn0Var.c(dt3Var4, this.e0.r.w, false));
                qs3 qs3Var5 = this.s;
                if (qs3Var5 != null) {
                    qs3Var5.setStopGlass(jn0Var.c(qs3Var5, new Object(), false));
                }
            }
        }
        yz1 yz1Var = eVar.a.I0;
        if (this.I == null) {
            vt3 vt3Var = new vt3(yz1Var);
            this.I = vt3Var;
            vt3Var.h = new gs3(this, (byte) 2);
            this.a = new et3(yz1Var);
            yz1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new kr3(eVar.a.U);
        }
        P();
    }

    @Override
    public final void m(int i, String str) {
        int max;
        if (!s()) {
            return;
        }
        this.u0 = SystemClock.uptimeMillis();
        if (str == null) {
            str = "";
        }
        String A = A(str);
        if (i < 0) {
            max = -1;
        } else {
            max = Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
        }
        this.P = true;
        this.I.e(this.L, max, A);
        this.P = false;
    }

    @Override
    public final void n(String str) {
        String L;
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            if (str == null) {
                L = null;
            } else {
                L = L(str);
            }
            dt3Var.setLanguage(L);
        }
    }

    public final void o() {
        qt3 qt3Var = this.J;
        if (qt3Var != null) {
            qt3Var.c();
        }
        this.J = null;
        kr3 kr3Var = this.K;
        if (kr3Var != null) {
            kr3Var.b();
        }
        if (s()) {
            k();
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        J(0);
        G(false);
        et3 et3Var = this.a;
        if (et3Var != null) {
            et3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        qs3 qs3Var = this.s;
        if (qs3Var != null && qs3Var.getRightMode() == 3) {
            this.s.e();
        }
        vt3 vt3Var = this.I;
        if (vt3Var != null) {
            vt3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    public final boolean p(RectF rectF) {
        hn0 hn0Var;
        dd2 dd2Var = this.e0;
        if (dd2Var == null || (hn0Var = dd2Var.r) == null) {
            return false;
        }
        Rect rect = hn0Var.W.m;
        if (rect.isEmpty()) {
            return false;
        }
        dd2 dd2Var2 = this.e0;
        int[] iArr = this.H;
        dd2Var2.getLocationInWindow(iArr);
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
        if (this.s0 && this.r != 0) {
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
        yz1 yz1Var = this.f.a.I0;
        if (this.e0 == null || yz1Var == null || yz1Var.getLayout() == null) {
            return false;
        }
        dd2 dd2Var = this.e0;
        int[] iArr = this.F0;
        dd2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.G0;
        yz1Var.getLocationInWindow(iArr2);
        fArr[0] = (yz1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - yz1Var.getScrollX();
        fArr[1] = (yz1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - yz1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (!s()) {
            return;
        }
        qt3 qt3Var = this.J;
        if (qt3Var != null) {
            qt3Var.c();
        }
        this.J = null;
        e eVar = this.f;
        Editable text = eVar.a.I0.getText();
        if (text != null && this.L <= text.length()) {
            this.P = true;
            this.I.a();
            text.delete(this.L, text.length());
            this.P = false;
        }
        O();
        k();
        F(false);
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        J(0);
        eVar.b();
    }

    public final void w() {
        if (this.r == 1) {
            cm.r(this.w0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            qt3 qt3Var = this.J;
            if (qt3Var != null) {
                qt3Var.p();
            }
        }
    }

    public final void y(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns3.y(java.lang.String):void");
    }

    public final int z() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }
}
