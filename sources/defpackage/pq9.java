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
public final class pq9 implements isb, nob {
    public static Paint U;
    public final AtomicReference E;
    public km F;
    public final ca6 G;
    public ca6 H;
    public ue6 I;
    public ja6 J;
    public ta9 K;
    public boolean L;
    public eva M;
    public CharacterStyle N;
    public int O;
    public int P;
    public om Q;
    public pp9 R;
    public final RectF S;
    public View T;
    public final qq9 a;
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

    public pq9(qq9 qq9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        nq9[] nq9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        nq9[] nq9VarArr2;
        pp9[] pp9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        px3[] px3VarArr;
        nq9[] nq9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = qq9Var;
        TextPaint textPaint2 = qq9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (np8.A(charSequence)) {
            for (nq9 nq9Var : (nq9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nq9.class)) {
                int i6 = nq9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    nq9Var.a(textPaint3);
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
        CharSequence n = sx3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((om[]) spanned.getSpans(0, spanned.length(), om.class)).length != 0 || ((px3[]) spanned.getSpans(0, spanned.length(), px3.class)).length != 0 || ((pp9[]) spanned.getSpans(0, spanned.length(), pp9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (om omVar : (om[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om.class)) {
                    omVar.setPreserveFontMetrics(true);
                }
                for (px3 px3Var : (px3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), px3.class)) {
                    px3Var.e = true;
                }
                for (pp9 pp9Var : (pp9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pp9.class)) {
                    if (pp9Var.a.a.s > 0) {
                        pp9Var.e = true;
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
                    od0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        om[] omVarArr = (om[]) spannableStringBuilder.getSpans(i7, indexOf, om.class);
                        int length = omVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            om omVar2 = omVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(omVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                omVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (px3 px3Var2 : (px3[]) spannableStringBuilder.getSpans(i7, indexOf, px3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(px3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                px3Var2.f = i5;
                            }
                        }
                        pp9[] pp9VarArr2 = (pp9[]) spannableStringBuilder.getSpans(i7, indexOf, pp9.class);
                        int length2 = pp9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            pp9 pp9Var2 = pp9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(pp9Var2);
                            pp9[] pp9VarArr3 = pp9VarArr2;
                            if (pp9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                pp9Var2.f = i5;
                            }
                            i10++;
                            pp9VarArr2 = pp9VarArr3;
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
        int d = vr9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            pp9[] pp9VarArr4 = (pp9[]) spanned2.getSpans(0, n.length(), pp9.class);
            if (pp9VarArr4.length > 0) {
                Arrays.sort(pp9VarArr4, new xm(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = pp9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        pp9 pp9Var3 = pp9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(pp9Var3);
                        int spanEnd = spanned2.getSpanEnd(pp9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        pq9 pq9Var = pp9Var3.a.a;
                        if (pq9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, pq9Var.b.getText());
                        i11++;
                    } else {
                        this.s = vr9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (nq9 nq9Var2 : (nq9[]) ((Spanned) n).getSpans(0, n.length(), nq9.class)) {
                if ((nq9Var2.b & 15) == 14) {
                    nq9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            nq9[] nq9VarArr4 = (nq9[]) ((Spanned) n).getSpans(0, n.length(), nq9.class);
            int length4 = nq9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (nq9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = s87.f5(n, qq9Var.w, i, f, 0.0f, false, alignment, false);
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
        ca6 ca6Var = null;
        eva.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (nq9 nq9Var3 : (nq9[]) spanned3.getSpans(0, spanned3.length(), nq9.class)) {
                int i14 = nq9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(nq9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(nq9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ca6Var == null) {
                            ca6Var = new ca6(true);
                            i2 = 0;
                            ca6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ca6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -ol.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = ol.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + ol.M(f3);
                        } else {
                            i4 = i2;
                        }
                        ca6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ca6Var);
                    }
                }
            }
            if (ca6Var != null) {
                ca6Var.n = true;
                this.G = ca6Var;
            }
        }
    }

    public static od0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        pp9[] pp9VarArr;
        pp9 pp9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            om[] omVarArr = (om[]) spanned.getSpans(i, i2, om.class);
            px3[] px3VarArr = (px3[]) spanned.getSpans(i, i2, px3.class);
            if (omVarArr.length == 0 && px3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = omVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                om omVar = omVarArr[i7];
                int spanStart = spanned.getSpanStart(omVar);
                int min = Math.min(i2, spanned.getSpanEnd(omVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, omVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (px3 px3Var : px3VarArr) {
                int spanStart2 = spanned.getSpanStart(px3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(px3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, px3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            pp9[] pp9VarArr2 = (pp9[]) spanned.getSpans(i, i2, pp9.class);
            if (pp9VarArr2.length > 0) {
                pp9VarArr = null;
                for (pp9 pp9Var2 : pp9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(pp9Var2);
                    if (pp9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (pp9VarArr == null) {
                            pp9VarArr = new pp9[i5];
                        }
                        pp9VarArr[spanStart3 - i] = pp9Var2;
                    }
                }
            } else {
                pp9VarArr = null;
            }
            if (iArr != null || pp9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (pp9VarArr == null) {
                        pp9Var = null;
                    } else {
                        pp9Var = pp9VarArr[i11];
                    }
                    if (pp9Var != null) {
                        np9 np9Var = pp9Var.a;
                        pq9 pq9Var = np9Var.a;
                        pq9 pq9Var2 = np9Var.a;
                        if (pq9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) pq9Var2.b.getText();
                            od0 s = s(spanned2, 0, spanned2.length(), pq9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(pp9Var));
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
        qq9 qq9Var = this.a;
        boolean D = qq9Var.D();
        TextPaint textPaint = qq9Var.w;
        if (D) {
            i = wtb.Wc;
        } else {
            i = wtb.Vc;
        }
        int v0 = wtb.v0(i, qq9Var.D);
        textPaint.setColor(v0);
        if (qq9Var.D()) {
            i2 = wtb.Yc;
        } else {
            i2 = wtb.Xc;
        }
        textPaint.linkColor = wtb.v0(i2, qq9Var.D);
        ca6 ca6Var = this.G;
        if (ca6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(ca6.c());
            }
            U.setColor((qq9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ca6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        ja6 ja6Var = this.J;
        if (ja6Var != null && ja6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        eva.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        ova.a(canvas, staticLayout2);
        if (!qq9Var.E()) {
            om.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = qq9Var.V;
        if (f > 0.0f) {
            s87 s87Var = qq9Var.b;
            if (!qq9Var.O && (s87Var == null || !yg7.s1(qq9Var.a).j4.z(s87Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                ue6 ue6Var = new ue6();
                this.I = ue6Var;
                ue6Var.D = true;
                ca6 ca6Var2 = new ca6(true);
                this.H = ca6Var2;
                ca6Var2.c = true;
                this.I.l(ca6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                ca6 ca6Var3 = this.H;
                ca6Var3.n = true;
                ca6Var3.a();
                this.I.k();
            }
            ue6 ue6Var2 = this.I;
            if (z) {
                if (ue6Var2.d() || this.I.c()) {
                    ue6 ue6Var3 = this.I;
                    ue6Var3.b = -1L;
                    ue6Var3.c = -1L;
                }
            } else if (!ue6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (qq9Var.D()) {
                i3 = wtb.Yc;
            } else {
                i3 = wtb.Xc;
            }
            int v02 = wtb.v0(i3, qq9Var.D);
            this.I.g(wtb.p1(0.05f, v02), wtb.p1(0.15f, v02), wtb.p1(0.1f, v02), wtb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(pp9 pp9Var, float f, float f2) {
        float M = ol.M(8.0f);
        RectF rectF = pp9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            pp9 pp9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                pp9[] pp9VarArr = (pp9[]) spanned.getSpans(0, spanned.length(), pp9.class);
                if (pp9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(pp9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(pp9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            pp9Var2 = pp9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (pp9Var != pp9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ta9 ta9Var = this.K;
        if (ta9Var != null) {
            ol.r(ta9Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq9.g(android.text.style.CharacterStyle, boolean):void");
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
            om.release((View) null, this.F);
            this.F = null;
            ja6 ja6Var = this.J;
            if (ja6Var != null) {
                ja6Var.c = null;
            }
            pp9[] p = p();
            if (p != null) {
                for (pp9 pp9Var : p) {
                    View view3 = this.T;
                    pp9Var.h = null;
                    pp9Var.a.a.h(view3);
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
            this.F = om.update(0, view, z, this.F, this.b);
            ja6 ja6Var = this.J;
            if (ja6Var != null) {
                ja6Var.c = this.T;
            }
            pp9[] p = p();
            if (p != null) {
                for (pp9 pp9Var : p) {
                    pp9Var.a(this.T);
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
        qq9 qq9Var = this.a;
        boolean D = qq9Var.D();
        TextPaint textPaint = qq9Var.w;
        if (D) {
            i2 = wtb.Wc;
        } else {
            i2 = wtb.Vc;
        }
        int v0 = wtb.v0(i2, qq9Var.D);
        textPaint.setColor(v0);
        if (qq9Var.D()) {
            i3 = wtb.Yc;
        } else {
            i3 = wtb.Xc;
        }
        textPaint.linkColor = wtb.v0(i3, qq9Var.D);
        vm7.b(canvas, this.b, i, f, new jf(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ep9 ep9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                ep9Var.a = staticLayout;
                ep9Var.b = spanStart;
                ep9Var.c = spanEnd;
                ep9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final pp9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (pp9[]) spanned.getSpans(0, spanned.length(), pp9.class);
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
        nq9 nq9Var;
        nq9 nq9Var2;
        int spanEnd;
        nq9 nq9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        qq9 qq9Var = this.a;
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
                eva evaVar = (eva) obj;
                if (evaVar.getBounds().contains(n, y)) {
                    this.M = evaVar;
                    return true;
                }
            }
            pp9[] p = p();
            if (p != null) {
                for (pp9 pp9Var : p) {
                    if (e(pp9Var, n, y)) {
                        np9 np9Var = pp9Var.a;
                        if (np9Var.b) {
                            return true;
                        }
                        this.R = pp9Var;
                        this.L = false;
                        np9Var.m(true);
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
                        na6 na6Var = new na6(this.N, qq9Var.D, f, y, 0);
                        ca6 b = na6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        ja6 ja6Var = this.J;
                        if (ja6Var == null) {
                            ja6Var = new ja6(this.T);
                            this.J = ja6Var;
                        }
                        ja6Var.a(na6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    nq9[] nq9VarArr = (nq9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nq9.class);
                    if (nq9VarArr != null) {
                        int length = nq9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            nq9Var = nq9VarArr[i3];
                            if (TLObject.hasFlag(nq9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    nq9Var = null;
                    if (nq9Var != null) {
                        int spanStart2 = spannable.getSpanStart(nq9Var);
                        int spanEnd2 = spannable.getSpanEnd(nq9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            nq9[] nq9VarArr2 = (nq9[]) spannable.getSpans(i4, i4, nq9.class);
                            int length2 = nq9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    nq9Var3 = nq9VarArr2[i5];
                                    if (TLObject.hasFlag(nq9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    nq9Var3 = null;
                                    break;
                                }
                            }
                            if (nq9Var3 == null || (spanStart = spannable.getSpanStart(nq9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            nq9[] nq9VarArr3 = (nq9[]) spannable.getSpans(spanEnd2, spanEnd2, nq9.class);
                            int length3 = nq9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    nq9Var2 = nq9VarArr3[i6];
                                    if (TLObject.hasFlag(nq9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    nq9Var2 = null;
                                    break;
                                }
                            }
                            if (nq9Var2 == null || (spanEnd = spannable.getSpanEnd(nq9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = nq9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        na6 na6Var2 = new na6(nq9Var, qq9Var.D, f, y, 0);
                        ca6 b2 = na6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ja6 ja6Var2 = this.J;
                        if (ja6Var2 == null) {
                            ja6Var2 = new ja6(this.T);
                            this.J = ja6Var2;
                        }
                        ja6Var2.a(na6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    om[] omVarArr = (om[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, om.class);
                    if (omVarArr != null && omVarArr.length > 0) {
                        this.Q = omVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            pp9 pp9Var2 = this.R;
            if (pp9Var2 != null) {
                if (e(pp9Var2, n, y)) {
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
                pp9 pp9Var3 = this.R;
                this.R = null;
                pp9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    ld2 ld2Var = qq9Var.E;
                    fd2 fd2Var = qq9Var.F;
                    if (ld2Var != null && fd2Var != null) {
                        fd2Var.I0(ld2Var, pp9Var3.b);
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
                this.M.q = new oq9(this, view5, qq9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((eva) obj2).k(n, y, sqrt, false);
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
                ja6 ja6Var3 = this.J;
                if (ja6Var3 != null) {
                    ja6Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                om omVar = this.Q;
                if (omVar == null) {
                    return false;
                }
                this.Q = null;
                ld2 ld2Var2 = qq9Var.E;
                fd2 fd2Var2 = qq9Var.F;
                if (ld2Var2 != null && fd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    fd2Var2.A1(omVar);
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
                ja6 ja6Var4 = this.J;
                if (ja6Var4 != null) {
                    ja6Var4.e(true);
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
        ta9 ta9Var = new ta9(this, (byte) 17);
        this.K = ta9Var;
        ol.e3(ta9Var, ViewConfiguration.getLongPressTimeout());
    }

    public pq9(qq9 qq9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(qq9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public pq9(qq9 qq9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(qq9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
