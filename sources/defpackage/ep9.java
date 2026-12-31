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
public final class ep9 implements kte, ype {
    public static Paint X;
    public final AtomicReference H;
    public ln I;
    public final q96 J;
    public q96 K;
    public ge6 L;
    public x96 M;
    public jj9 N;
    public boolean O;
    public ssa P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public pn T;
    public eo9 U;
    public final RectF V;
    public View W;
    public final fp9 a;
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

    public ep9(fp9 fp9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        cp9[] cp9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        cp9[] cp9VarArr2;
        eo9[] eo9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        tx3[] tx3VarArr;
        cp9[] cp9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = fp9Var;
        TextPaint textPaint2 = fp9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (qp8.B(charSequence)) {
            for (cp9 cp9Var : (cp9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cp9.class)) {
                int i6 = cp9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    cp9Var.a(textPaint3);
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
        CharSequence n = wx3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pn[]) spanned.getSpans(0, spanned.length(), pn.class)).length != 0 || ((tx3[]) spanned.getSpans(0, spanned.length(), tx3.class)).length != 0 || ((eo9[]) spanned.getSpans(0, spanned.length(), eo9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pn pnVar : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                    pnVar.setPreserveFontMetrics(true);
                }
                for (tx3 tx3Var : (tx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tx3.class)) {
                    tx3Var.e = true;
                }
                for (eo9 eo9Var : (eo9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), eo9.class)) {
                    if (eo9Var.a.a.s > 0) {
                        eo9Var.e = true;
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
                        pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(i7, indexOf, pn.class);
                        int length = pnVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            pn pnVar2 = pnVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(pnVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                pnVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (tx3 tx3Var2 : (tx3[]) spannableStringBuilder.getSpans(i7, indexOf, tx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(tx3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                tx3Var2.f = i5;
                            }
                        }
                        eo9[] eo9VarArr2 = (eo9[]) spannableStringBuilder.getSpans(i7, indexOf, eo9.class);
                        int length2 = eo9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            eo9 eo9Var2 = eo9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(eo9Var2);
                            eo9[] eo9VarArr3 = eo9VarArr2;
                            if (eo9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                eo9Var2.f = i5;
                            }
                            i10++;
                            eo9VarArr2 = eo9VarArr3;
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
        int d = eq9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            eo9[] eo9VarArr4 = (eo9[]) spanned2.getSpans(0, n.length(), eo9.class);
            if (eo9VarArr4.length > 0) {
                Arrays.sort(eo9VarArr4, new yn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = eo9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        eo9 eo9Var3 = eo9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(eo9Var3);
                        int spanEnd = spanned2.getSpanEnd(eo9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        ep9 ep9Var = eo9Var3.a.a;
                        if (ep9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, ep9Var.b.getText());
                        i11++;
                    } else {
                        this.s = eq9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (cp9 cp9Var2 : (cp9[]) ((Spanned) n).getSpans(0, n.length(), cp9.class)) {
                if ((cp9Var2.b & 15) == 14) {
                    cp9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            cp9[] cp9VarArr4 = (cp9[]) ((Spanned) n).getSpans(0, n.length(), cp9.class);
            int length4 = cp9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (cp9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = z77.v5(n, fp9Var.w, i, f, 0.0f, false, alignment, false);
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
        q96 q96Var = null;
        ssa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (cp9 cp9Var3 : (cp9[]) spanned3.getSpans(0, spanned3.length(), cp9.class)) {
                int i14 = cp9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(cp9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(cp9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (q96Var == null) {
                            q96Var = new q96(true);
                            i2 = 0;
                            q96Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        q96Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -pm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = pm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + pm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        q96Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, q96Var);
                    }
                }
            }
            if (q96Var != null) {
                q96Var.n = true;
                this.J = q96Var;
            }
        }
    }

    public static le0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        eo9[] eo9VarArr;
        eo9 eo9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, i2, pn.class);
            tx3[] tx3VarArr = (tx3[]) spanned.getSpans(i, i2, tx3.class);
            if (pnVarArr.length == 0 && tx3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = pnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                pn pnVar = pnVarArr[i7];
                int spanStart = spanned.getSpanStart(pnVar);
                int min = Math.min(i2, spanned.getSpanEnd(pnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, pnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (tx3 tx3Var : tx3VarArr) {
                int spanStart2 = spanned.getSpanStart(tx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(tx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, tx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            eo9[] eo9VarArr2 = (eo9[]) spanned.getSpans(i, i2, eo9.class);
            if (eo9VarArr2.length > 0) {
                eo9VarArr = null;
                for (eo9 eo9Var2 : eo9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(eo9Var2);
                    if (eo9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (eo9VarArr == null) {
                            eo9VarArr = new eo9[i5];
                        }
                        eo9VarArr[spanStart3 - i] = eo9Var2;
                    }
                }
            } else {
                eo9VarArr = null;
            }
            if (iArr != null || eo9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (eo9VarArr == null) {
                        eo9Var = null;
                    } else {
                        eo9Var = eo9VarArr[i11];
                    }
                    if (eo9Var != null) {
                        co9 co9Var = eo9Var.a;
                        ep9 ep9Var = co9Var.a;
                        ep9 ep9Var2 = co9Var.a;
                        if (ep9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) ep9Var2.b.getText();
                            le0 s = s(spanned2, 0, spanned2.length(), ep9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(eo9Var));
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
        fp9 fp9Var = this.a;
        boolean D = fp9Var.D();
        TextPaint textPaint = fp9Var.w;
        if (D) {
            i = ave.Qc;
        } else {
            i = ave.Pc;
        }
        int u0 = ave.u0(i, fp9Var.D);
        textPaint.setColor(u0);
        if (fp9Var.D()) {
            i2 = ave.Sc;
        } else {
            i2 = ave.Rc;
        }
        textPaint.linkColor = ave.u0(i2, fp9Var.D);
        q96 q96Var = this.J;
        if (q96Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(q96.c());
            }
            X.setColor((fp9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(q96Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        x96 x96Var = this.M;
        if (x96Var != null && x96Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        ssa.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        cta.a(canvas, staticLayout2);
        if (!fp9Var.E()) {
            pn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = fp9Var.V;
        if (f > 0.0f) {
            z77 z77Var = fp9Var.b;
            if (!fp9Var.O && (z77Var == null || !gg7.w1(fp9Var.a).o4.E(z77Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                ge6 ge6Var = new ge6();
                this.L = ge6Var;
                ge6Var.D = true;
                q96 q96Var2 = new q96(true);
                this.K = q96Var2;
                q96Var2.c = true;
                this.L.l(q96Var2);
                this.L.j(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                q96 q96Var3 = this.K;
                q96Var3.n = true;
                q96Var3.a();
                this.L.k();
            }
            ge6 ge6Var2 = this.L;
            if (z) {
                if (ge6Var2.d() || this.L.c()) {
                    ge6 ge6Var3 = this.L;
                    ge6Var3.b = -1L;
                    ge6Var3.c = -1L;
                }
            } else if (!ge6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (fp9Var.D()) {
                i3 = ave.Sc;
            } else {
                i3 = ave.Rc;
            }
            int u02 = ave.u0(i3, fp9Var.D);
            this.L.g(ave.q1(0.05f, u02), ave.q1(0.15f, u02), ave.q1(0.1f, u02), ave.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(eo9 eo9Var, float f, float f2) {
        float M = pm.M(8.0f);
        RectF rectF = eo9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            eo9 eo9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                eo9[] eo9VarArr = (eo9[]) spanned.getSpans(0, spanned.length(), eo9.class);
                if (eo9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(eo9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(eo9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            eo9Var2 = eo9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (eo9Var != eo9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        jj9 jj9Var = this.N;
        if (jj9Var != null) {
            pm.r(jj9Var);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep9.g(android.text.style.CharacterStyle, boolean):void");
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
            pn.release((View) null, this.I);
            this.I = null;
            x96 x96Var = this.M;
            if (x96Var != null) {
                x96Var.c = null;
            }
            eo9[] p = p();
            if (p != null) {
                for (eo9 eo9Var : p) {
                    View view3 = this.W;
                    eo9Var.h = null;
                    eo9Var.a.a.h(view3);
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
            this.I = pn.update(0, view, z, this.I, this.b);
            x96 x96Var = this.M;
            if (x96Var != null) {
                x96Var.c = this.W;
            }
            eo9[] p = p();
            if (p != null) {
                for (eo9 eo9Var : p) {
                    eo9Var.a(this.W);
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
        fp9 fp9Var = this.a;
        boolean D = fp9Var.D();
        TextPaint textPaint = fp9Var.w;
        if (D) {
            i2 = ave.Qc;
        } else {
            i2 = ave.Pc;
        }
        int u0 = ave.u0(i2, fp9Var.D);
        textPaint.setColor(u0);
        if (fp9Var.D()) {
            i3 = ave.Sc;
        } else {
            i3 = ave.Rc;
        }
        textPaint.linkColor = ave.u0(i3, fp9Var.D);
        gm7.b(canvas, this.b, i, f, new ug(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, un9 un9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                un9Var.a = staticLayout;
                un9Var.b = spanStart;
                un9Var.c = spanEnd;
                un9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final eo9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (eo9[]) spanned.getSpans(0, spanned.length(), eo9.class);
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
        cp9 cp9Var;
        cp9 cp9Var2;
        int spanEnd;
        cp9 cp9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        fp9 fp9Var = this.a;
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
                ssa ssaVar = (ssa) obj;
                if (ssaVar.getBounds().contains(n, y)) {
                    this.P = ssaVar;
                    return true;
                }
            }
            eo9[] p = p();
            if (p != null) {
                for (eo9 eo9Var : p) {
                    if (e(eo9Var, n, y)) {
                        co9 co9Var = eo9Var.a;
                        if (co9Var.b) {
                            return true;
                        }
                        this.U = eo9Var;
                        this.O = false;
                        co9Var.m(true);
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
                        ba6 ba6Var = new ba6(this.Q, fp9Var.D, f, y, 0);
                        q96 b = ba6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        x96 x96Var = this.M;
                        if (x96Var == null) {
                            x96Var = new x96(this.W);
                            this.M = x96Var;
                        }
                        x96Var.a(ba6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    cp9[] cp9VarArr = (cp9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cp9.class);
                    if (cp9VarArr != null) {
                        int length = cp9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            cp9Var = cp9VarArr[i3];
                            if (TLObject.hasFlag(cp9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    cp9Var = null;
                    if (cp9Var != null) {
                        int spanStart2 = spannable.getSpanStart(cp9Var);
                        int spanEnd2 = spannable.getSpanEnd(cp9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            cp9[] cp9VarArr2 = (cp9[]) spannable.getSpans(i4, i4, cp9.class);
                            int length2 = cp9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    cp9Var3 = cp9VarArr2[i5];
                                    if (TLObject.hasFlag(cp9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    cp9Var3 = null;
                                    break;
                                }
                            }
                            if (cp9Var3 == null || (spanStart = spannable.getSpanStart(cp9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            cp9[] cp9VarArr3 = (cp9[]) spannable.getSpans(spanEnd2, spanEnd2, cp9.class);
                            int length3 = cp9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    cp9Var2 = cp9VarArr3[i6];
                                    if (TLObject.hasFlag(cp9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    cp9Var2 = null;
                                    break;
                                }
                            }
                            if (cp9Var2 == null || (spanEnd = spannable.getSpanEnd(cp9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = cp9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ba6 ba6Var2 = new ba6(cp9Var, fp9Var.D, f, y, 0);
                        q96 b2 = ba6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        x96 x96Var2 = this.M;
                        if (x96Var2 == null) {
                            x96Var2 = new x96(this.W);
                            this.M = x96Var2;
                        }
                        x96Var2.a(ba6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    pn[] pnVarArr = (pn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pn.class);
                    if (pnVarArr != null && pnVarArr.length > 0) {
                        this.T = pnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            eo9 eo9Var2 = this.U;
            if (eo9Var2 != null) {
                if (e(eo9Var2, n, y)) {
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
                eo9 eo9Var3 = this.U;
                this.U = null;
                eo9Var3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    hc2 hc2Var = fp9Var.E;
                    ac2 ac2Var = fp9Var.F;
                    if (hc2Var != null && ac2Var != null) {
                        ac2Var.L0(hc2Var, eo9Var3.b);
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
                this.P.q = new dp9(this, view5, fp9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((ssa) obj2).j(n, y, sqrt, false);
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
                x96 x96Var3 = this.M;
                if (x96Var3 != null) {
                    x96Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                pn pnVar = this.T;
                if (pnVar == null) {
                    return false;
                }
                this.T = null;
                hc2 hc2Var2 = fp9Var.E;
                ac2 ac2Var2 = fp9Var.F;
                if (hc2Var2 != null && ac2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    ac2Var2.F1(pnVar);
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
                x96 x96Var4 = this.M;
                if (x96Var4 != null) {
                    x96Var4.e(true);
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
        jj9 jj9Var = new jj9(this, (byte) 8);
        this.N = jj9Var;
        pm.i3(jj9Var, ViewConfiguration.getLongPressTimeout());
    }

    public ep9(fp9 fp9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(fp9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public ep9(fp9 fp9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(fp9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
