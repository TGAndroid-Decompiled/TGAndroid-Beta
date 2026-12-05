package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
public final class ur9 implements wtb, bqb {
    public static Paint U;
    public final AtomicReference E;
    public lm F;
    public final oa6 G;
    public oa6 H;
    public gf6 I;
    public va6 J;
    public l79 K;
    public boolean L;
    public swa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public pm Q;
    public uq9 R;
    public final RectF S;
    public View T;
    public final vr9 a;
    public final StaticLayout b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int h;
    public final int n;
    public boolean r;
    public final int s;
    public boolean w;
    public final ArrayList x;
    public final Stack y;

    public ur9(vr9 vr9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        sr9[] sr9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        sr9[] sr9VarArr2;
        uq9[] uq9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        rx3[] rx3VarArr;
        sr9[] sr9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = vr9Var;
        TextPaint textPaint2 = vr9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (xq8.A(charSequence)) {
            for (sr9 sr9Var : (sr9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), sr9.class)) {
                int i6 = sr9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    sr9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        if (z) {
            f2 = 0.85f;
        } else {
            f2 = 1.0f;
        }
        CharSequence n = ux3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pm[]) spanned.getSpans(0, spanned.length(), pm.class)).length != 0 || ((rx3[]) spanned.getSpans(0, spanned.length(), rx3.class)).length != 0 || ((uq9[]) spanned.getSpans(0, spanned.length(), uq9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pm pmVar : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                    pmVar.setPreserveFontMetrics(true);
                }
                for (rx3 rx3Var : (rx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rx3.class)) {
                    rx3Var.e = true;
                }
                for (uq9 uq9Var : (uq9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uq9.class)) {
                    if (uq9Var.a.a.s > 0) {
                        uq9Var.e = true;
                    }
                }
                int i7 = 0;
                while (i7 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i7);
                    if (indexOf >= 0) {
                        z2 = z3;
                    } else {
                        z2 = z4;
                    }
                    indexOf = z2 ? indexOf : spannableStringBuilder.length();
                    pd0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(i7, indexOf, pm.class);
                        int length = pmVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            pm pmVar2 = pmVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(pmVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                pmVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (rx3 rx3Var2 : (rx3[]) spannableStringBuilder.getSpans(i7, indexOf, rx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(rx3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                rx3Var2.f = i5;
                            }
                        }
                        uq9[] uq9VarArr2 = (uq9[]) spannableStringBuilder.getSpans(i7, indexOf, uq9.class);
                        int length2 = uq9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            uq9 uq9Var2 = uq9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(uq9Var2);
                            uq9[] uq9VarArr3 = uq9VarArr2;
                            if (uq9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                uq9Var2.f = i5;
                            }
                            i10++;
                            uq9VarArr2 = uq9VarArr3;
                        }
                    } else {
                        textPaint = textPaint2;
                    }
                    if (!z2) {
                        break;
                    }
                    i7 = indexOf + 1;
                    textPaint2 = textPaint;
                    z3 = true;
                    z4 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = bt9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            uq9[] uq9VarArr4 = (uq9[]) spanned2.getSpans(0, n.length(), uq9.class);
            if (uq9VarArr4.length > 0) {
                Arrays.sort(uq9VarArr4, new ym(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = uq9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        uq9 uq9Var3 = uq9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(uq9Var3);
                        int spanEnd = spanned2.getSpanEnd(uq9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        ur9 ur9Var = uq9Var3.a.a;
                        if (ur9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, ur9Var.b.getText());
                        i11++;
                    } else {
                        this.s = bt9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (sr9 sr9Var2 : (sr9[]) ((Spanned) n).getSpans(0, n.length(), sr9.class)) {
                if ((sr9Var2.b & 15) == 14) {
                    sr9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            sr9[] sr9VarArr4 = (sr9[]) ((Spanned) n).getSpans(0, n.length(), sr9.class);
            int length4 = sr9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (sr9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = e97.g5(n, vr9Var.w, i, f, 0.0f, false, alignment, false);
        this.f = i;
        this.h = 0;
        for (int i13 = 0; i13 < this.b.getLineCount(); i13++) {
            this.f = Math.min(this.f, (int) Math.floor(this.b.getLineLeft(i13)));
            this.h = Math.max(this.h, (int) Math.ceil(this.b.getLineRight(i13)));
        }
        this.n = 0;
        if (this.b.getLineCount() > 0) {
            StaticLayout staticLayout = this.b;
            this.n = (int) Math.ceil(staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        oa6 oa6Var = null;
        swa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (sr9 sr9Var3 : (sr9[]) spanned3.getSpans(0, spanned3.length(), sr9.class)) {
                int i14 = sr9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(sr9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(sr9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (oa6Var == null) {
                            oa6Var = new oa6(true);
                            i2 = 0;
                            oa6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        oa6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -pl.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = pl.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + pl.M(f3);
                        } else {
                            i4 = i2;
                        }
                        oa6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, oa6Var);
                    }
                }
            }
            if (oa6Var != null) {
                oa6Var.n = true;
                this.G = oa6Var;
            }
        }
    }

    public static pd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        uq9[] uq9VarArr;
        uq9 uq9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            pm[] pmVarArr = (pm[]) spanned.getSpans(i, i2, pm.class);
            rx3[] rx3VarArr = (rx3[]) spanned.getSpans(i, i2, rx3.class);
            if (pmVarArr.length == 0 && rx3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = pmVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                pm pmVar = pmVarArr[i7];
                int spanStart = spanned.getSpanStart(pmVar);
                int min = Math.min(i2, spanned.getSpanEnd(pmVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, pmVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (rx3 rx3Var : rx3VarArr) {
                int spanStart2 = spanned.getSpanStart(rx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(rx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, rx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            uq9[] uq9VarArr2 = (uq9[]) spanned.getSpans(i, i2, uq9.class);
            if (uq9VarArr2.length > 0) {
                uq9VarArr = null;
                for (uq9 uq9Var2 : uq9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(uq9Var2);
                    if (uq9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (uq9VarArr == null) {
                            uq9VarArr = new uq9[i5];
                        }
                        uq9VarArr[spanStart3 - i] = uq9Var2;
                    }
                }
            } else {
                uq9VarArr = null;
            }
            if (iArr != null || uq9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (uq9VarArr == null) {
                        uq9Var = null;
                    } else {
                        uq9Var = uq9VarArr[i11];
                    }
                    if (uq9Var != null) {
                        sq9 sq9Var = uq9Var.a;
                        ur9 ur9Var = sq9Var.a;
                        ur9 ur9Var2 = sq9Var.a;
                        if (ur9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) ur9Var2.b.getText();
                            pd0 s = s(spanned2, 0, spanned2.length(), ur9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(uq9Var));
                        }
                    }
                    if (iArr == null) {
                        i3 = 0;
                    } else {
                        i3 = iArr[i11];
                    }
                    if (i3 > i10) {
                        obj.a++;
                        obj.b++;
                        i10 = i3;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i10);
                        if (!Character.isWhitespace(codePointAt)) {
                            obj.b++;
                        }
                        i10 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return obj;
    }

    @Override
    public final Layout a() {
        return this.b;
    }

    @Override
    public final int b() {
        return this.s;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final void d(Canvas canvas, View view) {
        int i;
        int i2;
        View view2;
        boolean z;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        vr9 vr9Var = this.a;
        boolean D = vr9Var.D();
        TextPaint textPaint = vr9Var.w;
        if (D) {
            i = lvb.Wc;
        } else {
            i = lvb.Vc;
        }
        int v0 = lvb.v0(i, vr9Var.D);
        textPaint.setColor(v0);
        if (vr9Var.D()) {
            i2 = lvb.Yc;
        } else {
            i2 = lvb.Xc;
        }
        textPaint.linkColor = lvb.v0(i2, vr9Var.D);
        oa6 oa6Var = this.G;
        if (oa6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(oa6.c());
            }
            U.setColor((vr9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(oa6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        va6 va6Var = this.J;
        if (va6Var != null && va6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        swa.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        cxa.a(canvas, staticLayout2);
        if (!vr9Var.E()) {
            pm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = vr9Var.V;
        if (f > 0.0f) {
            e97 e97Var = vr9Var.b;
            if (!vr9Var.O && (e97Var == null || !kh7.s1(vr9Var.a).l4.A(e97Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                gf6 gf6Var = new gf6();
                this.I = gf6Var;
                gf6Var.D = true;
                oa6 oa6Var2 = new oa6(true);
                this.H = oa6Var2;
                oa6Var2.c = true;
                this.I.l(oa6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                oa6 oa6Var3 = this.H;
                oa6Var3.n = true;
                oa6Var3.a();
                this.I.k();
            }
            gf6 gf6Var2 = this.I;
            if (z) {
                if (gf6Var2.d() || this.I.c()) {
                    gf6 gf6Var3 = this.I;
                    gf6Var3.b = -1L;
                    gf6Var3.c = -1L;
                }
            } else if (!gf6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (vr9Var.D()) {
                i3 = lvb.Yc;
            } else {
                i3 = lvb.Xc;
            }
            int v02 = lvb.v0(i3, vr9Var.D);
            this.I.g(lvb.p1(0.05f, v02), lvb.p1(0.15f, v02), lvb.p1(0.1f, v02), lvb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(uq9 uq9Var, float f, float f2) {
        float M = pl.M(8.0f);
        RectF rectF = uq9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            uq9 uq9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                uq9[] uq9VarArr = (uq9[]) spanned.getSpans(0, spanned.length(), uq9.class);
                if (uq9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(uq9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(uq9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            uq9Var2 = uq9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (uq9Var != uq9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        l79 l79Var = this.K;
        if (l79Var != null) {
            pl.r(l79Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur9.g(android.text.style.CharacterStyle, boolean):void");
    }

    @Override
    public final CharSequence getPrefix() {
        return null;
    }

    @Override
    public final int getRow() {
        return this.e;
    }

    @Override
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override
    public final int getX() {
        return this.c;
    }

    @Override
    public final int getY() {
        return this.d;
    }

    @Override
    public final void h(View view) {
        View view2 = this.T;
        if (view2 == view && view2 != null) {
            this.T = null;
            pm.release((View) null, this.F);
            this.F = null;
            va6 va6Var = this.J;
            if (va6Var != null) {
                va6Var.c = null;
            }
            uq9[] p = p();
            if (p != null) {
                for (uq9 uq9Var : p) {
                    View view3 = this.T;
                    uq9Var.h = null;
                    uq9Var.a.a.h(view3);
                }
            }
        }
    }

    @Override
    public final void i(int i) {
        this.e = i;
    }

    @Override
    public final void j(int i) {
        this.d = i;
    }

    @Override
    public final void k(View view) {
        boolean z;
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.F = pm.update(0, view, z, this.F, this.b);
            va6 va6Var = this.J;
            if (va6Var != null) {
                va6Var.c = this.T;
            }
            uq9[] p = p();
            if (p != null) {
                for (uq9 uq9Var : p) {
                    uq9Var.a(this.T);
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        int i2;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        vr9 vr9Var = this.a;
        boolean D = vr9Var.D();
        TextPaint textPaint = vr9Var.w;
        if (D) {
            i2 = lvb.Wc;
        } else {
            i2 = lvb.Vc;
        }
        int v0 = lvb.v0(i2, vr9Var.D);
        textPaint.setColor(v0);
        if (vr9Var.D()) {
            i3 = lvb.Yc;
        } else {
            i3 = lvb.Xc;
        }
        textPaint.linkColor = lvb.v0(i3, vr9Var.D);
        hn7.b(canvas, this.b, i, f, new kf(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, jq9 jq9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                jq9Var.a = staticLayout;
                jq9Var.b = spanStart;
                jq9Var.c = spanEnd;
                jq9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final uq9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (uq9[]) spanned.getSpans(0, spanned.length(), uq9.class);
    }

    public final int q() {
        return Math.max(0, this.n - this.f);
    }

    public final int r() {
        return Math.max(0, this.h - this.f);
    }

    public final boolean t(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        sr9 sr9Var;
        sr9 sr9Var2;
        int spanEnd;
        sr9 sr9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        vr9 vr9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.M = null;
            this.N = null;
            this.Q = null;
            this.R = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                swa swaVar = (swa) obj;
                if (swaVar.getBounds().contains(n, y)) {
                    this.M = swaVar;
                    return true;
                }
            }
            uq9[] p = p();
            if (p != null) {
                for (uq9 uq9Var : p) {
                    if (e(uq9Var, n, y)) {
                        sq9 sq9Var = uq9Var.a;
                        if (sq9Var.b) {
                            return true;
                        }
                        this.R = uq9Var;
                        this.L = false;
                        sq9Var.m(true);
                        View view = this.T;
                        if (view != null) {
                            view.invalidate();
                        }
                        u();
                        return true;
                    }
                }
            }
            if ((staticLayout.getText() instanceof Spannable) && y >= 0 && y < staticLayout.getHeight()) {
                int lineForVertical = staticLayout.getLineForVertical(y);
                float lineLeft = staticLayout.getLineLeft(lineForVertical);
                float lineWidth = staticLayout.getLineWidth(lineForVertical) + lineLeft;
                float f = n;
                if (f >= lineLeft && f <= lineWidth) {
                    int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
                    Spannable spannable = (Spannable) staticLayout.getText();
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        this.N = clickableSpan;
                        this.O = spannable.getSpanStart(clickableSpan);
                        this.P = spannable.getSpanEnd(this.N);
                        this.L = false;
                        za6 za6Var = new za6(this.N, vr9Var.D, f, y, 0);
                        oa6 b = za6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        va6 va6Var = this.J;
                        if (va6Var == null) {
                            va6Var = new va6(this.T);
                            this.J = va6Var;
                        }
                        va6Var.a(za6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    sr9[] sr9VarArr = (sr9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, sr9.class);
                    if (sr9VarArr != null) {
                        int length = sr9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            sr9Var = sr9VarArr[i3];
                            if (TLObject.hasFlag(sr9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    sr9Var = null;
                    if (sr9Var != null) {
                        int spanStart2 = spannable.getSpanStart(sr9Var);
                        int spanEnd2 = spannable.getSpanEnd(sr9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            sr9[] sr9VarArr2 = (sr9[]) spannable.getSpans(i4, i4, sr9.class);
                            int length2 = sr9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    sr9Var3 = sr9VarArr2[i5];
                                    if (TLObject.hasFlag(sr9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    sr9Var3 = null;
                                    break;
                                }
                            }
                            if (sr9Var3 == null || (spanStart = spannable.getSpanStart(sr9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            sr9[] sr9VarArr3 = (sr9[]) spannable.getSpans(spanEnd2, spanEnd2, sr9.class);
                            int length3 = sr9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    sr9Var2 = sr9VarArr3[i6];
                                    if (TLObject.hasFlag(sr9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    sr9Var2 = null;
                                    break;
                                }
                            }
                            if (sr9Var2 == null || (spanEnd = spannable.getSpanEnd(sr9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = sr9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        za6 za6Var2 = new za6(sr9Var, vr9Var.D, f, y, 0);
                        oa6 b2 = za6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        va6 va6Var2 = this.J;
                        if (va6Var2 == null) {
                            va6Var2 = new va6(this.T);
                            this.J = va6Var2;
                        }
                        va6Var2.a(za6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    pm[] pmVarArr = (pm[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pm.class);
                    if (pmVarArr != null && pmVarArr.length > 0) {
                        this.Q = pmVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            uq9 uq9Var2 = this.R;
            if (uq9Var2 != null) {
                if (e(uq9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                f();
                uq9 uq9Var3 = this.R;
                this.R = null;
                uq9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    ld2 ld2Var = vr9Var.E;
                    fd2 fd2Var = vr9Var.F;
                    if (ld2Var != null && fd2Var != null) {
                        fd2Var.J0(ld2Var, uq9Var3.b);
                    }
                    z = false;
                } else {
                    z = false;
                }
                this.L = z;
                return true;
            } else if (this.M != null) {
                float width = staticLayout.getWidth();
                float height = staticLayout.getHeight();
                float sqrt = (float) Math.sqrt((height * height) + (width * width));
                View view5 = this.T;
                this.M.q = new tr9(this, view5, vr9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((swa) obj2).k(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.M = null;
                return true;
            } else if (this.N != null) {
                f();
                if (!this.L) {
                    g(this.N, false);
                }
                va6 va6Var3 = this.J;
                if (va6Var3 != null) {
                    va6Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                pm pmVar = this.Q;
                if (pmVar == null) {
                    return false;
                }
                this.Q = null;
                ld2 ld2Var2 = vr9Var.E;
                fd2 fd2Var2 = vr9Var.F;
                if (ld2Var2 != null && fd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    fd2Var2.B1(pmVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                f();
                va6 va6Var4 = this.J;
                if (va6Var4 != null) {
                    va6Var4.e(true);
                }
                this.N = null;
                this.L = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        f();
        l79 l79Var = new l79(this, (byte) 22);
        this.K = l79Var;
        pl.f3(l79Var, ViewConfiguration.getLongPressTimeout());
    }

    public ur9(vr9 vr9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(vr9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public ur9(vr9 vr9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(vr9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
