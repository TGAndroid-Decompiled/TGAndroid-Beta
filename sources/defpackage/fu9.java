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
public final class fu9 implements twb, atb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final yc6 G;
    public yc6 H;
    public qh6 I;
    public fd6 J;
    public du9 K;
    public boolean L;
    public fza M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public et9 R;
    public final RectF S;
    public View T;
    public final gu9 a;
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

    public fu9(gu9 gu9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        cu9[] cu9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        cu9[] cu9VarArr2;
        et9[] et9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        oy3[] oy3VarArr;
        cu9[] cu9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = gu9Var;
        TextPaint textPaint2 = gu9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (ft8.B(charSequence)) {
            for (cu9 cu9Var : (cu9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cu9.class)) {
                int i6 = cu9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    cu9Var.a(textPaint3);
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
        CharSequence n = ry3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((oy3[]) spanned.getSpans(0, spanned.length(), oy3.class)).length != 0 || ((et9[]) spanned.getSpans(0, spanned.length(), et9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (oy3 oy3Var : (oy3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), oy3.class)) {
                    oy3Var.e = true;
                }
                for (et9 et9Var : (et9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), et9.class)) {
                    if (et9Var.a.a.s > 0) {
                        et9Var.e = true;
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
                    ae0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(i7, indexOf, bn.class);
                        int length = bnVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            bn bnVar2 = bnVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                bnVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (oy3 oy3Var2 : (oy3[]) spannableStringBuilder.getSpans(i7, indexOf, oy3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(oy3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                oy3Var2.f = i5;
                            }
                        }
                        et9[] et9VarArr2 = (et9[]) spannableStringBuilder.getSpans(i7, indexOf, et9.class);
                        int length2 = et9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            et9 et9Var2 = et9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(et9Var2);
                            et9[] et9VarArr3 = et9VarArr2;
                            if (et9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                et9Var2.f = i5;
                            }
                            i10++;
                            et9VarArr2 = et9VarArr3;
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
        int d = lv9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            et9[] et9VarArr4 = (et9[]) spanned2.getSpans(0, n.length(), et9.class);
            if (et9VarArr4.length > 0) {
                Arrays.sort(et9VarArr4, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = et9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        et9 et9Var3 = et9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(et9Var3);
                        int spanEnd = spanned2.getSpanEnd(et9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        fu9 fu9Var = et9Var3.a.a;
                        if (fu9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, fu9Var.b.getText());
                        i11++;
                    } else {
                        this.s = lv9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (cu9 cu9Var2 : (cu9[]) ((Spanned) n).getSpans(0, n.length(), cu9.class)) {
                if ((cu9Var2.b & 15) == 14) {
                    cu9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            cu9[] cu9VarArr4 = (cu9[]) ((Spanned) n).getSpans(0, n.length(), cu9.class);
            int length4 = cu9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (cu9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = db7.j5(n, gu9Var.w, i, f, 0.0f, false, alignment, false);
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
        yc6 yc6Var = null;
        fza.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (cu9 cu9Var3 : (cu9[]) spanned3.getSpans(0, spanned3.length(), cu9.class)) {
                int i14 = cu9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(cu9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(cu9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (yc6Var == null) {
                            yc6Var = new yc6(true);
                            i2 = 0;
                            yc6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        yc6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -bm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = bm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + bm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        yc6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, yc6Var);
                    }
                }
            }
            if (yc6Var != null) {
                yc6Var.n = true;
                this.G = yc6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        et9[] et9VarArr;
        et9 et9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            oy3[] oy3VarArr = (oy3[]) spanned.getSpans(i, i2, oy3.class);
            if (bnVarArr.length == 0 && oy3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = bnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                bn bnVar = bnVarArr[i7];
                int spanStart = spanned.getSpanStart(bnVar);
                int min = Math.min(i2, spanned.getSpanEnd(bnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, bnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (oy3 oy3Var : oy3VarArr) {
                int spanStart2 = spanned.getSpanStart(oy3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(oy3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, oy3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            et9[] et9VarArr2 = (et9[]) spanned.getSpans(i, i2, et9.class);
            if (et9VarArr2.length > 0) {
                et9VarArr = null;
                for (et9 et9Var2 : et9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(et9Var2);
                    if (et9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (et9VarArr == null) {
                            et9VarArr = new et9[i5];
                        }
                        et9VarArr[spanStart3 - i] = et9Var2;
                    }
                }
            } else {
                et9VarArr = null;
            }
            if (iArr != null || et9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (et9VarArr == null) {
                        et9Var = null;
                    } else {
                        et9Var = et9VarArr[i11];
                    }
                    if (et9Var != null) {
                        ct9 ct9Var = et9Var.a;
                        fu9 fu9Var = ct9Var.a;
                        fu9 fu9Var2 = ct9Var.a;
                        if (fu9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) fu9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), fu9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(et9Var));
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
        gu9 gu9Var = this.a;
        boolean D = gu9Var.D();
        TextPaint textPaint = gu9Var.w;
        if (D) {
            i = gyb.Qc;
        } else {
            i = gyb.Pc;
        }
        int u0 = gyb.u0(i, gu9Var.D);
        textPaint.setColor(u0);
        if (gu9Var.D()) {
            i2 = gyb.Sc;
        } else {
            i2 = gyb.Rc;
        }
        textPaint.linkColor = gyb.u0(i2, gu9Var.D);
        yc6 yc6Var = this.G;
        if (yc6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(yc6.c());
            }
            U.setColor((gu9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(yc6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        fd6 fd6Var = this.J;
        if (fd6Var != null && fd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        fza.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        rza.a(canvas, staticLayout2);
        if (!gu9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = gu9Var.V;
        if (f > 0.0f) {
            db7 db7Var = gu9Var.b;
            if (!gu9Var.O && (db7Var == null || !oj7.s1(gu9Var.a).l4.A(db7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                qh6 qh6Var = new qh6();
                this.I = qh6Var;
                qh6Var.D = true;
                yc6 yc6Var2 = new yc6(true);
                this.H = yc6Var2;
                yc6Var2.c = true;
                this.I.m(yc6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                yc6 yc6Var3 = this.H;
                yc6Var3.n = true;
                yc6Var3.a();
                this.I.l();
            }
            qh6 qh6Var2 = this.I;
            if (z) {
                if (qh6Var2.d() || this.I.c()) {
                    qh6 qh6Var3 = this.I;
                    qh6Var3.b = -1L;
                    qh6Var3.c = -1L;
                }
            } else if (!qh6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (gu9Var.D()) {
                i3 = gyb.Sc;
            } else {
                i3 = gyb.Rc;
            }
            int u02 = gyb.u0(i3, gu9Var.D);
            this.I.h(gyb.p1(0.05f, u02), gyb.p1(0.15f, u02), gyb.p1(0.1f, u02), gyb.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(et9 et9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = et9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            et9 et9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                et9[] et9VarArr = (et9[]) spanned.getSpans(0, spanned.length(), et9.class);
                if (et9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(et9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(et9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            et9Var2 = et9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (et9Var != et9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        du9 du9Var = this.K;
        if (du9Var != null) {
            bm.r(du9Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu9.g(android.text.style.CharacterStyle, boolean):void");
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
            bn.release((View) null, this.F);
            this.F = null;
            fd6 fd6Var = this.J;
            if (fd6Var != null) {
                fd6Var.c = null;
            }
            et9[] p = p();
            if (p != null) {
                for (et9 et9Var : p) {
                    View view3 = this.T;
                    et9Var.h = null;
                    et9Var.a.a.h(view3);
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
            this.F = bn.update(0, view, z, this.F, this.b);
            fd6 fd6Var = this.J;
            if (fd6Var != null) {
                fd6Var.c = this.T;
            }
            et9[] p = p();
            if (p != null) {
                for (et9 et9Var : p) {
                    View view3 = this.T;
                    et9Var.h = view3;
                    et9Var.a.a(view3);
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
        gu9 gu9Var = this.a;
        boolean D = gu9Var.D();
        TextPaint textPaint = gu9Var.w;
        if (D) {
            i2 = gyb.Qc;
        } else {
            i2 = gyb.Pc;
        }
        int u0 = gyb.u0(i2, gu9Var.D);
        textPaint.setColor(u0);
        if (gu9Var.D()) {
            i3 = gyb.Sc;
        } else {
            i3 = gyb.Rc;
        }
        textPaint.linkColor = gyb.u0(i3, gu9Var.D);
        jp7.b(canvas, this.b, i, f, new wf(this, this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ts9 ts9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                ts9Var.a = staticLayout;
                ts9Var.b = spanStart;
                ts9Var.c = spanEnd;
                ts9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final et9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (et9[]) spanned.getSpans(0, spanned.length(), et9.class);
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
        cu9 cu9Var;
        cu9 cu9Var2;
        int spanEnd;
        cu9 cu9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        gu9 gu9Var = this.a;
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
                fza fzaVar = (fza) obj;
                if (fzaVar.getBounds().contains(n, y)) {
                    this.M = fzaVar;
                    return true;
                }
            }
            et9[] p = p();
            if (p != null) {
                for (et9 et9Var : p) {
                    if (e(et9Var, n, y)) {
                        ct9 ct9Var = et9Var.a;
                        if (ct9Var.b) {
                            return true;
                        }
                        this.R = et9Var;
                        this.L = false;
                        ct9Var.n(true);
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
                        jd6 jd6Var = new jd6(this.N, gu9Var.D, f, y, 0);
                        yc6 b = jd6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        fd6 fd6Var = this.J;
                        if (fd6Var == null) {
                            fd6Var = new fd6(this.T);
                            this.J = fd6Var;
                        }
                        fd6Var.a(jd6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    cu9[] cu9VarArr = (cu9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cu9.class);
                    if (cu9VarArr != null) {
                        int length = cu9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            cu9Var = cu9VarArr[i3];
                            if (TLObject.hasFlag(cu9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    cu9Var = null;
                    if (cu9Var != null) {
                        int spanStart2 = spannable.getSpanStart(cu9Var);
                        int spanEnd2 = spannable.getSpanEnd(cu9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            cu9[] cu9VarArr2 = (cu9[]) spannable.getSpans(i4, i4, cu9.class);
                            int length2 = cu9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    cu9Var3 = cu9VarArr2[i5];
                                    if (TLObject.hasFlag(cu9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    cu9Var3 = null;
                                    break;
                                }
                            }
                            if (cu9Var3 == null || (spanStart = spannable.getSpanStart(cu9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            cu9[] cu9VarArr3 = (cu9[]) spannable.getSpans(spanEnd2, spanEnd2, cu9.class);
                            int length3 = cu9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    cu9Var2 = cu9VarArr3[i6];
                                    if (TLObject.hasFlag(cu9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    cu9Var2 = null;
                                    break;
                                }
                            }
                            if (cu9Var2 == null || (spanEnd = spannable.getSpanEnd(cu9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = cu9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        jd6 jd6Var2 = new jd6(cu9Var, gu9Var.D, f, y, 0);
                        yc6 b2 = jd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        fd6 fd6Var2 = this.J;
                        if (fd6Var2 == null) {
                            fd6Var2 = new fd6(this.T);
                            this.J = fd6Var2;
                        }
                        fd6Var2.a(jd6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    bn[] bnVarArr = (bn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                    if (bnVarArr != null && bnVarArr.length > 0) {
                        this.Q = bnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            et9 et9Var2 = this.R;
            if (et9Var2 != null) {
                if (e(et9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                f();
                et9 et9Var3 = this.R;
                this.R = null;
                et9Var3.a.n(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    yd2 yd2Var = gu9Var.E;
                    sd2 sd2Var = gu9Var.F;
                    if (yd2Var != null && sd2Var != null) {
                        sd2Var.Z0(yd2Var, et9Var3.b);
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
                this.M.q = new eu9(this, view5, gu9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((fza) obj2).j(n, y, sqrt, false);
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
                fd6 fd6Var3 = this.J;
                if (fd6Var3 != null) {
                    fd6Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                bn bnVar = this.Q;
                if (bnVar == null) {
                    return false;
                }
                this.Q = null;
                yd2 yd2Var2 = gu9Var.E;
                sd2 sd2Var2 = gu9Var.F;
                if (yd2Var2 != null && sd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    sd2Var2.S1(bnVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                f();
                fd6 fd6Var4 = this.J;
                if (fd6Var4 != null) {
                    fd6Var4.e(true);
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
        du9 du9Var = new du9(this, (byte) 0);
        this.K = du9Var;
        bm.g3(du9Var, ViewConfiguration.getLongPressTimeout());
    }

    public fu9(gu9 gu9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(gu9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public fu9(gu9 gu9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(gu9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
