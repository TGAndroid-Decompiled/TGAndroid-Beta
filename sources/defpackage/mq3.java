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
public final class mq3 implements pr3 {
    public static final h63 M0 = new h63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public vr3 I;
    public tu1 I0;
    public qr3 J;
    public float J0;
    public hp3 K;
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
    public er3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public sn c0;
    public boolean d;
    public sn e;
    public tb2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final wie n;
    public int n0;
    public String p0;
    public int r0;
    public pq3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public dr3 w;
    public byte r = 0;
    public final qq3 x = new qq3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public gp3 N = hp3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final hc3 i0 = new hc3((byte) 26);
    public final u k0 = new u(this, (byte) 21);
    public final gq3 o0 = new gq3(this, (byte) 7);
    public final gq3 q0 = new gq3(this, (byte) 8);
    public final o1 w0 = new o1(this, (byte) 25);
    public final gq3 x0 = new gq3(this, (byte) 9);
    public final gq3 y0 = new gq3(this, (byte) 10);
    public final gq3 z0 = new gq3(this, (byte) 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ws L0 = new ws(this, (byte) 4);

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

    public mq3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
    }

    public static java.lang.String A(java.lang.String r3, java.lang.String r4, java.util.Locale r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq3.A(java.lang.String, java.lang.String, java.util.Locale):java.lang.String");
    }

