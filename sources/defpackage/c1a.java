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
public final class c1a implements u4c, b1c {
    public static Paint X;
    public final AtomicReference H;
    public ym I;
    public final ci6 J;
    public ci6 K;
    public um6 L;
    public ji6 M;
    public w0a N;
    public boolean O;
    public b7b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public cn T;
    public b0a U;
    public final RectF V;
    public View W;
    public final d1a a;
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

    public c1a(d1a d1aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        a1a[] a1aVarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        a1a[] a1aVarArr2;
        b0a[] b0aVarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        j14[] j14VarArr;
        a1a[] a1aVarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = d1aVar;
        TextPaint textPaint2 = d1aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (wz8.B(charSequence)) {
            for (a1a a1aVar : (a1a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), a1a.class)) {
                int i6 = a1aVar.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    a1aVar.a(textPaint3);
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
        CharSequence n = m14.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((cn[]) spanned.getSpans(0, spanned.length(), cn.class)).length != 0 || ((j14[]) spanned.getSpans(0, spanned.length(), j14.class)).length != 0 || ((b0a[]) spanned.getSpans(0, spanned.length(), b0a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (cn cnVar : (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class)) {
                    cnVar.setPreserveFontMetrics(true);
                }
                for (j14 j14Var : (j14[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j14.class)) {
                    j14Var.e = true;
                }
                for (b0a b0aVar : (b0a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), b0a.class)) {
                    if (b0aVar.a.a.s > 0) {
                        b0aVar.e = true;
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
                    le0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(i7, indexOf, cn.class);
                        int length = cnVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            cn cnVar2 = cnVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(cnVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                cnVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (j14 j14Var2 : (j14[]) spannableStringBuilder.getSpans(i7, indexOf, j14.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(j14Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                j14Var2.f = i5;
                            }
                        }
                        b0a[] b0aVarArr2 = (b0a[]) spannableStringBuilder.getSpans(i7, indexOf, b0a.class);
                        int length2 = b0aVarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            b0a b0aVar2 = b0aVarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(b0aVar2);
                            b0a[] b0aVarArr3 = b0aVarArr2;
                            if (b0aVar2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                b0aVar2.f = i5;
                            }
                            i10++;
                            b0aVarArr2 = b0aVarArr3;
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
        int d = i2a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            b0a[] b0aVarArr4 = (b0a[]) spanned2.getSpans(0, n.length(), b0a.class);
            if (b0aVarArr4.length > 0) {
                Arrays.sort(b0aVarArr4, new ln(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = b0aVarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        b0a b0aVar3 = b0aVarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(b0aVar3);
                        int spanEnd = spanned2.getSpanEnd(b0aVar3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        c1a c1aVar = b0aVar3.a.a;
                        if (c1aVar.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, c1aVar.b.getText());
                        i11++;
                    } else {
                        this.s = i2a.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (a1a a1aVar2 : (a1a[]) ((Spanned) n).getSpans(0, n.length(), a1a.class)) {
                if ((a1aVar2.b & 15) == 14) {
                    a1aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            a1a[] a1aVarArr4 = (a1a[]) ((Spanned) n).getSpans(0, n.length(), a1a.class);
            int length4 = a1aVarArr4.length;
            for (int i12 = 0; i12 < length4 && (a1aVarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = ug7.m5(n, d1aVar.w, i, f, 0.0f, false, alignment, false);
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
        ci6 ci6Var = null;
        b7b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (a1a a1aVar3 : (a1a[]) spanned3.getSpans(0, spanned3.length(), a1a.class)) {
                int i14 = a1aVar3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(a1aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(a1aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ci6Var == null) {
                            ci6Var = new ci6(true);
                            i2 = 0;
                            ci6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ci6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -cm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = cm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + cm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        ci6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ci6Var);
                    }
                }
            }
            if (ci6Var != null) {
                ci6Var.n = true;
                this.J = ci6Var;
            }
        }
    }

    public static le0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        b0a[] b0aVarArr;
        b0a b0aVar;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            cn[] cnVarArr = (cn[]) spanned.getSpans(i, i2, cn.class);
            j14[] j14VarArr = (j14[]) spanned.getSpans(i, i2, j14.class);
            if (cnVarArr.length == 0 && j14VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = cnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                cn cnVar = cnVarArr[i7];
                int spanStart = spanned.getSpanStart(cnVar);
                int min = Math.min(i2, spanned.getSpanEnd(cnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, cnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (j14 j14Var : j14VarArr) {
                int spanStart2 = spanned.getSpanStart(j14Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(j14Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, j14Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            b0a[] b0aVarArr2 = (b0a[]) spanned.getSpans(i, i2, b0a.class);
            if (b0aVarArr2.length > 0) {
                b0aVarArr = null;
                for (b0a b0aVar2 : b0aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(b0aVar2);
                    if (b0aVar2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (b0aVarArr == null) {
                            b0aVarArr = new b0a[i5];
                        }
                        b0aVarArr[spanStart3 - i] = b0aVar2;
                    }
                }
            } else {
                b0aVarArr = null;
            }
            if (iArr != null || b0aVarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (b0aVarArr == null) {
                        b0aVar = null;
                    } else {
                        b0aVar = b0aVarArr[i11];
                    }
                    if (b0aVar != null) {
                        zz9 zz9Var = b0aVar.a;
                        c1a c1aVar = zz9Var.a;
                        c1a c1aVar2 = zz9Var.a;
                        if (c1aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) c1aVar2.b.getText();
                            le0 s = s(spanned2, 0, spanned2.length(), c1aVar2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(b0aVar));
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
        d1a d1aVar = this.a;
        boolean D = d1aVar.D();
        TextPaint textPaint = d1aVar.w;
        if (D) {
            i = j6c.Qc;
        } else {
            i = j6c.Pc;
        }
        int u0 = j6c.u0(i, d1aVar.D);
        textPaint.setColor(u0);
        if (d1aVar.D()) {
            i2 = j6c.Sc;
        } else {
            i2 = j6c.Rc;
        }
        textPaint.linkColor = j6c.u0(i2, d1aVar.D);
        ci6 ci6Var = this.J;
        if (ci6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ci6.c());
            }
            X.setColor((d1aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(ci6Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        ji6 ji6Var = this.M;
        if (ji6Var != null && ji6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        b7b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        l7b.a(canvas, staticLayout2);
        if (!d1aVar.E()) {
            cn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = d1aVar.V;
        if (f > 0.0f) {
            ug7 ug7Var = d1aVar.b;
            if (!d1aVar.O && (ug7Var == null || !ep7.s1(d1aVar.a).o4.A(ug7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                um6 um6Var = new um6();
                this.L = um6Var;
                um6Var.D = true;
                ci6 ci6Var2 = new ci6(true);
                this.K = ci6Var2;
                ci6Var2.c = true;
                this.L.m(ci6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ci6 ci6Var3 = this.K;
                ci6Var3.n = true;
                ci6Var3.a();
                this.L.l();
            }
            um6 um6Var2 = this.L;
            if (z) {
                if (um6Var2.d() || this.L.c()) {
                    um6 um6Var3 = this.L;
                    um6Var3.b = -1L;
                    um6Var3.c = -1L;
                }
            } else if (!um6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (d1aVar.D()) {
                i3 = j6c.Sc;
            } else {
                i3 = j6c.Rc;
            }
            int u02 = j6c.u0(i3, d1aVar.D);
            this.L.h(j6c.p1(0.05f, u02), j6c.p1(0.15f, u02), j6c.p1(0.1f, u02), j6c.p1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(b0a b0aVar, float f, float f2) {
        float M = cm.M(8.0f);
        RectF rectF = b0aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            b0a b0aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                b0a[] b0aVarArr = (b0a[]) spanned.getSpans(0, spanned.length(), b0a.class);
                if (b0aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(b0aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(b0aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            b0aVar2 = b0aVarArr[0];
                            break;
                        }
                    }
                }
            }
            if (b0aVar != b0aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        w0a w0aVar = this.N;
        if (w0aVar != null) {
            cm.r(w0aVar);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1a.g(android.text.style.CharacterStyle, boolean):void");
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
            cn.release((View) null, this.I);
            this.I = null;
            ji6 ji6Var = this.M;
            if (ji6Var != null) {
                ji6Var.c = null;
            }
            b0a[] p = p();
            if (p != null) {
                for (b0a b0aVar : p) {
                    View view3 = this.W;
                    b0aVar.h = null;
                    b0aVar.a.a.h(view3);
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
            this.I = cn.update(0, view, z, this.I, this.b);
            ji6 ji6Var = this.M;
            if (ji6Var != null) {
                ji6Var.c = this.W;
            }
            b0a[] p = p();
            if (p != null) {
                for (b0a b0aVar : p) {
                    b0aVar.a(this.W);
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
        d1a d1aVar = this.a;
        boolean D = d1aVar.D();
        TextPaint textPaint = d1aVar.w;
        if (D) {
            i2 = j6c.Qc;
        } else {
            i2 = j6c.Pc;
        }
        int u0 = j6c.u0(i2, d1aVar.D);
        textPaint.setColor(u0);
        if (d1aVar.D()) {
            i3 = j6c.Sc;
        } else {
            i3 = j6c.Rc;
        }
        textPaint.linkColor = j6c.u0(i3, d1aVar.D);
        ev7.b(canvas, this.b, i, f, new xf(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, qz9 qz9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                qz9Var.a = staticLayout;
                qz9Var.b = spanStart;
                qz9Var.c = spanEnd;
                qz9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final b0a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (b0a[]) spanned.getSpans(0, spanned.length(), b0a.class);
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
        a1a a1aVar;
        a1a a1aVar2;
        int spanEnd;
        a1a a1aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        d1a d1aVar = this.a;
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
                b7b b7bVar = (b7b) obj;
                if (b7bVar.getBounds().contains(n, y)) {
                    this.P = b7bVar;
                    return true;
                }
            }
            b0a[] p = p();
            if (p != null) {
                for (b0a b0aVar : p) {
                    if (e(b0aVar, n, y)) {
                        zz9 zz9Var = b0aVar.a;
                        if (zz9Var.b) {
                            return true;
                        }
                        this.U = b0aVar;
                        this.O = false;
                        zz9Var.m(true);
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
                        ni6 ni6Var = new ni6(this.Q, d1aVar.D, f, y, 0);
                        ci6 b = ni6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        ji6 ji6Var = this.M;
                        if (ji6Var == null) {
                            ji6Var = new ji6(this.W);
                            this.M = ji6Var;
                        }
                        ji6Var.a(ni6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    a1a[] a1aVarArr = (a1a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a1a.class);
                    if (a1aVarArr != null) {
                        int length = a1aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            a1aVar = a1aVarArr[i3];
                            if (TLObject.hasFlag(a1aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    a1aVar = null;
                    if (a1aVar != null) {
                        int spanStart2 = spannable.getSpanStart(a1aVar);
                        int spanEnd2 = spannable.getSpanEnd(a1aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            a1a[] a1aVarArr2 = (a1a[]) spannable.getSpans(i4, i4, a1a.class);
                            int length2 = a1aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    a1aVar3 = a1aVarArr2[i5];
                                    if (TLObject.hasFlag(a1aVar3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    a1aVar3 = null;
                                    break;
                                }
                            }
                            if (a1aVar3 == null || (spanStart = spannable.getSpanStart(a1aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            a1a[] a1aVarArr3 = (a1a[]) spannable.getSpans(spanEnd2, spanEnd2, a1a.class);
                            int length3 = a1aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    a1aVar2 = a1aVarArr3[i6];
                                    if (TLObject.hasFlag(a1aVar2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    a1aVar2 = null;
                                    break;
                                }
                            }
                            if (a1aVar2 == null || (spanEnd = spannable.getSpanEnd(a1aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = a1aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ni6 ni6Var2 = new ni6(a1aVar, d1aVar.D, f, y, 0);
                        ci6 b2 = ni6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ji6 ji6Var2 = this.M;
                        if (ji6Var2 == null) {
                            ji6Var2 = new ji6(this.W);
                            this.M = ji6Var2;
                        }
                        ji6Var2.a(ni6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    cn[] cnVarArr = (cn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cn.class);
                    if (cnVarArr != null && cnVarArr.length > 0) {
                        this.T = cnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            b0a b0aVar2 = this.U;
            if (b0aVar2 != null) {
                if (e(b0aVar2, n, y)) {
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
                b0a b0aVar3 = this.U;
                this.U = null;
                b0aVar3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    bf2 bf2Var = d1aVar.E;
                    ve2 ve2Var = d1aVar.F;
                    if (bf2Var != null && ve2Var != null) {
                        ve2Var.I0(bf2Var, b0aVar3.b);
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
                this.P.q = new b1a(this, view5, d1aVar);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((b7b) obj2).j(n, y, sqrt, false);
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
                ji6 ji6Var3 = this.M;
                if (ji6Var3 != null) {
                    ji6Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                cn cnVar = this.T;
                if (cnVar == null) {
                    return false;
                }
                this.T = null;
                bf2 bf2Var2 = d1aVar.E;
                ve2 ve2Var2 = d1aVar.F;
                if (bf2Var2 != null && ve2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    ve2Var2.z1(cnVar);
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
                ji6 ji6Var4 = this.M;
                if (ji6Var4 != null) {
                    ji6Var4.e(true);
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
        w0a w0aVar = new w0a(this, (byte) 1);
        this.N = w0aVar;
        cm.g3(w0aVar, ViewConfiguration.getLongPressTimeout());
    }

    public c1a(d1a d1aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(d1aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public c1a(d1a d1aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(d1aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
