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
public final class s2a implements w6c, c3c {
    public static Paint X;
    public final AtomicReference H;
    public yn I;
    public final lj6 J;
    public lj6 K;
    public do6 L;
    public sj6 M;
    public hy9 N;
    public boolean O;
    public y8b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public co T;
    public s1a U;
    public final RectF V;
    public View W;
    public final t2a a;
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

    public s2a(t2a t2aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        q2a[] q2aVarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        q2a[] q2aVarArr2;
        s1a[] s1aVarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        r24[] r24VarArr;
        q2a[] q2aVarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = t2aVar;
        TextPaint textPaint2 = t2aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (j19.B(charSequence)) {
            for (q2a q2aVar : (q2a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), q2a.class)) {
                int i6 = q2aVar.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    q2aVar.a(textPaint3);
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
        CharSequence n = u24.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((co[]) spanned.getSpans(0, spanned.length(), co.class)).length != 0 || ((r24[]) spanned.getSpans(0, spanned.length(), r24.class)).length != 0 || ((s1a[]) spanned.getSpans(0, spanned.length(), s1a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (co coVar : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                    coVar.setPreserveFontMetrics(true);
                }
                for (r24 r24Var : (r24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), r24.class)) {
                    r24Var.e = true;
                }
                for (s1a s1aVar : (s1a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), s1a.class)) {
                    if (s1aVar.a.a.s > 0) {
                        s1aVar.e = true;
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
                    lf0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        co[] coVarArr = (co[]) spannableStringBuilder.getSpans(i7, indexOf, co.class);
                        int length = coVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            co coVar2 = coVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(coVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                coVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (r24 r24Var2 : (r24[]) spannableStringBuilder.getSpans(i7, indexOf, r24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(r24Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                r24Var2.f = i5;
                            }
                        }
                        s1a[] s1aVarArr2 = (s1a[]) spannableStringBuilder.getSpans(i7, indexOf, s1a.class);
                        int length2 = s1aVarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            s1a s1aVar2 = s1aVarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(s1aVar2);
                            s1a[] s1aVarArr3 = s1aVarArr2;
                            if (s1aVar2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                s1aVar2.f = i5;
                            }
                            i10++;
                            s1aVarArr2 = s1aVarArr3;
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
        int d = y3a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            s1a[] s1aVarArr4 = (s1a[]) spanned2.getSpans(0, n.length(), s1a.class);
            if (s1aVarArr4.length > 0) {
                Arrays.sort(s1aVarArr4, new mo(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = s1aVarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        s1a s1aVar3 = s1aVarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(s1aVar3);
                        int spanEnd = spanned2.getSpanEnd(s1aVar3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        s2a s2aVar = s1aVar3.a.a;
                        if (s2aVar.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, s2aVar.b.getText());
                        i11++;
                    } else {
                        this.s = y3a.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (q2a q2aVar2 : (q2a[]) ((Spanned) n).getSpans(0, n.length(), q2a.class)) {
                if ((q2aVar2.b & 15) == 14) {
                    q2aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            q2a[] q2aVarArr4 = (q2a[]) ((Spanned) n).getSpans(0, n.length(), q2a.class);
            int length4 = q2aVarArr4.length;
            for (int i12 = 0; i12 < length4 && (q2aVarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = fi7.t5(n, t2aVar.w, i, f, 0.0f, false, alignment, false);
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
        lj6 lj6Var = null;
        y8b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (q2a q2aVar3 : (q2a[]) spanned3.getSpans(0, spanned3.length(), q2a.class)) {
                int i14 = q2aVar3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(q2aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(q2aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (lj6Var == null) {
                            lj6Var = new lj6(true);
                            i2 = 0;
                            lj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        lj6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -cn.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = cn.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + cn.M(f3);
                        } else {
                            i4 = i2;
                        }
                        lj6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, lj6Var);
                    }
                }
            }
            if (lj6Var != null) {
                lj6Var.n = true;
                this.J = lj6Var;
            }
        }
    }

    public static lf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        s1a[] s1aVarArr;
        s1a s1aVar;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            co[] coVarArr = (co[]) spanned.getSpans(i, i2, co.class);
            r24[] r24VarArr = (r24[]) spanned.getSpans(i, i2, r24.class);
            if (coVarArr.length == 0 && r24VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = coVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                co coVar = coVarArr[i7];
                int spanStart = spanned.getSpanStart(coVar);
                int min = Math.min(i2, spanned.getSpanEnd(coVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, coVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (r24 r24Var : r24VarArr) {
                int spanStart2 = spanned.getSpanStart(r24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(r24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, r24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            s1a[] s1aVarArr2 = (s1a[]) spanned.getSpans(i, i2, s1a.class);
            if (s1aVarArr2.length > 0) {
                s1aVarArr = null;
                for (s1a s1aVar2 : s1aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(s1aVar2);
                    if (s1aVar2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (s1aVarArr == null) {
                            s1aVarArr = new s1a[i5];
                        }
                        s1aVarArr[spanStart3 - i] = s1aVar2;
                    }
                }
            } else {
                s1aVarArr = null;
            }
            if (iArr != null || s1aVarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (s1aVarArr == null) {
                        s1aVar = null;
                    } else {
                        s1aVar = s1aVarArr[i11];
                    }
                    if (s1aVar != null) {
                        q1a q1aVar = s1aVar.a;
                        s2a s2aVar = q1aVar.a;
                        s2a s2aVar2 = q1aVar.a;
                        if (s2aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) s2aVar2.b.getText();
                            lf0 s = s(spanned2, 0, spanned2.length(), s2aVar2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(s1aVar));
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
        t2a t2aVar = this.a;
        boolean D = t2aVar.D();
        TextPaint textPaint = t2aVar.w;
        if (D) {
            i = l8c.Qc;
        } else {
            i = l8c.Pc;
        }
        int u0 = l8c.u0(i, t2aVar.D);
        textPaint.setColor(u0);
        if (t2aVar.D()) {
            i2 = l8c.Sc;
        } else {
            i2 = l8c.Rc;
        }
        textPaint.linkColor = l8c.u0(i2, t2aVar.D);
        lj6 lj6Var = this.J;
        if (lj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(lj6.c());
            }
            X.setColor((t2aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(lj6Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        sj6 sj6Var = this.M;
        if (sj6Var != null && sj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        y8b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        i9b.a(canvas, staticLayout2);
        if (!t2aVar.E()) {
            co.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = t2aVar.V;
        if (f > 0.0f) {
            fi7 fi7Var = t2aVar.b;
            if (!t2aVar.O && (fi7Var == null || !pq7.v1(t2aVar.a).o4.A(fi7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                do6 do6Var = new do6();
                this.L = do6Var;
                do6Var.D = true;
                lj6 lj6Var2 = new lj6(true);
                this.K = lj6Var2;
                lj6Var2.c = true;
                this.L.m(lj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                lj6 lj6Var3 = this.K;
                lj6Var3.n = true;
                lj6Var3.a();
                this.L.l();
            }
            do6 do6Var2 = this.L;
            if (z) {
                if (do6Var2.d() || this.L.c()) {
                    do6 do6Var3 = this.L;
                    do6Var3.b = -1L;
                    do6Var3.c = -1L;
                }
            } else if (!do6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (t2aVar.D()) {
                i3 = l8c.Sc;
            } else {
                i3 = l8c.Rc;
            }
            int u02 = l8c.u0(i3, t2aVar.D);
            this.L.h(l8c.q1(0.05f, u02), l8c.q1(0.15f, u02), l8c.q1(0.1f, u02), l8c.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(s1a s1aVar, float f, float f2) {
        float M = cn.M(8.0f);
        RectF rectF = s1aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            s1a s1aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                s1a[] s1aVarArr = (s1a[]) spanned.getSpans(0, spanned.length(), s1a.class);
                if (s1aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(s1aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(s1aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            s1aVar2 = s1aVarArr[0];
                            break;
                        }
                    }
                }
            }
            if (s1aVar != s1aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        hy9 hy9Var = this.N;
        if (hy9Var != null) {
            cn.r(hy9Var);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s2a.g(android.text.style.CharacterStyle, boolean):void");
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
        View view2 = this.W;
        if (view2 == view && view2 != null) {
            this.W = null;
            co.release((View) null, this.I);
            this.I = null;
            sj6 sj6Var = this.M;
            if (sj6Var != null) {
                sj6Var.c = null;
            }
            s1a[] p = p();
            if (p != null) {
                for (s1a s1aVar : p) {
                    View view3 = this.W;
                    s1aVar.h = null;
                    s1aVar.a.a.h(view3);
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
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.I = co.update(0, view, z, this.I, this.b);
            sj6 sj6Var = this.M;
            if (sj6Var != null) {
                sj6Var.c = this.W;
            }
            s1a[] p = p();
            if (p != null) {
                for (s1a s1aVar : p) {
                    s1aVar.a(this.W);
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
        t2a t2aVar = this.a;
        boolean D = t2aVar.D();
        TextPaint textPaint = t2aVar.w;
        if (D) {
            i2 = l8c.Qc;
        } else {
            i2 = l8c.Pc;
        }
        int u0 = l8c.u0(i2, t2aVar.D);
        textPaint.setColor(u0);
        if (t2aVar.D()) {
            i3 = l8c.Sc;
        } else {
            i3 = l8c.Rc;
        }
        textPaint.linkColor = l8c.u0(i3, t2aVar.D);
        pw7.b(canvas, this.b, i, f, new xg(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, h1a h1aVar) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                h1aVar.a = staticLayout;
                h1aVar.b = spanStart;
                h1aVar.c = spanEnd;
                h1aVar.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final s1a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (s1a[]) spanned.getSpans(0, spanned.length(), s1a.class);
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
        q2a q2aVar;
        q2a q2aVar2;
        int spanEnd;
        q2a q2aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        t2a t2aVar = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.P = null;
            this.Q = null;
            this.T = null;
            this.U = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y8b y8bVar = (y8b) obj;
                if (y8bVar.getBounds().contains(n, y)) {
                    this.P = y8bVar;
                    return true;
                }
            }
            s1a[] p = p();
            if (p != null) {
                for (s1a s1aVar : p) {
                    if (e(s1aVar, n, y)) {
                        q1a q1aVar = s1aVar.a;
                        if (q1aVar.b) {
                            return true;
                        }
                        this.U = s1aVar;
                        this.O = false;
                        q1aVar.m(true);
                        View view = this.W;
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
                        this.Q = clickableSpan;
                        this.R = spannable.getSpanStart(clickableSpan);
                        this.S = spannable.getSpanEnd(this.Q);
                        this.O = false;
                        wj6 wj6Var = new wj6(this.Q, t2aVar.D, f, y, 0);
                        lj6 b = wj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        sj6 sj6Var = this.M;
                        if (sj6Var == null) {
                            sj6Var = new sj6(this.W);
                            this.M = sj6Var;
                        }
                        sj6Var.a(wj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    q2a[] q2aVarArr = (q2a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, q2a.class);
                    if (q2aVarArr != null) {
                        int length = q2aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            q2aVar = q2aVarArr[i3];
                            if (TLObject.hasFlag(q2aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    q2aVar = null;
                    if (q2aVar != null) {
                        int spanStart2 = spannable.getSpanStart(q2aVar);
                        int spanEnd2 = spannable.getSpanEnd(q2aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            q2a[] q2aVarArr2 = (q2a[]) spannable.getSpans(i4, i4, q2a.class);
                            int length2 = q2aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    q2aVar3 = q2aVarArr2[i5];
                                    if (TLObject.hasFlag(q2aVar3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    q2aVar3 = null;
                                    break;
                                }
                            }
                            if (q2aVar3 == null || (spanStart = spannable.getSpanStart(q2aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            q2a[] q2aVarArr3 = (q2a[]) spannable.getSpans(spanEnd2, spanEnd2, q2a.class);
                            int length3 = q2aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    q2aVar2 = q2aVarArr3[i6];
                                    if (TLObject.hasFlag(q2aVar2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    q2aVar2 = null;
                                    break;
                                }
                            }
                            if (q2aVar2 == null || (spanEnd = spannable.getSpanEnd(q2aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = q2aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        wj6 wj6Var2 = new wj6(q2aVar, t2aVar.D, f, y, 0);
                        lj6 b2 = wj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        sj6 sj6Var2 = this.M;
                        if (sj6Var2 == null) {
                            sj6Var2 = new sj6(this.W);
                            this.M = sj6Var2;
                        }
                        sj6Var2.a(wj6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    co[] coVarArr = (co[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, co.class);
                    if (coVarArr != null && coVarArr.length > 0) {
                        this.T = coVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            s1a s1aVar2 = this.U;
            if (s1aVar2 != null) {
                if (e(s1aVar2, n, y)) {
                    return true;
                }
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.U != null) {
                f();
                s1a s1aVar3 = this.U;
                this.U = null;
                s1aVar3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    eg2 eg2Var = t2aVar.E;
                    xf2 xf2Var = t2aVar.F;
                    if (eg2Var != null && xf2Var != null) {
                        xf2Var.I0(eg2Var, s1aVar3.b);
                    }
                    z = false;
                } else {
                    z = false;
                }
                this.O = z;
                return true;
            } else if (this.P != null) {
                float width = staticLayout.getWidth();
                float height = staticLayout.getHeight();
                float sqrt = (float) Math.sqrt((height * height) + (width * width));
                View view5 = this.W;
                this.P.q = new r2a(this, view5, t2aVar);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((y8b) obj2).j(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.P = null;
                return true;
            } else if (this.Q != null) {
                f();
                if (!this.O) {
                    g(this.Q, false);
                }
                sj6 sj6Var3 = this.M;
                if (sj6Var3 != null) {
                    sj6Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                co coVar = this.T;
                if (coVar == null) {
                    return false;
                }
                this.T = null;
                eg2 eg2Var2 = t2aVar.E;
                xf2 xf2Var2 = t2aVar.F;
                if (eg2Var2 != null && xf2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    xf2Var2.y1(coVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.P = null;
            this.T = null;
            if (this.U != null) {
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
            }
            if (this.Q != null) {
                f();
                sj6 sj6Var4 = this.M;
                if (sj6Var4 != null) {
                    sj6Var4.e(true);
                }
                this.Q = null;
                this.O = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        f();
        hy9 hy9Var = new hy9(this, (byte) 6);
        this.N = hy9Var;
        cn.h3(hy9Var, ViewConfiguration.getLongPressTimeout());
    }

    public s2a(t2a t2aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(t2aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public s2a(t2a t2aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(t2aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