    public static void J(TLRPC.TL_error tL_error) {
        u41 Y = u41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error != null) {
            if (!"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                Y.g0(tL_error, false);
                return;
            } else {
                Y.I(2131624228, ki6.M0(2131754986, null), nm.X2(ki6.M0(2131754987, null))).j();
                return;
            }
        }
        tg4.b("Dictation: style request failed (no error from the server)");
    }

    public static String K(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        xp3 j0 = DictationAsr.j0(language);
        if (j0 != null && j0.d(language).length >= 2) {
            return Q(DictationAsr.M0(j0, language));
        }
        return r(str);
    }

    public static String Q(String str) {
        String R = R(str);
        if (R == null) {
            return r(str);
        }
        return r(str) + " (" + R + ")";
    }

    public static String R(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(c(str3));
        }
        String K0 = ki6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = ki6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = A(split[0], split[i], locale);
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
            Arrays.sort(numArr, new lp3(fArr, (byte) 1));
            int i3 = 0;
            while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
                i3++;
            }
            String[] strArr2 = new String[i3 + 1];
            StringBuilder sb = new StringBuilder("tinylid: ");
            if (i < 1000) {
                format = mq1.o(i, " ms");
            } else {
                format = String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f));
            }
            strArr2[0] = h50.k(sb, format, " of speech");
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

    public static String r(String str) {
        String str2;
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = ki6.D0().y;
        if (locale != null) {
            str2 = new Locale(language).getDisplayLanguage(locale);
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty() && !str2.equalsIgnoreCase(language)) {
            return str2.substring(0, 1).toUpperCase(locale) + str2.substring(1);
        }
        String H0 = yye.H0(language);
        if (H0 != null) {
            return H0;
        }
        return language;
    }

    public static int v(int i, int i2, boolean z) {
        int i3;
        int i4 = i | (-16777216);
        int i5 = i2 | (-16777216);
        int i6 = i4;
        for (int i7 = 1; i7 <= 20 && ro2.g(i6, i5) < 4.5d; i7++) {
            if (z) {
                i3 = -1;
            } else {
                i3 = -16777216;
            }
            i6 = ro2.f(i7 * 0.04f, i4, i3);
        }
        return i6;
    }

    public final void B(String str) {
        qr3 qr3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(K(str));
        if (this.r == 1 && (qr3Var = this.J) != null) {
            qr3Var.m(str);
        }
    }

    public final void C() {
        tg4.b("Dictation: send from listening (" + x() + " chars)");
        qr3 qr3Var = this.J;
        if (qr3Var != null) {
            qr3Var.c();
        }
        this.J = null;
        nm.r(this.w0);
        this.I.a();
        this.s.setStopIsland(false);
        e eVar = this.f;
        eVar.d(null);
        E(false);
        this.T = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        F();
        D(false);
        H(0);
        this.f0 = 0.0f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eVar.e(0.0f);
        this.s.e();
        eVar.b();
        eVar.a.K1();
    }

    public final void D(boolean z) {
        uy1 uy1Var = this.f.a.I0;
        if (uy1Var != null && z && uy1Var != null) {
            uy1Var.invalidate();
        }
    }

    public final void E(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        tb2 tb2Var = this.e0;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
    }

    public final void F() {
        cs1 cs1Var;
        tu1 tu1Var;
        yv1 yv1Var = this.f.a.H3;
        if (yv1Var != null) {
            cs1Var = yv1Var.E0;
        } else {
            cs1Var = null;
        }
        if (cs1Var == null || (tu1Var = this.I0) == null) {
            return;
        }
        if (tu1Var != cs1Var) {
            ws wsVar = this.L0;
            if (tu1Var != null) {
                tu1Var.v0(wsVar);
            }
            this.I0 = cs1Var;
            cs1Var.i(wsVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new eq3(this, (byte) 2));
        this.K0.addListener(new ch2(this, (byte) 17));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(h63.h);
        this.K0.start();
    }

    public final void G(float f, float f2) {
        pq3 pq3Var = this.s;
        if (pq3Var != null && (pq3Var.d1 != f || pq3Var.c1 != f2)) {
            pq3Var.d1 = f;
            pq3Var.c1 = f2;
            pq3Var.invalidate();
        }
        dr3 dr3Var = this.w;
        if (dr3Var != null) {
            if (dr3Var.p0 != f || dr3Var.o0 != f2) {
                dr3Var.p0 = f;
                dr3Var.o0 = f2;
                dr3Var.invalidate();
            }
        }
    }

    public final void H(int i) {
        this.r = i;
        uy1 uy1Var = this.f.a.I0;
        if (uy1Var != null) {
            uy1Var.r1 = q();
        }
    }

    @Override
    public final void I(int i, String str) {
        int max;
        if (!q()) {
            return;
        }
        this.u0 = SystemClock.uptimeMillis();
        if (str == null) {
            str = "";
        }
        String y = y(str);
        if (i < 0) {
            max = -1;
        } else {
            max = Math.max(0, Math.min(y.length(), i - (str.length() - y.length())));
        }
        this.P = true;
        this.I.e(this.L, max, y);
        this.P = false;
    }

    public final void L(boolean z) {
        int length;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        boolean z4;
        long j;
        hp3 hp3Var;
        byte b = this.r;
        if (b != 1 && b != 2) {
            this.s0 = z;
            if (b == 4 && (hp3Var = this.K) != null) {
                hp3Var.b();
            }
            j();
            ValueAnimator valueAnimator = this.E0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            String[] strArr = null;
            this.E0 = null;
            e eVar = this.f;
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.D1 = 0.0f;
            chatActivityEnterView.E2();
            Editable text = eVar.a.I0.getText();
            byte b2 = this.r;
            if (b2 == 3 || b2 == 4) {
                this.w.a();
                this.w.setIsland(false);
                this.w.setRevert(false);
                this.w.setSettings(false);
                F();
                vr3 vr3Var = this.I;
                if (vr3Var != null) {
                    vr3Var.f(false);
                }
            }
            this.M = null;
            this.N = hp3.c;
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
            H(1);
            eVar.b();
            this.Y = SystemClock.uptimeMillis();
            nm.r(this.o0);
            gq3 gq3Var = this.q0;
            DictationAsr.t0(gq3Var);
            DictationAsr.p(gq3Var);
            P(true);
            if (!z) {
                a(1.0f, 220L, h63.h);
            }
            nm.r(this.x0);
            pq3 pq3Var = this.s;
            float[] fArr = this.l0;
            int i = this.r0;
            pq3Var.getClass();
            if (fArr != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            pq3Var.U = z2;
            if (z2) {
                pq3Var.V = fArr[0] - pq3Var.getLeft();
                pq3Var.W = fArr[1] - pq3Var.getTop();
                pq3Var.a0.setColor(i);
            }
            pq3 pq3Var2 = this.s;
            float[] fArr2 = this.m0;
            int i2 = this.n0;
            int[] iArr = pq3Var2.r0;
            if (fArr2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            pq3Var2.D0 = z3;
            if (z3) {
                pq3Var2.getLocationInWindow(iArr);
                pq3Var2.E0 = fArr2[0] - iArr[0];
                pq3Var2.F0 = fArr2[1] - iArr[1];
                pq3Var2.G0 = fArr2[2];
                pq3Var2.H0 = i2;
                pq3Var2.I0 = 0L;
                Drawable drawable = pq3Var2.M0;
                if (drawable == null) {
                    drawable = pq3Var2.getResources().getDrawable(2131231517).mutate();
                    pq3Var2.M0 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            if (this.m0 == null) {
                str = "null";
            } else {
                str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
            }
            tg4.b("Dictation: commit morph from circle ".concat(str));
            this.m0 = null;
            this.l0 = null;
            if (!z) {
                this.s.setShown(true);
                this.s.setRightMode(0);
            }
            this.x.f();
            E(true);
            D(true);
            if (!z) {
                this.s.setStopIsland(true);
            }
            String G0 = DictationAsr.G0();
            dr3 dr3Var = this.w;
            if (G0 != null) {
                str2 = K(G0);
            } else {
                str2 = null;
            }
            dr3Var.setLanguage(str2);
            dr3 dr3Var2 = this.w;
            if (DictationAsr.Y()) {
                strArr = O0;
            }
            dr3Var2.setDetected(strArr);
            this.w.setSettings(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.v0 = uptimeMillis;
            this.u0 = uptimeMillis;
            this.Y = uptimeMillis;
            this.t0 = 0L;
            if (!z) {
                nm.i3(this.w0, 300L);
            }
            if (gj7.g1().getInt("design_dictation_mode", 1) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            ChatActivityEnterView chatActivityEnterView2 = eVar.a;
            qr3 qr3Var = new qr3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
            this.J = qr3Var;
            qr3Var.A = true;
            tg4.b("Dictation: start simulated=" + z4);
            qr3 qr3Var2 = this.J;
            qr3Var2.i();
            zg3 zg3Var = new zg3(this, qr3Var2, (byte) 19);
            if (!z4 && !z) {
                j = 420;
            } else {
                j = 120;
            }
            nm.i3(zg3Var, j);
        }
    }

    public final ArrayList M() {
        j();
        ArrayList arrayList = new ArrayList();
        arrayList.add(hp3.c);
        arrayList.addAll(this.K.c());
        return arrayList;
    }

    public final void N() {
        Editable text = this.f.a.I0.getText();
        if (text != null && text.length() > 0 && text.length() == this.L && Character.isWhitespace(text.charAt(text.length() - 1))) {
            this.P = true;
            text.delete(text.length() - 1, text.length());
            this.P = false;
        }
    }

    public final void O() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        Drawable backgroundImage;
        if (!this.j0) {
            this.j0 = true;
            ArrayList arrayList = rq3.g;
            hc3 hc3Var = this.i0;
            if (!arrayList.contains(hc3Var)) {
                arrayList.add(hc3Var);
            }
        }
        try {
            zua zuaVar = this.f.a.e2;
            if (zuaVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && (backgroundImage = zuaVar.getBackgroundImage()) != null) {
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
        int i8 = aje.X5;
        wie wieVar = this.n;
        int u0 = aje.u0(i8, wieVar);
        boolean c = qq3.c(u0);
        qq3 qq3Var = this.x;
        if (qq3Var.h != c) {
            qq3Var.h = c;
        }
        int i9 = aje.Je;
        qq3.h(aje.u0(i9, wieVar));
        qq3Var.g(this.h0, aje.u0(i9, wieVar));
        int[] iArr = qq3Var.B;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (k65.e != i10 || k65.f != i11) {
            k65.e = i10;
            k65.f = i11;
            Arrays.fill(k65.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = aje.u0(i9, wieVar) | (-16777216);
            pq3 pq3Var = this.s;
            int f = ro2.f(0.1f, u02, iArr[6]);
            int i12 = iArr[4];
            pq3Var.h1 = u02;
            pq3Var.i1 = f;
            pq3Var.j1 = i12;
            if (!pq3Var.s0) {
                pq3Var.t0 = u02;
                pq3Var.u0 = f;
                pq3Var.v0 = null;
                pq3Var.invalidate();
            }
            this.s.setDayIconBase(aje.u0(aje.Fl, wieVar));
        }
        this.A0 = null;
        tb2 tb2Var = this.e0;
        if (tb2Var != null) {
            tb2Var.invalidate();
        }
        pq3 pq3Var2 = this.s;
        if (pq3Var2 != null) {
            int i13 = aje.Fl;
            int u03 = aje.u0(i13, wieVar);
            int u04 = aje.u0(i9, wieVar);
            pq3Var2.d.setColor(u03);
            pq3Var2.e.setColor(u04);
            pq3Var2.f.setColor(u04);
            pq3Var2.invalidate();
            pq3 pq3Var3 = this.s;
            int u05 = aje.u0(i13, wieVar);
            Paint paint = pq3Var3.g0;
            Paint paint2 = pq3Var3.f0;
            pq3Var3.s0 = c;
            if (c) {
                i = qq3.e(-13665281);
            } else {
                i = pq3Var3.h1;
            }
            pq3Var3.t0 = i;
            if (c) {
                i2 = qq3.e(-7447553);
            } else {
                i2 = pq3Var3.i1;
            }
            pq3Var3.u0 = i2;
            pq3Var3.v0 = null;
            Paint paint3 = pq3Var3.e0;
            if (c) {
                i3 = 1714435648;
            } else {
                i3 = -1493172225;
            }
            paint3.setColor(i3);
            mq1.r(paint2, Paint.Style.STROKE, 0.66f);
            if (c) {
                i4 = 654311423;
            } else {
                i4 = 436207616;
            }
            paint2.setColor(i4);
            paint.setColor(16777216);
            float O = nm.O(1.0f);
            float O2 = nm.O(0.33333334f);
            if (c) {
                i5 = 1711276032;
            } else {
                i5 = 855638016;
            }
            paint.setShadowLayer(O, 0.0f, O2, i5);
            pq3Var3.h0.setColor(u05);
            pq3Var3.invalidate();
            this.s.setSendIconColor(aje.u0(aje.Nf, wieVar));
        }
        vr3 vr3Var = this.I;
        if (vr3Var != null) {
            vr3Var.c(v(aje.u0(i9, wieVar), u0, c), aje.u0(aje.Fe, wieVar), c);
        }
        dr3 dr3Var = this.w;
        if (dr3Var != null) {
            dr3Var.f();
        }
    }

    public final void P(boolean z) {
        long[] jArr;
        String concat;
        if (!DictationAsr.h0(new long[2])) {
            concat = null;
        } else {
            concat = " ".concat(ki6.a0(null, null, 2131744781, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d)))));
        }
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(ki6.M0(2131744766, null));
                return;
            }
            String M02 = ki6.M0(2131744780, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.c2("", true);
            uy1 uy1Var = chatActivityEnterView.I0;
            if (uy1Var != null) {
                uy1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    @Override
    public final void U(String str) {
        String K;
        dr3 dr3Var = this.w;
        if (dr3Var != null) {
            if (str == null) {
                K = null;
            } else {
                K = K(str);
            }
            dr3Var.setLanguage(K);
        }
    }

    public final void a(float f, long j, h63 h63Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new eq3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(h63Var);
        this.g0.start();
    }

    public final void b(gp3 gp3Var) {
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
                str = z();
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
            H(4);
            this.b = 0L;
            this.Z = SystemClock.uptimeMillis();
            dr3 dr3Var = this.w;
            if (gp3Var.d) {
                a0 = ki6.M0(2131744777, null);
            } else {
                a0 = ki6.a0(null, null, 2131744790, gp3Var.a());
            }
            dr3Var.e(a0, true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            pq3 pq3Var = this.s;
            if (pq3Var != null) {
                pq3Var.U0 = SystemClock.uptimeMillis();
                pq3Var.setVisibility(0);
                pq3Var.y = true;
                pq3Var.H = false;
                pq3Var.U = false;
                pq3Var.D0 = false;
                pq3Var.O0 = false;
                pq3Var.o0 = false;
                pq3Var.o1 = false;
                pq3Var.I.f(true, 1.0f);
                pq3Var.J.f(true, 0.0f);
                pq3Var.K.f(true, 0.0f);
                pq3Var.L.f(true, 0.0f);
                pq3Var.M.f(true, 1.0f);
                pq3Var.R0.f(true, 0.0f);
                pq3Var.e1 = 0L;
                pq3Var.Q0.f(true, 1.0f);
                pq3Var.O = 3;
                pq3Var.invalidate();
            }
            tb2 tb2Var = this.e0;
            if (tb2Var != null) {
                tb2Var.invalidate();
            }
            gp3 gp3Var2 = this.N;
            this.N = gp3Var;
            this.K.a(gp3Var, str, new rh(this, gp3Var2, z, gp3Var, (byte) 4));
        }
    }

    public final void e() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new eq3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(h63.g);
        this.E0.start();
    }

    public final void f(long j, long j2) {
        pq3 pq3Var = this.s;
        if (pq3Var == null) {
            return;
        }
        if (pq3Var.O == 3) {
            pq3Var.e1 = SystemClock.uptimeMillis() + j;
            pq3Var.f1 = Math.max(1L, j2);
            pq3Var.invalidate();
        }
        nm.i3(new gq3(this, (byte) 6), j + j2 + 60);
    }

    @Override
    public final void g(String str, String str2) {
        if (!q()) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            String y = y(str);
            if (this.R <= 0 || !y.isEmpty()) {
                this.P = true;
                this.I.e(this.L, -1, y);
                this.P = false;
            }
        }
        vr3 vr3Var = this.I;
        Editable editableText = vr3Var.a.getEditableText();
        if (editableText != null) {
            vr3Var.d(editableText, editableText.length());
        }
        e eVar = this.f;
        uy1 uy1Var = eVar.a.I0;
        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
        if (inputMethodManager != null && uy1Var != null) {
            inputMethodManager.restartInput(uy1Var);
        }
        this.J = null;
        if (str2 != null) {
            tg4.b("Dictation: stopped with error: ".concat(str2));
        }
        if (x() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
            h();
            N();
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            F();
            H(0);
            eVar.b();
            return;
        }
        H(3);
        eVar.b();
        this.L = 0;
        this.s.setCancelShown(false);
        if (!this.s0) {
            e();
        }
        this.s.setHandOff(true);
        this.s.setRightMode(2);
        eVar.d(null);
        E(false);
        this.T = 0.0f;
        nm.i3(this.x0, 460L);
        this.w.setStopMode(false);
        this.w.e(ki6.M0(2131744778, null), false);
        uy1 uy1Var2 = eVar.a.I0;
        uy1Var2.setSelection(uy1Var2.length());
        if (!this.s0) {
            uy1Var2.requestFocus();
            nm.i3(new ed3(uy1Var2, (byte) 21), 120L);
        }
        nm.i3(new gq3(this, (byte) 0), 90L);
    }

    public final void h() {
        nm.r(this.w0);
        pq3 pq3Var = this.s;
        if (pq3Var != null) {
            pq3Var.setStopIsland(false);
        }
        nm.r(this.x0);
        nm.r(this.o0);
        gq3 gq3Var = this.y0;
        nm.r(gq3Var);
        gq3 gq3Var2 = this.z0;
        nm.r(gq3Var2);
        pq3 pq3Var2 = this.s;
        pq3Var2.O0 = true;
        pq3Var2.U = false;
        SystemClock.uptimeMillis();
        if (pq3Var2.M0 == null) {
            Drawable mutate = pq3Var2.getResources().getDrawable(2131231517).mutate();
            pq3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        pq3Var2.invalidate();
        if (!this.s0) {
            e();
        }
        E(false);
        this.T = 0.0f;
        nm.i3(gq3Var, 30L);
        nm.i3(gq3Var2, 310L);
    }

    @Override
    public final void i(String[] strArr, float[] fArr, int i) {
        dr3 dr3Var = this.w;
        if (dr3Var != null) {
            dr3Var.setDetected(d(strArr, fArr, i));
        }
    }

    public final void j() {
        in0 in0Var;
        an0 an0Var;
        sn snVar;
        e eVar = this.f;
        zua zuaVar = eVar.a.e2;
        pq3 pq3Var = this.s;
        Context context = this.h;
        if (pq3Var == null) {
            pq3 pq3Var2 = new pq3(context, this);
            this.s = pq3Var2;
            pq3Var2.setBorderColorSource(new fq3(this, (byte) 0));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        pq3 pq3Var3 = this.s;
        if (parent != zuaVar) {
            nm.F2(pq3Var3);
            zuaVar.addView(this.s, nqh.e(-1, -1, 80));
        } else {
            pq3Var3.bringToFront();
        }
        pq3 pq3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        ux1 ux1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        pq3Var4.b = ux1Var;
        pq3Var4.c = aVar;
        pq3Var4.setBubbleProvider(new yd3(this, (byte) 3));
        dr3 dr3Var = this.w;
        if (dr3Var == null) {
            dr3Var = new dr3(context, this.n, this);
            this.w = dr3Var;
        }
        ViewParent parent2 = dr3Var.getParent();
        dr3 dr3Var2 = this.w;
        if (parent2 != zuaVar) {
            nm.F2(dr3Var2);
            zuaVar.addView(this.w, nqh.e(-1, -1, 80));
        } else {
            dr3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        tb2 I0 = chatActivityEnterView2.I0();
        tb2 tb2Var = this.e0;
        if (I0 != tb2Var) {
            sn snVar2 = null;
            if (tb2Var != null) {
                tb2Var.f = null;
            }
            this.e0 = I0;
            if (I0 != null) {
                snVar = new sn(I0, 0L, 380L, new h63(0.22d, 0.61d, 0.36d, 1.0d));
            } else {
                snVar = null;
            }
            this.c0 = snVar;
            if (I0 != null) {
                snVar2 = new sn(I0, 1L, 300L, h63.g);
            }
            this.e = snVar2;
        }
        tb2 tb2Var2 = this.e0;
        if (tb2Var2 != null) {
            tb2Var2.f = new fq3(this, (byte) 1);
            kn0 kn0Var = eVar.a.N1;
            if (kn0Var != 0 && (in0Var = tb2Var2.r) != null && (an0Var = in0Var.w) != null) {
                in0 c = kn0Var.c(this.w, an0Var, false);
                in0 c2 = kn0Var.c(this.w, this.e0.r.w, false);
                dr3 dr3Var3 = this.w;
                in0 c3 = kn0Var.c(dr3Var3, this.e0.r.w, false);
                dr3Var3.L = c;
                dr3Var3.M = c2;
                dr3Var3.N = c3;
                c.s(nm.M(18.0f));
                c2.s(nm.M(18.0f));
                c3.s(nm.M(18.0f));
                dr3 dr3Var4 = this.w;
                dr3Var4.setGearGlass(kn0Var.c(dr3Var4, this.e0.r.w, false));
                pq3 pq3Var5 = this.s;
                if (pq3Var5 != null) {
                    pq3Var5.setStopGlass(kn0Var.c(pq3Var5, new Object(), false));
                }
            }
        }
        uy1 uy1Var = eVar.a.I0;
        if (this.I == null) {
            vr3 vr3Var = new vr3(uy1Var);
            this.I = vr3Var;
            vr3Var.h = new fq3(this, (byte) 2);
            this.a = new er3(uy1Var);
            uy1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new hp3(eVar.a.U);
        }
        O();
    }

    @Override
    public final void k(float f) {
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
        pq3 pq3Var = this.s;
        if (pq3Var != null) {
            pq3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    public final void l() {
        qr3 qr3Var = this.J;
        if (qr3Var != null) {
            qr3Var.c();
        }
        this.J = null;
        hp3 hp3Var = this.K;
        if (hp3Var != null) {
            hp3Var.b();
        }
        if (q()) {
            h();
        }
        dr3 dr3Var = this.w;
        if (dr3Var != null) {
            dr3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        H(0);
        E(false);
        er3 er3Var = this.a;
        if (er3Var != null) {
            er3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        pq3 pq3Var = this.s;
        if (pq3Var != null && pq3Var.getRightMode() == 3) {
            this.s.e();
        }
        vr3 vr3Var = this.I;
        if (vr3Var != null) {
            vr3Var.f(false);
        }
        D(false);
        F();
        eVar.b();
    }

    @Override
    public final void m(String str) {
        I(-1, str);
    }

    public final boolean n(RectF rectF) {
        in0 in0Var;
        tb2 tb2Var = this.e0;
        if (tb2Var == null || (in0Var = tb2Var.r) == null) {
            return false;
        }
        Rect rect = in0Var.V.m;
        if (rect.isEmpty()) {
            return false;
        }
        tb2 tb2Var2 = this.e0;
        int[] iArr = this.H;
        tb2Var2.getLocationInWindow(iArr);
        rectF.set(rect);
        rectF.offset(iArr[0], iArr[1]);
        return true;
    }

    public final boolean o() {
        if (this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        if (this.s0 && this.r != 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        byte b = this.r;
        if (b == 1 || b == 2) {
            return true;
        }
        return false;
    }

    public final boolean s(float[] fArr) {
        uy1 uy1Var = this.f.a.I0;
        if (this.e0 == null || uy1Var == null || uy1Var.getLayout() == null) {
            return false;
        }
        tb2 tb2Var = this.e0;
        int[] iArr = this.F0;
        tb2Var.getLocationInWindow(iArr);
        int[] iArr2 = this.G0;
        uy1Var.getLocationInWindow(iArr2);
        fArr[0] = (uy1Var.getTotalPaddingLeft() + (iArr2[0] - iArr[0])) - uy1Var.getScrollX();
        fArr[1] = (uy1Var.getTotalPaddingTop() + (iArr2[1] - iArr[1])) - uy1Var.getScrollY();
        return true;
    }

    public final void t() {
        if (!q()) {
            return;
        }
        qr3 qr3Var = this.J;
        if (qr3Var != null) {
            qr3Var.c();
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
        N();
        h();
        D(false);
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        F();
        H(0);
        eVar.b();
    }

    public final void u() {
        if (this.r == 1) {
            nm.r(this.w0);
            H(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            qr3 qr3Var = this.J;
            if (qr3Var != null) {
                qr3Var.p();
            }
        }
    }

    public final void w(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq3.w(java.lang.String):void");
    }

    public final int x() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }

    public final String y(String str) {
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

    public final String z() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return "";
        }
        return text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }
}
