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
public final class ts9 implements vub, brb {
    public static Paint U;
    public final AtomicReference E;
    public wm F;
    public final xb6 G;
    public xb6 H;
    public pg6 I;
    public ec6 J;
    public b59 K;
    public boolean L;
    public qxa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public an Q;
    public tr9 R;
    public final RectF S;
    public View T;
    public final us9 a;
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

    public ts9(us9 us9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        rs9[] rs9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        rs9[] rs9VarArr2;
        tr9[] tr9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        xx3[] xx3VarArr;
        rs9[] rs9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = us9Var;
        TextPaint textPaint2 = us9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (zr8.A(charSequence)) {
            for (rs9 rs9Var : (rs9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), rs9.class)) {
                int i6 = rs9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    rs9Var.a(textPaint3);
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
        CharSequence n = ay3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((an[]) spanned.getSpans(0, spanned.length(), an.class)).length != 0 || ((xx3[]) spanned.getSpans(0, spanned.length(), xx3.class)).length != 0 || ((tr9[]) spanned.getSpans(0, spanned.length(), tr9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (an anVar : (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class)) {
                    anVar.setPreserveFontMetrics(true);
                }
                for (xx3 xx3Var : (xx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xx3.class)) {
                    xx3Var.e = true;
                }
                for (tr9 tr9Var : (tr9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tr9.class)) {
                    if (tr9Var.a.a.s > 0) {
                        tr9Var.e = true;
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
                    zd0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        an[] anVarArr = (an[]) spannableStringBuilder.getSpans(i7, indexOf, an.class);
                        int length = anVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            an anVar2 = anVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(anVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                anVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (xx3 xx3Var2 : (xx3[]) spannableStringBuilder.getSpans(i7, indexOf, xx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(xx3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                xx3Var2.f = i5;
                            }
                        }
                        tr9[] tr9VarArr2 = (tr9[]) spannableStringBuilder.getSpans(i7, indexOf, tr9.class);
                        int length2 = tr9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            tr9 tr9Var2 = tr9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(tr9Var2);
                            tr9[] tr9VarArr3 = tr9VarArr2;
                            if (tr9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                tr9Var2.f = i5;
                            }
                            i10++;
                            tr9VarArr2 = tr9VarArr3;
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
        int d = zt9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            tr9[] tr9VarArr4 = (tr9[]) spanned2.getSpans(0, n.length(), tr9.class);
            if (tr9VarArr4.length > 0) {
                Arrays.sort(tr9VarArr4, new jn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = tr9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        tr9 tr9Var3 = tr9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(tr9Var3);
                        int spanEnd = spanned2.getSpanEnd(tr9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        ts9 ts9Var = tr9Var3.a.a;
                        if (ts9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, ts9Var.b.getText());
                        i11++;
                    } else {
                        this.s = zt9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (rs9 rs9Var2 : (rs9[]) ((Spanned) n).getSpans(0, n.length(), rs9.class)) {
                if ((rs9Var2.b & 15) == 14) {
                    rs9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            rs9[] rs9VarArr4 = (rs9[]) ((Spanned) n).getSpans(0, n.length(), rs9.class);
            int length4 = rs9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (rs9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = ca7.h5(n, us9Var.w, i, f, 0.0f, false, alignment, false);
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
        xb6 xb6Var = null;
        qxa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (rs9 rs9Var3 : (rs9[]) spanned3.getSpans(0, spanned3.length(), rs9.class)) {
                int i14 = rs9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(rs9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(rs9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (xb6Var == null) {
                            xb6Var = new xb6(true);
                            i2 = 0;
                            xb6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        xb6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -am.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = am.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + am.M(f3);
                        } else {
                            i4 = i2;
                        }
                        xb6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, xb6Var);
                    }
                }
            }
            if (xb6Var != null) {
                xb6Var.n = true;
                this.G = xb6Var;
            }
        }
    }

    public static zd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        tr9[] tr9VarArr;
        tr9 tr9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            an[] anVarArr = (an[]) spanned.getSpans(i, i2, an.class);
            xx3[] xx3VarArr = (xx3[]) spanned.getSpans(i, i2, xx3.class);
            if (anVarArr.length == 0 && xx3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = anVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                an anVar = anVarArr[i7];
                int spanStart = spanned.getSpanStart(anVar);
                int min = Math.min(i2, spanned.getSpanEnd(anVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, anVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (xx3 xx3Var : xx3VarArr) {
                int spanStart2 = spanned.getSpanStart(xx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(xx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, xx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            tr9[] tr9VarArr2 = (tr9[]) spanned.getSpans(i, i2, tr9.class);
            if (tr9VarArr2.length > 0) {
                tr9VarArr = null;
                for (tr9 tr9Var2 : tr9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(tr9Var2);
                    if (tr9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (tr9VarArr == null) {
                            tr9VarArr = new tr9[i5];
                        }
                        tr9VarArr[spanStart3 - i] = tr9Var2;
                    }
                }
            } else {
                tr9VarArr = null;
            }
            if (iArr != null || tr9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (tr9VarArr == null) {
                        tr9Var = null;
                    } else {
                        tr9Var = tr9VarArr[i11];
                    }
                    if (tr9Var != null) {
                        rr9 rr9Var = tr9Var.a;
                        ts9 ts9Var = rr9Var.a;
                        ts9 ts9Var2 = rr9Var.a;
                        if (ts9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) ts9Var2.b.getText();
                            zd0 s = s(spanned2, 0, spanned2.length(), ts9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(tr9Var));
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
        us9 us9Var = this.a;
        boolean D = us9Var.D();
        TextPaint textPaint = us9Var.w;
        if (D) {
            i = jwb.Wc;
        } else {
            i = jwb.Vc;
        }
        int w0 = jwb.w0(i, us9Var.D);
        textPaint.setColor(w0);
        if (us9Var.D()) {
            i2 = jwb.Yc;
        } else {
            i2 = jwb.Xc;
        }
        textPaint.linkColor = jwb.w0(i2, us9Var.D);
        xb6 xb6Var = this.G;
        if (xb6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(xb6.c());
            }
            U.setColor((us9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(xb6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        ec6 ec6Var = this.J;
        if (ec6Var != null && ec6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        qxa.g(view2, false, w0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        bya.a(canvas, staticLayout2);
        if (!us9Var.E()) {
            an.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = us9Var.V;
        if (f > 0.0f) {
            ca7 ca7Var = us9Var.b;
            if (!us9Var.O && (ca7Var == null || !li7.s1(us9Var.a).l4.A(ca7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                pg6 pg6Var = new pg6();
                this.I = pg6Var;
                pg6Var.D = true;
                xb6 xb6Var2 = new xb6(true);
                this.H = xb6Var2;
                xb6Var2.c = true;
                this.I.l(xb6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                xb6 xb6Var3 = this.H;
                xb6Var3.n = true;
                xb6Var3.a();
                this.I.k();
            }
            pg6 pg6Var2 = this.I;
            if (z) {
                if (pg6Var2.d() || this.I.c()) {
                    pg6 pg6Var3 = this.I;
                    pg6Var3.b = -1L;
                    pg6Var3.c = -1L;
                }
            } else if (!pg6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (us9Var.D()) {
                i3 = jwb.Yc;
            } else {
                i3 = jwb.Xc;
            }
            int w02 = jwb.w0(i3, us9Var.D);
            this.I.g(jwb.r1(0.05f, w02), jwb.r1(0.15f, w02), jwb.r1(0.1f, w02), jwb.r1(0.3f, w02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(tr9 tr9Var, float f, float f2) {
        float M = am.M(8.0f);
        RectF rectF = tr9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            tr9 tr9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                tr9[] tr9VarArr = (tr9[]) spanned.getSpans(0, spanned.length(), tr9.class);
                if (tr9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(tr9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(tr9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            tr9Var2 = tr9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (tr9Var != tr9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        b59 b59Var = this.K;
        if (b59Var != null) {
            am.r(b59Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts9.g(android.text.style.CharacterStyle, boolean):void");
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
            an.release((View) null, this.F);
            this.F = null;
            ec6 ec6Var = this.J;
            if (ec6Var != null) {
                ec6Var.c = null;
            }
            tr9[] p = p();
            if (p != null) {
                for (tr9 tr9Var : p) {
                    View view3 = this.T;
                    tr9Var.h = null;
                    tr9Var.a.a.h(view3);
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
            this.F = an.update(0, view, z, this.F, this.b);
            ec6 ec6Var = this.J;
            if (ec6Var != null) {
                ec6Var.c = this.T;
            }
            tr9[] p = p();
            if (p != null) {
                for (tr9 tr9Var : p) {
                    tr9Var.a(this.T);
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
        us9 us9Var = this.a;
        boolean D = us9Var.D();
        TextPaint textPaint = us9Var.w;
        if (D) {
            i2 = jwb.Wc;
        } else {
            i2 = jwb.Vc;
        }
        int w0 = jwb.w0(i2, us9Var.D);
        textPaint.setColor(w0);
        if (us9Var.D()) {
            i3 = jwb.Yc;
        } else {
            i3 = jwb.Xc;
        }
        textPaint.linkColor = jwb.w0(i3, us9Var.D);
        ho7.b(canvas, this.b, i, f, new vf(this, this.T, w0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ir9 ir9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                ir9Var.a = staticLayout;
                ir9Var.b = spanStart;
                ir9Var.c = spanEnd;
                ir9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final tr9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (tr9[]) spanned.getSpans(0, spanned.length(), tr9.class);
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
        rs9 rs9Var;
        rs9 rs9Var2;
        int spanEnd;
        rs9 rs9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        us9 us9Var = this.a;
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
                qxa qxaVar = (qxa) obj;
                if (qxaVar.getBounds().contains(n, y)) {
                    this.M = qxaVar;
                    return true;
                }
            }
            tr9[] p = p();
            if (p != null) {
                for (tr9 tr9Var : p) {
                    if (e(tr9Var, n, y)) {
                        rr9 rr9Var = tr9Var.a;
                        if (rr9Var.b) {
                            return true;
                        }
                        this.R = tr9Var;
                        this.L = false;
                        rr9Var.m(true);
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
                        ic6 ic6Var = new ic6(this.N, us9Var.D, f, y, 0);
                        xb6 b = ic6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        ec6 ec6Var = this.J;
                        if (ec6Var == null) {
                            ec6Var = new ec6(this.T);
                            this.J = ec6Var;
                        }
                        ec6Var.a(ic6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    rs9[] rs9VarArr = (rs9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, rs9.class);
                    if (rs9VarArr != null) {
                        int length = rs9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            rs9Var = rs9VarArr[i3];
                            if (TLObject.hasFlag(rs9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    rs9Var = null;
                    if (rs9Var != null) {
                        int spanStart2 = spannable.getSpanStart(rs9Var);
                        int spanEnd2 = spannable.getSpanEnd(rs9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            rs9[] rs9VarArr2 = (rs9[]) spannable.getSpans(i4, i4, rs9.class);
                            int length2 = rs9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    rs9Var3 = rs9VarArr2[i5];
                                    if (TLObject.hasFlag(rs9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    rs9Var3 = null;
                                    break;
                                }
                            }
                            if (rs9Var3 == null || (spanStart = spannable.getSpanStart(rs9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            rs9[] rs9VarArr3 = (rs9[]) spannable.getSpans(spanEnd2, spanEnd2, rs9.class);
                            int length3 = rs9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    rs9Var2 = rs9VarArr3[i6];
                                    if (TLObject.hasFlag(rs9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    rs9Var2 = null;
                                    break;
                                }
                            }
                            if (rs9Var2 == null || (spanEnd = spannable.getSpanEnd(rs9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = rs9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        ic6 ic6Var2 = new ic6(rs9Var, us9Var.D, f, y, 0);
                        xb6 b2 = ic6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ec6 ec6Var2 = this.J;
                        if (ec6Var2 == null) {
                            ec6Var2 = new ec6(this.T);
                            this.J = ec6Var2;
                        }
                        ec6Var2.a(ic6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    an[] anVarArr = (an[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, an.class);
                    if (anVarArr != null && anVarArr.length > 0) {
                        this.Q = anVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            tr9 tr9Var2 = this.R;
            if (tr9Var2 != null) {
                if (e(tr9Var2, n, y)) {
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
                tr9 tr9Var3 = this.R;
                this.R = null;
                tr9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    td2 td2Var = us9Var.E;
                    nd2 nd2Var = us9Var.F;
                    if (td2Var != null && nd2Var != null) {
                        nd2Var.I0(td2Var, tr9Var3.b);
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
                this.M.q = new ss9(this, view5, us9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((qxa) obj2).j(n, y, sqrt, false);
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
                ec6 ec6Var3 = this.J;
                if (ec6Var3 != null) {
                    ec6Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                an anVar = this.Q;
                if (anVar == null) {
                    return false;
                }
                this.Q = null;
                td2 td2Var2 = us9Var.E;
                nd2 nd2Var2 = us9Var.F;
                if (td2Var2 != null && nd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    nd2Var2.D1(anVar);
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
                ec6 ec6Var4 = this.J;
                if (ec6Var4 != null) {
                    ec6Var4.e(true);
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
        b59 b59Var = new b59(this, (byte) 26);
        this.K = b59Var;
        am.g3(b59Var, ViewConfiguration.getLongPressTimeout());
    }

    public ts9(us9 us9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(us9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public ts9(us9 us9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(us9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
