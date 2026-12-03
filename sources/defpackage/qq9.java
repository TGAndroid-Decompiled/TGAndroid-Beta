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
public final class qq9 implements jsb, oob {
    public static Paint U;
    public final AtomicReference E;
    public lm F;
    public final ea6 G;
    public ea6 H;
    public we6 I;
    public la6 J;
    public n99 K;
    public boolean L;
    public fva M;
    public CharacterStyle N;
    public int O;
    public int P;
    public pm Q;
    public qp9 R;
    public final RectF S;
    public View T;
    public final rq9 a;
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

    public qq9(rq9 rq9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        oq9[] oq9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        oq9[] oq9VarArr2;
        qp9[] qp9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        qx3[] qx3VarArr;
        oq9[] oq9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = rq9Var;
        TextPaint textPaint2 = rq9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (op8.A(charSequence)) {
            for (oq9 oq9Var : (oq9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), oq9.class)) {
                int i6 = oq9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    oq9Var.a(textPaint3);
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
        CharSequence n = tx3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pm[]) spanned.getSpans(0, spanned.length(), pm.class)).length != 0 || ((qx3[]) spanned.getSpans(0, spanned.length(), qx3.class)).length != 0 || ((qp9[]) spanned.getSpans(0, spanned.length(), qp9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pm pmVar : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                    pmVar.setPreserveFontMetrics(true);
                }
                for (qx3 qx3Var : (qx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qx3.class)) {
                    qx3Var.e = true;
                }
                for (qp9 qp9Var : (qp9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qp9.class)) {
                    if (qp9Var.a.a.s > 0) {
                        qp9Var.e = true;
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
                        for (qx3 qx3Var2 : (qx3[]) spannableStringBuilder.getSpans(i7, indexOf, qx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(qx3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                qx3Var2.f = i5;
                            }
                        }
                        qp9[] qp9VarArr2 = (qp9[]) spannableStringBuilder.getSpans(i7, indexOf, qp9.class);
                        int length2 = qp9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            qp9 qp9Var2 = qp9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(qp9Var2);
                            qp9[] qp9VarArr3 = qp9VarArr2;
                            if (qp9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                qp9Var2.f = i5;
                            }
                            i10++;
                            qp9VarArr2 = qp9VarArr3;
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
        int d = wr9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            qp9[] qp9VarArr4 = (qp9[]) spanned2.getSpans(0, n.length(), qp9.class);
            if (qp9VarArr4.length > 0) {
                Arrays.sort(qp9VarArr4, new ym(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = qp9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        qp9 qp9Var3 = qp9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(qp9Var3);
                        int spanEnd = spanned2.getSpanEnd(qp9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        qq9 qq9Var = qp9Var3.a.a;
                        if (qq9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, qq9Var.b.getText());
                        i11++;
                    } else {
                        this.s = wr9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (oq9 oq9Var2 : (oq9[]) ((Spanned) n).getSpans(0, n.length(), oq9.class)) {
                if ((oq9Var2.b & 15) == 14) {
                    oq9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            oq9[] oq9VarArr4 = (oq9[]) ((Spanned) n).getSpans(0, n.length(), oq9.class);
            int length4 = oq9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (oq9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = u87.g5(n, rq9Var.w, i, f, 0.0f, false, alignment, false);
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
        ea6 ea6Var = null;
        fva.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (oq9 oq9Var3 : (oq9[]) spanned3.getSpans(0, spanned3.length(), oq9.class)) {
                int i14 = oq9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(oq9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(oq9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ea6Var == null) {
                            ea6Var = new ea6(true);
                            i2 = 0;
                            ea6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ea6Var.d(this.b, spanStart5, 0.0f);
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
                        ea6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ea6Var);
                    }
                }
            }
            if (ea6Var != null) {
                ea6Var.n = true;
                this.G = ea6Var;
            }
        }
    }

    public static pd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        qp9[] qp9VarArr;
        qp9 qp9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            pm[] pmVarArr = (pm[]) spanned.getSpans(i, i2, pm.class);
            qx3[] qx3VarArr = (qx3[]) spanned.getSpans(i, i2, qx3.class);
            if (pmVarArr.length == 0 && qx3VarArr.length == 0) {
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
            for (qx3 qx3Var : qx3VarArr) {
                int spanStart2 = spanned.getSpanStart(qx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(qx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, qx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            qp9[] qp9VarArr2 = (qp9[]) spanned.getSpans(i, i2, qp9.class);
            if (qp9VarArr2.length > 0) {
                qp9VarArr = null;
                for (qp9 qp9Var2 : qp9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(qp9Var2);
                    if (qp9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (qp9VarArr == null) {
                            qp9VarArr = new qp9[i5];
                        }
                        qp9VarArr[spanStart3 - i] = qp9Var2;
                    }
                }
            } else {
                qp9VarArr = null;
            }
            if (iArr != null || qp9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (qp9VarArr == null) {
                        qp9Var = null;
                    } else {
                        qp9Var = qp9VarArr[i11];
                    }
                    if (qp9Var != null) {
                        op9 op9Var = qp9Var.a;
                        qq9 qq9Var = op9Var.a;
                        qq9 qq9Var2 = op9Var.a;
                        if (qq9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) qq9Var2.b.getText();
                            pd0 s = s(spanned2, 0, spanned2.length(), qq9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(qp9Var));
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
        rq9 rq9Var = this.a;
        boolean D = rq9Var.D();
        TextPaint textPaint = rq9Var.w;
        if (D) {
            i = wtb.Wc;
        } else {
            i = wtb.Vc;
        }
        int v0 = wtb.v0(i, rq9Var.D);
        textPaint.setColor(v0);
        if (rq9Var.D()) {
            i2 = wtb.Yc;
        } else {
            i2 = wtb.Xc;
        }
        textPaint.linkColor = wtb.v0(i2, rq9Var.D);
        ea6 ea6Var = this.G;
        if (ea6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(ea6.c());
            }
            U.setColor((rq9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ea6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        la6 la6Var = this.J;
        if (la6Var != null && la6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        fva.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        pva.a(canvas, staticLayout2);
        if (!rq9Var.E()) {
            pm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = rq9Var.V;
        if (f > 0.0f) {
            u87 u87Var = rq9Var.b;
            if (!rq9Var.O && (u87Var == null || !ah7.s1(rq9Var.a).l4.z(u87Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                we6 we6Var = new we6();
                this.I = we6Var;
                we6Var.D = true;
                ea6 ea6Var2 = new ea6(true);
                this.H = ea6Var2;
                ea6Var2.c = true;
                this.I.l(ea6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                ea6 ea6Var3 = this.H;
                ea6Var3.n = true;
                ea6Var3.a();
                this.I.k();
            }
            we6 we6Var2 = this.I;
            if (z) {
                if (we6Var2.d() || this.I.c()) {
                    we6 we6Var3 = this.I;
                    we6Var3.b = -1L;
                    we6Var3.c = -1L;
                }
            } else if (!we6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (rq9Var.D()) {
                i3 = wtb.Yc;
            } else {
                i3 = wtb.Xc;
            }
            int v02 = wtb.v0(i3, rq9Var.D);
            this.I.g(wtb.p1(0.05f, v02), wtb.p1(0.15f, v02), wtb.p1(0.1f, v02), wtb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(qp9 qp9Var, float f, float f2) {
        float M = pl.M(8.0f);
        RectF rectF = qp9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            qp9 qp9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                qp9[] qp9VarArr = (qp9[]) spanned.getSpans(0, spanned.length(), qp9.class);
                if (qp9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(qp9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(qp9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            qp9Var2 = qp9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (qp9Var != qp9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        n99 n99Var = this.K;
        if (n99Var != null) {
            pl.r(n99Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.g(android.text.style.CharacterStyle, boolean):void");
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
            la6 la6Var = this.J;
            if (la6Var != null) {
                la6Var.c = null;
            }
            qp9[] p = p();
            if (p != null) {
                for (qp9 qp9Var : p) {
                    View view3 = this.T;
                    qp9Var.h = null;
                    qp9Var.a.a.h(view3);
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
            la6 la6Var = this.J;
            if (la6Var != null) {
                la6Var.c = this.T;
            }
            qp9[] p = p();
            if (p != null) {
                for (qp9 qp9Var : p) {
                    qp9Var.a(this.T);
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
        rq9 rq9Var = this.a;
        boolean D = rq9Var.D();
        TextPaint textPaint = rq9Var.w;
        if (D) {
            i2 = wtb.Wc;
        } else {
            i2 = wtb.Vc;
        }
        int v0 = wtb.v0(i2, rq9Var.D);
        textPaint.setColor(v0);
        if (rq9Var.D()) {
            i3 = wtb.Yc;
        } else {
            i3 = wtb.Xc;
        }
        textPaint.linkColor = wtb.v0(i3, rq9Var.D);
        wm7.b(canvas, this.b, i, f, new kf(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, fp9 fp9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                fp9Var.a = staticLayout;
                fp9Var.b = spanStart;
                fp9Var.c = spanEnd;
                fp9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final qp9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (qp9[]) spanned.getSpans(0, spanned.length(), qp9.class);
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
        oq9 oq9Var;
        oq9 oq9Var2;
        int spanEnd;
        oq9 oq9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        rq9 rq9Var = this.a;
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
                fva fvaVar = (fva) obj;
                if (fvaVar.getBounds().contains(n, y)) {
                    this.M = fvaVar;
                    return true;
                }
            }
            qp9[] p = p();
            if (p != null) {
                for (qp9 qp9Var : p) {
                    if (e(qp9Var, n, y)) {
                        op9 op9Var = qp9Var.a;
                        if (op9Var.b) {
                            return true;
                        }
                        this.R = qp9Var;
                        this.L = false;
                        op9Var.m(true);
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
                        pa6 pa6Var = new pa6(this.N, rq9Var.D, f, y, 0);
                        ea6 b = pa6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        la6 la6Var = this.J;
                        if (la6Var == null) {
                            la6Var = new la6(this.T);
                            this.J = la6Var;
                        }
                        la6Var.a(pa6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    oq9[] oq9VarArr = (oq9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, oq9.class);
                    if (oq9VarArr != null) {
                        int length = oq9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            oq9Var = oq9VarArr[i3];
                            if (TLObject.hasFlag(oq9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    oq9Var = null;
                    if (oq9Var != null) {
                        int spanStart2 = spannable.getSpanStart(oq9Var);
                        int spanEnd2 = spannable.getSpanEnd(oq9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            oq9[] oq9VarArr2 = (oq9[]) spannable.getSpans(i4, i4, oq9.class);
                            int length2 = oq9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    oq9Var3 = oq9VarArr2[i5];
                                    if (TLObject.hasFlag(oq9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    oq9Var3 = null;
                                    break;
                                }
                            }
                            if (oq9Var3 == null || (spanStart = spannable.getSpanStart(oq9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            oq9[] oq9VarArr3 = (oq9[]) spannable.getSpans(spanEnd2, spanEnd2, oq9.class);
                            int length3 = oq9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    oq9Var2 = oq9VarArr3[i6];
                                    if (TLObject.hasFlag(oq9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    oq9Var2 = null;
                                    break;
                                }
                            }
                            if (oq9Var2 == null || (spanEnd = spannable.getSpanEnd(oq9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = oq9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        pa6 pa6Var2 = new pa6(oq9Var, rq9Var.D, f, y, 0);
                        ea6 b2 = pa6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        la6 la6Var2 = this.J;
                        if (la6Var2 == null) {
                            la6Var2 = new la6(this.T);
                            this.J = la6Var2;
                        }
                        la6Var2.a(pa6Var2, null);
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
            qp9 qp9Var2 = this.R;
            if (qp9Var2 != null) {
                if (e(qp9Var2, n, y)) {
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
                qp9 qp9Var3 = this.R;
                this.R = null;
                qp9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    md2 md2Var = rq9Var.E;
                    gd2 gd2Var = rq9Var.F;
                    if (md2Var != null && gd2Var != null) {
                        gd2Var.I0(md2Var, qp9Var3.b);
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
                this.M.q = new pq9(this, view5, rq9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((fva) obj2).k(n, y, sqrt, false);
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
                la6 la6Var3 = this.J;
                if (la6Var3 != null) {
                    la6Var3.e(true);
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
                md2 md2Var2 = rq9Var.E;
                gd2 gd2Var2 = rq9Var.F;
                if (md2Var2 != null && gd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    gd2Var2.A1(pmVar);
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
                la6 la6Var4 = this.J;
                if (la6Var4 != null) {
                    la6Var4.e(true);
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
        n99 n99Var = new n99(this, (byte) 18);
        this.K = n99Var;
        pl.f3(n99Var, ViewConfiguration.getLongPressTimeout());
    }

    public qq9(rq9 rq9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(rq9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public qq9(rq9 rq9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(rq9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
