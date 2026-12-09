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
public final class at9 implements zub, frb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final yb6 G;
    public yb6 H;
    public qg6 I;
    public fc6 J;
    public o39 K;
    public boolean L;
    public wxa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public as9 R;
    public final RectF S;
    public View T;
    public final bt9 a;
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

    public at9(bt9 bt9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        ys9[] ys9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        ys9[] ys9VarArr2;
        as9[] as9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        ay3[] ay3VarArr;
        ys9[] ys9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = bt9Var;
        TextPaint textPaint2 = bt9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (js8.A(charSequence)) {
            for (ys9 ys9Var : (ys9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ys9.class)) {
                int i6 = ys9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    ys9Var.a(textPaint3);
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
        CharSequence n = dy3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((ay3[]) spanned.getSpans(0, spanned.length(), ay3.class)).length != 0 || ((as9[]) spanned.getSpans(0, spanned.length(), as9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (ay3 ay3Var : (ay3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ay3.class)) {
                    ay3Var.e = true;
                }
                for (as9 as9Var : (as9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), as9.class)) {
                    if (as9Var.a.a.s > 0) {
                        as9Var.e = true;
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
                        for (ay3 ay3Var2 : (ay3[]) spannableStringBuilder.getSpans(i7, indexOf, ay3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(ay3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                ay3Var2.f = i5;
                            }
                        }
                        as9[] as9VarArr2 = (as9[]) spannableStringBuilder.getSpans(i7, indexOf, as9.class);
                        int length2 = as9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            as9 as9Var2 = as9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(as9Var2);
                            as9[] as9VarArr3 = as9VarArr2;
                            if (as9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                as9Var2.f = i5;
                            }
                            i10++;
                            as9VarArr2 = as9VarArr3;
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
        int d = hu9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            as9[] as9VarArr4 = (as9[]) spanned2.getSpans(0, n.length(), as9.class);
            if (as9VarArr4.length > 0) {
                Arrays.sort(as9VarArr4, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = as9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        as9 as9Var3 = as9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(as9Var3);
                        int spanEnd = spanned2.getSpanEnd(as9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        at9 at9Var = as9Var3.a.a;
                        if (at9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, at9Var.b.getText());
                        i11++;
                    } else {
                        this.s = hu9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (ys9 ys9Var2 : (ys9[]) ((Spanned) n).getSpans(0, n.length(), ys9.class)) {
                if ((ys9Var2.b & 15) == 14) {
                    ys9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            ys9[] ys9VarArr4 = (ys9[]) ((Spanned) n).getSpans(0, n.length(), ys9.class);
            int length4 = ys9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (ys9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = pa7.g5(n, bt9Var.w, i, f, 0.0f, false, alignment, false);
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
        yb6 yb6Var = null;
        wxa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (ys9 ys9Var3 : (ys9[]) spanned3.getSpans(0, spanned3.length(), ys9.class)) {
                int i14 = ys9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(ys9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(ys9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (yb6Var == null) {
                            yb6Var = new yb6(true);
                            i2 = 0;
                            yb6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        yb6Var.d(this.b, spanStart5, 0.0f);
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
                        yb6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, yb6Var);
                    }
                }
            }
            if (yb6Var != null) {
                yb6Var.n = true;
                this.G = yb6Var;
            }
        }
    }

    public static zd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        as9[] as9VarArr;
        as9 as9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            ay3[] ay3VarArr = (ay3[]) spanned.getSpans(i, i2, ay3.class);
            if (bnVarArr.length == 0 && ay3VarArr.length == 0) {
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
            for (ay3 ay3Var : ay3VarArr) {
                int spanStart2 = spanned.getSpanStart(ay3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(ay3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, ay3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            as9[] as9VarArr2 = (as9[]) spanned.getSpans(i, i2, as9.class);
            if (as9VarArr2.length > 0) {
                as9VarArr = null;
                for (as9 as9Var2 : as9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(as9Var2);
                    if (as9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (as9VarArr == null) {
                            as9VarArr = new as9[i5];
                        }
                        as9VarArr[spanStart3 - i] = as9Var2;
                    }
                }
            } else {
                as9VarArr = null;
            }
            if (iArr != null || as9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (as9VarArr == null) {
                        as9Var = null;
                    } else {
                        as9Var = as9VarArr[i11];
                    }
                    if (as9Var != null) {
                        yr9 yr9Var = as9Var.a;
                        at9 at9Var = yr9Var.a;
                        at9 at9Var2 = yr9Var.a;
                        if (at9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) at9Var2.b.getText();
                            zd0 s = s(spanned2, 0, spanned2.length(), at9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(as9Var));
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
        bt9 bt9Var = this.a;
        boolean D = bt9Var.D();
        TextPaint textPaint = bt9Var.w;
        if (D) {
            i = nwb.Wc;
        } else {
            i = nwb.Vc;
        }
        int w0 = nwb.w0(i, bt9Var.D);
        textPaint.setColor(w0);
        if (bt9Var.D()) {
            i2 = nwb.Yc;
        } else {
            i2 = nwb.Xc;
        }
        textPaint.linkColor = nwb.w0(i2, bt9Var.D);
        yb6 yb6Var = this.G;
        if (yb6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(yb6.c());
            }
            U.setColor((bt9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(yb6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        fc6 fc6Var = this.J;
        if (fc6Var != null && fc6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        wxa.g(view2, false, w0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        hya.a(canvas, staticLayout2);
        if (!bt9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = bt9Var.V;
        if (f > 0.0f) {
            pa7 pa7Var = bt9Var.b;
            if (!bt9Var.O && (pa7Var == null || !xi7.s1(bt9Var.a).l4.A(pa7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                qg6 qg6Var = new qg6();
                this.I = qg6Var;
                qg6Var.D = true;
                yb6 yb6Var2 = new yb6(true);
                this.H = yb6Var2;
                yb6Var2.c = true;
                this.I.l(yb6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                yb6 yb6Var3 = this.H;
                yb6Var3.n = true;
                yb6Var3.a();
                this.I.k();
            }
            qg6 qg6Var2 = this.I;
            if (z) {
                if (qg6Var2.d() || this.I.c()) {
                    qg6 qg6Var3 = this.I;
                    qg6Var3.b = -1L;
                    qg6Var3.c = -1L;
                }
            } else if (!qg6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (bt9Var.D()) {
                i3 = nwb.Yc;
            } else {
                i3 = nwb.Xc;
            }
            int w02 = nwb.w0(i3, bt9Var.D);
            this.I.g(nwb.r1(0.05f, w02), nwb.r1(0.15f, w02), nwb.r1(0.1f, w02), nwb.r1(0.3f, w02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(as9 as9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = as9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            as9 as9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                as9[] as9VarArr = (as9[]) spanned.getSpans(0, spanned.length(), as9.class);
                if (as9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(as9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(as9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            as9Var2 = as9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (as9Var != as9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        o39 o39Var = this.K;
        if (o39Var != null) {
            bm.r(o39Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.g(android.text.style.CharacterStyle, boolean):void");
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
            fc6 fc6Var = this.J;
            if (fc6Var != null) {
                fc6Var.c = null;
            }
            as9[] p = p();
            if (p != null) {
                for (as9 as9Var : p) {
                    View view3 = this.T;
                    as9Var.h = null;
                    as9Var.a.a.h(view3);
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
            fc6 fc6Var = this.J;
            if (fc6Var != null) {
                fc6Var.c = this.T;
            }
            as9[] p = p();
            if (p != null) {
                for (as9 as9Var : p) {
                    View view3 = this.T;
                    as9Var.h = view3;
                    as9Var.a.a(view3);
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
        bt9 bt9Var = this.a;
        boolean D = bt9Var.D();
        TextPaint textPaint = bt9Var.w;
        if (D) {
            i2 = nwb.Wc;
        } else {
            i2 = nwb.Vc;
        }
        int w0 = nwb.w0(i2, bt9Var.D);
        textPaint.setColor(w0);
        if (bt9Var.D()) {
            i3 = nwb.Yc;
        } else {
            i3 = nwb.Xc;
        }
        textPaint.linkColor = nwb.w0(i3, bt9Var.D);
        uo7.b(canvas, this.b, i, f, new wf(this, this.T, w0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, pr9 pr9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                pr9Var.a = staticLayout;
                pr9Var.b = spanStart;
                pr9Var.c = spanEnd;
                pr9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final as9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (as9[]) spanned.getSpans(0, spanned.length(), as9.class);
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
        ys9 ys9Var;
        ys9 ys9Var2;
        int spanEnd;
        ys9 ys9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        bt9 bt9Var = this.a;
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
                wxa wxaVar = (wxa) obj;
                if (wxaVar.getBounds().contains(n, y)) {
                    this.M = wxaVar;
                    return true;
                }
            }
            as9[] p = p();
            if (p != null) {
                for (as9 as9Var : p) {
                    if (e(as9Var, n, y)) {
                        yr9 yr9Var = as9Var.a;
                        if (yr9Var.b) {
                            return true;
                        }
                        this.R = as9Var;
                        this.L = false;
                        yr9Var.n(true);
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
                        jc6 jc6Var = new jc6(this.N, bt9Var.D, f, y, 0);
                        yb6 b = jc6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        fc6 fc6Var = this.J;
                        if (fc6Var == null) {
                            fc6Var = new fc6(this.T);
                            this.J = fc6Var;
                        }
                        fc6Var.a(jc6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    ys9[] ys9VarArr = (ys9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ys9.class);
                    if (ys9VarArr != null) {
                        int length = ys9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            ys9Var = ys9VarArr[i3];
                            if (TLObject.hasFlag(ys9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    ys9Var = null;
                    if (ys9Var != null) {
                        int spanStart2 = spannable.getSpanStart(ys9Var);
                        int spanEnd2 = spannable.getSpanEnd(ys9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            ys9[] ys9VarArr2 = (ys9[]) spannable.getSpans(i4, i4, ys9.class);
                            int length2 = ys9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    ys9Var3 = ys9VarArr2[i5];
                                    if (TLObject.hasFlag(ys9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    ys9Var3 = null;
                                    break;
                                }
                            }
                            if (ys9Var3 == null || (spanStart = spannable.getSpanStart(ys9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            ys9[] ys9VarArr3 = (ys9[]) spannable.getSpans(spanEnd2, spanEnd2, ys9.class);
                            int length3 = ys9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    ys9Var2 = ys9VarArr3[i6];
                                    if (TLObject.hasFlag(ys9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    ys9Var2 = null;
                                    break;
                                }
                            }
                            if (ys9Var2 == null || (spanEnd = spannable.getSpanEnd(ys9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = ys9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        jc6 jc6Var2 = new jc6(ys9Var, bt9Var.D, f, y, 0);
                        yb6 b2 = jc6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        fc6 fc6Var2 = this.J;
                        if (fc6Var2 == null) {
                            fc6Var2 = new fc6(this.T);
                            this.J = fc6Var2;
                        }
                        fc6Var2.a(jc6Var2, null);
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
            as9 as9Var2 = this.R;
            if (as9Var2 != null) {
                if (e(as9Var2, n, y)) {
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
                as9 as9Var3 = this.R;
                this.R = null;
                as9Var3.a.n(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    vd2 vd2Var = bt9Var.E;
                    pd2 pd2Var = bt9Var.F;
                    if (vd2Var != null && pd2Var != null) {
                        pd2Var.J0(vd2Var, as9Var3.b);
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
                this.M.q = new zs9(this, view5, bt9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((wxa) obj2).j(n, y, sqrt, false);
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
                fc6 fc6Var3 = this.J;
                if (fc6Var3 != null) {
                    fc6Var3.e(true);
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
                vd2 vd2Var2 = bt9Var.E;
                pd2 pd2Var2 = bt9Var.F;
                if (vd2Var2 != null && pd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    pd2Var2.C1(bnVar);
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
                fc6 fc6Var4 = this.J;
                if (fc6Var4 != null) {
                    fc6Var4.e(true);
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
        o39 o39Var = new o39(this, (byte) 28);
        this.K = o39Var;
        bm.g3(o39Var, ViewConfiguration.getLongPressTimeout());
    }

    public at9(bt9 bt9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(bt9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public at9(bt9 bt9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(bt9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
